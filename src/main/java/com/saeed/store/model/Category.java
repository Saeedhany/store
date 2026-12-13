package com.saeed.store.model;
import jakarta.persistence.*;
import lombok.*;
@Entity @Table(name="categories") @Getter @Setter @NoArgsConstructor(access=AccessLevel.PROTECTED)
public class Category { @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id; @Column(nullable=false,unique=true,length=60) private String name; public Category(String name){this.name=name;} }