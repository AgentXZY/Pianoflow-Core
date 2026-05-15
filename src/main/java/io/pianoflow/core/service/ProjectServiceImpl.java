package io.pianoflow.core.service;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.time.LocalDateTime;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import io.pianoflow.core.model.ProjectStatus;
import io.pianoflow.core.model.TranscriptionProject;
import io.pianoflow.core.repository.ProjectRepository;

@Service
public class ProjectServiceImpl implements ProjectService{

    private final ProjectRepository projectRepository;
    
    // SETS THE PERMANENT FOLDER PATH ON YOUR HARD DRIVE WHERE ALL UPLOADED AUDIO FILES WILL BE STORED
    private final Path rootLocation = Paths.get("uploads");

    public ProjectServiceImpl(ProjectRepository projectRepository) {
        this.projectRepository = projectRepository;
    }

    public TranscriptionProject createProject(MultipartFile file) throws IOException {
        try {
        	Files.createDirectories(rootLocation);
        } catch(IOException e) {
        	throw new IOException("Could not initialize storage folder!", e);
        }

        // Logic 2: Unique File Naming
        String originalFileName = file.getOriginalFilename();
        String uniqueFileName = UUID.randomUUID().toString() + "_" + originalFileName;
        Path destinationFile = this.rootLocation.resolve(Paths.get(uniqueFileName));
        
        // Logic 3: Transfer the File
        try {
        	InputStream inputStream = file.getInputStream();
        	Files.copy(inputStream, destinationFile, StandardCopyOption.REPLACE_EXISTING);
        } catch(IOException e) {
        	throw new IOException("Failed to store file " + uniqueFileName, e);
        }

        // Logic 4: Database Synchronization
        TranscriptionProject transcriptionProject = new TranscriptionProject();
        transcriptionProject.setFileName(uniqueFileName);
        transcriptionProject.setStatus(ProjectStatus.UPLOADED);
     // 1. Set the storage path (Absolute path is best for external engines)
        transcriptionProject.setStoragePath(destinationFile.toAbsolutePath().toString());

        // 2. Set the creation time
        transcriptionProject.setTime(LocalDateTime.now());

        // Logic 5: Persist
		return projectRepository.save(transcriptionProject);
	}
}