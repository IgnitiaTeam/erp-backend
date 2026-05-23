package com.super_admin_erp.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.util.ArrayList;
//import java.util.Date;
import java.util.List;
import java.util.Optional;

import org.aspectj.lang.annotation.After;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonManagedReference;

@Getter
@Setter
@Entity
@Table(name = "merge_purchase_order")
public class MergePurchaseOrder {
    @Id
    @Column(name = "po_number", nullable = false, unique = true,columnDefinition = "text")
    private String poNumber;
    @OneToMany(mappedBy = "mergePurchaseOrder", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<MergePoItem> mergeProductDetails = new ArrayList<>();
    @OneToMany(mappedBy = "mergePurchaseOrder", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<MergePoItemAmc> mergeAmcDetails = new ArrayList<>(); 
}


