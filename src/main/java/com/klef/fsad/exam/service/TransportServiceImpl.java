package com.klef.fsad.exam.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.klef.fsad.exam.model.Transport;
import com.klef.fsad.exam.repository.TransportRepository;

@Service
public class TransportServiceImpl implements TransportService
{

    @Autowired
    private TransportRepository transportRepository;

    @Override
    public Transport addTransport(Transport t)
    {
        return transportRepository.save(t);
    }

    @Override
    public void deleteTransport(int id)
    {
        transportRepository.deleteById(id);
    }
}