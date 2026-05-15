package io.pianoflow.core.service;

import java.io.IOException;
import org.springframework.web.multipart.MultipartFile;
import io.pianoflow.core.model.TranscriptionProject;

public interface ProjectService {
	public TranscriptionProject createProject(MultipartFile file) throws IOException;
}
