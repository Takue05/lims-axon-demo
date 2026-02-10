package com.takue.lims.event.sample;

import com.takue.lims.util.Priority;
import com.takue.lims.util.SampleStatus;
import lombok.Data;
import lombok.Value;

import java.time.LocalDateTime;
import java.util.UUID;

@Value
public class NewSampleRegisteredEvent {
    UUID sampleId;
    String labRequestNumber;
    String patientId;
    LocalDateTime collectionDate;
    String sampleType;
    SampleStatus status;
    String rejectionReason;
    Priority priority;
    String currentLocation;
}
