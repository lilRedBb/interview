package com.bfteam2.interviews.repository;

import com.bfteam2.interviews.model.Project;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProjectRepository extends JpaRepository<Project, Long> {
}
