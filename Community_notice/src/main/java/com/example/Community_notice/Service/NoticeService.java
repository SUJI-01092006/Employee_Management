package com.example.Community_notice.Service;

import com.example.Community_notice.Model.Notice;
import com.example.Community_notice.Repo.NoticeRepo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class NoticeService {

    @Autowired
    NoticeRepo repo;
    public Notice addNotice(Notice notice) {
        return repo.save(notice);
    }
    public List<Notice> getAllNotices() {
        return repo.findAll();
    }
    public Optional<Notice> getNoticeById(Long id) {
        return repo.findById(id);
    }
    public Optional<Notice> updateNotice(Long id, Notice notice) {
        return repo.findById(id).map(existingNotice -> {
            existingNotice.setTitle(notice.getTitle());
            existingNotice.setDescription(notice.getDescription());
            existingNotice.setCategory(notice.getCategory());
            existingNotice.setPostedBy(notice.getPostedBy());
            return repo.save(existingNotice);
        });
    }
    public boolean deleteNotice(Long id) {
        if (repo.existsById(id)) {
            repo.deleteById(id);
            return true;
        }
        return false;
    }
}