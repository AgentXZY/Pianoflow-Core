package io.pianoflow.core.repository;

import io.pianoflow.core.model.TranscriptionProject;
import org.springframework.stereotype.Repository;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProjectRepository extends JpaRepository<TranscriptionProject,UUID>{

}
