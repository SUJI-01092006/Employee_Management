package com.example.Community_notice.Controller;

import com.example.Community_notice.Model.Notice;
import com.example.Community_notice.Service.NoticeService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class NoticeController {

    @Autowired
    NoticeService service;
    @PostMapping("/api/notices")
    public Notice addNotice(@RequestBody Notice notice) {
        return service.addNotice(notice);
    }
    @GetMapping("/api/notices")
    public List<Notice> getAllNotices() {
        return service.getAllNotices();
    }
    @GetMapping("/api/notices/{id}")
    public ResponseEntity<Notice> getNoticeById(@PathVariable Long id) {
        return service.getNoticeById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/api/notices/{id}")
    public ResponseEntity<Notice> updateNotice(@PathVariable Long id, @RequestBody Notice notice) {
        return service.updateNotice(id, notice)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
    @DeleteMapping("/api/notices/{id}")
    public ResponseEntity<String> deleteNotice(@PathVariable Long id) {
        if (service.deleteNotice(id)) {
            return ResponseEntity.ok("Notice deleted successfully");
        }
        return ResponseEntity.notFound().build();
    }
}