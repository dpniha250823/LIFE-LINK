package com.lifelink.lifelink.entity;
import jakarta.persistence.*;
@Entity
@Table(name="blood_inventory")
public class BloodInventory {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Column(nullable=false,unique=true) private String bloodGroup;
 private int units;
 private int lowStockLevel=10;
 public Long getId(){return id;} public void setId(Long v){id=v;}
 public String getBloodGroup(){return bloodGroup;} public void setBloodGroup(String v){bloodGroup=v;}
 public int getUnits(){return units;} public void setUnits(int v){units=v;}
 public int getLowStockLevel(){return lowStockLevel;} public void setLowStockLevel(int v){lowStockLevel=v;}
}
