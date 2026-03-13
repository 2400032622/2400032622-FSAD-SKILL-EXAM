package com.klef.fsad.exam.service;

import com.klef.fsad.exam.entity.Transport;

public interface TransportService 
{
   public Transport addTransport(Transport t);

   public String deleteTransport(int id);
}