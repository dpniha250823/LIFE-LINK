package com.lifelink.lifelink.entity;
import jakarta.persistence.*;
@Entity
@Table(name="donation_camps")
public class DonationCamp {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 private String title; private String venue; private String city; private String campDate; private String organizer; private String status="PLANNED";
 public Long getId(){return id;} public void setId(Long v){id=v;}
 public String getTitle(){return title;} public void setTitle(String v){title=v;}
 public String getVenue(){return venue;} public void setVenue(String v){venue=v;}
 public String getCity(){return city;} public void setCity(String v){city=v;}
 public String getCampDate(){return campDate;} public void setCampDate(String v){campDate=v;}
 public String getOrganizer(){return organizer;} public void setOrganizer(String v){organizer=v;}
 public String getStatus(){return status;} public void setStatus(String v){status=v;}
}
