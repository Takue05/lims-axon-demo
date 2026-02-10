package com.takue.lims.command.service;

import com.takue.lims.command.aggregate.SampleAggregate;
import com.takue.lims.command.command.RegisterNewSample;
import com.takue.lims.command.dto.NewSampleDTO;
import com.takue.lims.util.SampleStatus;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.springframework.stereotype.Service;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

@Service
public class SampleCommandService {
    private final CommandGateway commandGateway;

    public SampleCommandService(CommandGateway commandGateway) {
        this.commandGateway = commandGateway;
    }

    public CompletableFuture<UUID> registerNewSample(NewSampleDTO dto){
       return commandGateway.send(new RegisterNewSample(
               UUID.randomUUID(),
               dto.getLabRequestNumber(),
               dto.getPatientId(),
               dto.getCollectionDate(),
               dto.getSampleType(),
               SampleStatus.SUBMITTED,
               dto.getRejectionReason(),
                dto.getPriority(),
               dto.getCurrentLocation()

       ));
    }


}
