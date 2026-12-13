package com.saeed.store.model;
import jakarta.persistence.*;
import lombok.*;
@Entity @Table(name="suppliers") @Getter @Setter @NoArgsConstructor(access=AccessLevel.PROTECTED)
public class Supplier { @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id; @Column(nullable=false,unique=true) private String name; @Column(length=20) private String phone; @Column(nullable=false,length=60) private String city; public Supplier(String name,String phone,String city){this.name=name;this.phone=phone;this.city=city;} }