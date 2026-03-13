package com.klef.fsad.exam.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Transport 
{
   @Id
   private int transportid;

   private String name;
   private String date;
   private String status;

   public int getTransportid() {
      return transportid;
   }

   public void setTransportid(int transportid) {
      this.transportid = transportid;
   }

   public String getName() {
      return name;
   }

   public void setName(String name) {
      this.name = name;
   }

   public String getDate() {
      return date;
   }

   public void setDate(String date) {
      this.date = date;
   }

   public String getStatus() {
      return status;
   }

   public void setStatus(String status) {
      this.status = status;
   }
}