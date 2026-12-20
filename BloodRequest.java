package com.lifelink.lifelink.entity;
import jakarta.persistence.*;
import java.time.LocalDateTime;
@Entity
@Table(name="blood_requests")
public class BloodRequest {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 private String hospitalName; private String contactName; private String phone;
 private String bloodGroup; private int units; private String urgency;
 private String city; private String status="PENDING"; private LocalDateTime createdAt;
 @PrePersist void created(){createdAt=LocalDateTime.now();}
 public Long getId(){return id;} public void setId(Long v){id=v;}
 public String getHospitalName(){return hospitalName;} public void setHospitalName(String v){hospitalName=v;}
 public String getContactName(){return contactName;} public void setContactName(String v){contactName=v;}
 public String getPhone(){return phone;} public void setPhone(String v){phone=v;}
 public String getBloodGroup(){return bloodGroup;} public void setBloodGroup(String v){bloodGroup=v;}
 public int getUnits(){return units;} public void setUnits(int v){units=v;}
 public String getUrgency(){return urgency;} public void setUrgency(String v){urgency=v;}
 public String getCity(){return city;} public void setCity(String v){city=v;}
 public String getStatus(){return status;} public void setStatus(String v){status=v;}
 public LocalDateTime getCreatedAt(){return createdAt;}
}
