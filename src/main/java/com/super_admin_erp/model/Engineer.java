package com.super_admin_erp.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;

import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "engineer", schema = "public")
@Getter
@Setter
public class Engineer {

    @Id
    @Column(name = "engineer_id", length = 5, nullable = false, unique = true)
    private String id;

    @Column(name = "name", length = 100, nullable = false)
    private String name;

    @Column(name = "qualification", length = 100)
    private String qualification;

    @Column(name = "specialization", length = 100)
    private String specialization;

    @Column(name = "designation", length = 100)
    private String designation;

    @Column(name = "mobile", length = 10, nullable = false)
    private String mobile;

    @Column(name = "location", length = 100)
    private String location;

    @Column(name = "email", columnDefinition = "text", unique = true)
    private String email;
}