package com.takue.lims.command.command;

import com.takue.lims.util.Priority;
import com.takue.lims.util.SampleStatus;
import lombok.Value;

import java.time.LocalDateTime;
import java.util.UUID;

@Value
public class RegisterNewSample {
    UUID sampleId;
    String labRequestNumber;
    String patientId;
    LocalDateTime collectionDate;
    String sampleType;
    SampleStatus sampleStatus;
    String rejectionReason;
    Priority priority;
    String currentLocation;

}
