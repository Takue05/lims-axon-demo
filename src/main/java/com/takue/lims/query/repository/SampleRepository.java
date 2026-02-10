package com.takue.lims.query.repository;

import com.takue.lims.query.entity.Sample;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SampleRepository extends JpaRepository <Sample,String>{
}
