package com.takue.lims.command.aggregate;

import com.takue.lims.command.command.RegisterNewSample;
import com.takue.lims.event.sample.NewSampleRegisteredEvent;
import com.takue.lims.util.SampleStatus;
import lombok.Getter;
import lombok.extern.slf4j.Slf4j;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.spring.stereotype.Aggregate;

import java.util.UUID;

import static org.axonframework.modelling.command.AggregateLifecycle.apply;

@Slf4j
@Aggregate
@Getter
public class SampleAggregate {

    @AggregateIdentifier
    private UUID sampleId;


    public SampleAggregate(){
    }

    @CommandHandler
    public SampleAggregate(RegisterNewSample command) {
        log.debug("RegisterNewSample command received for sampleId: {}", command.getSampleId());

        apply(new NewSampleRegisteredEvent(
                command.getSampleId(),
                command.getLabRequestNumber(),
                command.getPatientId(),
                command.getCollectionDate(),
                command.getSampleType(),
                command.getSampleStatus(),
                command.getRejectionReason(),
                command.getPriority(),
                command.getCurrentLocation()
        ));

    }

    @EventSourcingHandler
    public void on(NewSampleRegisteredEvent event) {
        this.sampleId = event.getSampleId();
    }


}
