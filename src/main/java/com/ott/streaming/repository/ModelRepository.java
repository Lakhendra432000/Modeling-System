package com.ott.streaming.repository;

import com.ott.streaming.model.Models;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.ui.Model;

public interface ModelRepository extends JpaRepository<Models, Integer> {
}
