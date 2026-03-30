package com.winwin.authapi.repo;

import com.winwin.authapi.model.ProcessingLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface ProcessingLogRepo extends JpaRepository<ProcessingLog, UUID> {
}
