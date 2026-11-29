package com.example.Community_notice.Repo;

import com.example.Community_notice.Model.Notice;
import org.springframework.data.jpa.repository.JpaRepository;

public interface NoticeRepo extends JpaRepository<Notice, Long> {

}