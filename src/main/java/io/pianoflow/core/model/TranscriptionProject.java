package io.pianoflow.core.model;

import java.time.LocalDateTime;
import java.util.UUID;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class TranscriptionProject {
	
	public TranscriptionProject() {
	}
	
	@Id
	@GeneratedValue(strategy = GenerationType.UUID)
	private UUID id;

	private ProjectStatus status;
	private String fileName;
	private String storagePath;
	private LocalDateTime time;

	public void setId(UUID id) {
		this.id = id;
	}

	public void setStatus(ProjectStatus status) {
		this.status = status;
	}

	public void setFileName(String fileName) {
		this.fileName = fileName;
	}

	public void setStoragePath(String storagePath) {
		this.storagePath = storagePath;
	}

	public void setTime(LocalDateTime time) {
		this.time = time;
	}

	public UUID getId() {
		return id;
	}

	public ProjectStatus getStatus() {
		return status;
	}

	public String getFileName() {
		return fileName;
	}

	public String getStoragePath() {
		return storagePath;
	}

	public LocalDateTime getTime() {
		return time;
	}

}
