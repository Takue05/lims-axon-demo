package com.takue.lims.query.service.handler;

import com.takue.lims.event.sample.NewSampleRegisteredEvent;
import com.takue.lims.query.entity.Sample;
import com.takue.lims.query.repository.SampleRepository;
import org.axonframework.eventhandling.EventHandler;
import org.springframework.stereotype.Component;

@Component

public class SampleEventHandler {

    private final SampleRepository sampleRepository;

    public SampleEventHandler(SampleRepository sampleRepository) {
        this.sampleRepository = sampleRepository;
    }

    @EventHandler
    public void onNewSampleRegistered(NewSampleRegisteredEvent event){
        Sample sample = new Sample();
        sample.setSampleId(event.getSampleId().toString());
        sample.setLabRequestNumber(event.getLabRequestNumber());
        sample.setPatientId(event.getPatientId());
        sample.setCollectionDate(event.getCollectionDate());
        sample.setSampleType(event.getSampleType());
        sample.setStatus(event.getStatus());
        sample.setRejectionReason(event.getRejectionReason());
        sample.setPriority(event.getPriority());
        sample.setCurrentLocation(event.getCurrentLocation());
        sampleRepository.save(sample);

    }
}
