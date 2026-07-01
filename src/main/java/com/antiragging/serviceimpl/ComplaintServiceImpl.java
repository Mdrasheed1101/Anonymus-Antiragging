
package com.antiragging.serviceimpl;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.antiragging.entity.Complaint;
import com.antiragging.repository.ComplaintRepository;
import com.antiragging.service.ComplaintService;

@Service
public class ComplaintServiceImpl implements ComplaintService {

    @Autowired
    private ComplaintRepository repo;

    @Override
    public Complaint submit(Complaint complaint) {

        complaint.setStatus("PENDING");
        complaint.setCreatedAt(LocalDateTime.now());

        return repo.save(complaint);
    }

    @Override
    public List<Complaint> getAll() {
        return repo.findAll();
    }

    @Override
    public Complaint updateStatus(Long id, String status) {

        Complaint c = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Not found"));

        c.setStatus(status);
        return repo.save(c);
    }
}