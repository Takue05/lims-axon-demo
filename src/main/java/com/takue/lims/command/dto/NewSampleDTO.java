package com.takue.lims.command.dto;

import com.takue.lims.util.Priority;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class NewSampleDTO {
    String labRequestNumber;
    String patientId;
    LocalDateTime collectionDate;
    String sampleType;
    String rejectionReason;
    Priority priority;
    String currentLocation;
}
