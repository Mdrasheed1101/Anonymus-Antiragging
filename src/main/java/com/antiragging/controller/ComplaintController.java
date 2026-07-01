

package com.antiragging.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.antiragging.entity.Complaint;
import com.antiragging.service.ComplaintService;

@RestController
@RequestMapping("/complaint")
public class ComplaintController {

    @Autowired
    private ComplaintService service;

    @PostMapping("/submit")
    public Complaint submit(@RequestBody Complaint c) {
        return service.submit(c);
    }

    @GetMapping("/all")
    public List<Complaint> getAll() {
        return service.getAll();
    }

    @PutMapping("/status/{id}")
    public Complaint update(@PathVariable Long id, @RequestParam String status) {
        return service.updateStatus(id, status);
    }
}