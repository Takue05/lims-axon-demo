package com.takue.lims.query.entity;

import com.takue.lims.util.Priority;
import com.takue.lims.util.SampleStatus;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
@Data
@Entity
@NoArgsConstructor
@AllArgsConstructor
@Table(catalog = "consultation", schema="consultation" )
public class Sample {
    @Id
    private String sampleId;
    private String labRequestNumber;
    private String patientId;
    private  LocalDateTime collectionDate;
    private  String sampleType;
    private SampleStatus status;
    private String rejectionReason;
    private Priority priority;
    private String currentLocation;
}
