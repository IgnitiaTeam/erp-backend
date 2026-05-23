package com.super_admin_erp.model;

import java.time.LocalDate;
import java.util.List;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import com.fasterxml.jackson.annotation.JsonFormat;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "engineer_job_work_assignment")
public class EngineerJobWorkAssignment {

    @EmbeddedId
    private EngineerJobWorkId id;

//    @ElementCollection
//    @CollectionTable(
//        name = "engineer_job_assign_dates",
//        joinColumns = {
//            @JoinColumn(name = "office_id", referencedColumnName = "office_id"),
//            @JoinColumn(name = "er_id", referencedColumnName = "er_id"),
//            @JoinColumn(name = "po_number", referencedColumnName = "po_number"),
//            @JoinColumn(name = "job_work_id", referencedColumnName = "job_work_id")
//        }
//    )
      @Column(name="remark", columnDefinition = "text")
      private String remark;
      
      @Column(name="completion_date")
      private LocalDate completionDate;
}
