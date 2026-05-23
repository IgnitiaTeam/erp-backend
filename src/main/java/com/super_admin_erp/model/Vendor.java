package com.super_admin_erp.model;

import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

import org.bouncycastle.jcajce.provider.asymmetric.Falcon;

import com.fasterxml.jackson.annotation.JsonManagedReference;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "vendor")
public class Vendor {

    @Id
    @Column(name = "vendor_id",nullable = false, unique = true, length = 5)
    private String vendorId;
    @Column(name = "name", nullable = false, length = 60)
    private String name;
    
    @Column(name = "nick_name",  length = 15)
    private String nickName;

    
    @Column(name = "address1", columnDefinition = "TEXT")
    private String address1;
    @Column(name = "address2", columnDefinition = "TEXT")
    private String address2;
    
    @Column(name = "phone",nullable = false, length = 10)
    private String phone;
    
    @Column(name="state", nullable = false,  length = 50)
    private String state;
    
    @Column(name="district", nullable = false,  length = 50)
    private String district;
    
    @Column(name = "pincode", nullable = false, precision = 6, scale = 0)
    private String pincode;
    
    @Column(name="email", nullable = false,  length = 50)
    private String email;
    
    @Column(name="pan", nullable = false,  length = 10)
    private String pan;
    
    @Column(name="gstin", nullable = false,  length = 16)
    private String gstin;
    
   
    @OneToMany(mappedBy = "vendor", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonManagedReference
//    private List<VendorContacts> contacts;
    private List<VendorContacts> contacts = new ArrayList<>();
    
}
