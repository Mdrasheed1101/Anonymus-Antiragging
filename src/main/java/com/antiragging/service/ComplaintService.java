package com.antiragging.service;

import com.antiragging.entity.Complaint;
import java.util.List;

public interface ComplaintService {

    Complaint submit(Complaint complaint);

    List<Complaint> getAll();

    Complaint updateStatus(Long id, String status);
}