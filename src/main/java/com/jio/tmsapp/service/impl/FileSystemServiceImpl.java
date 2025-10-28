package com.jio.tmsapp.service.impl;

import com.jio.tmsapp.domain.FileSystem;
import com.jio.tmsapp.repository.FileSystemRepository;
import com.jio.tmsapp.service.FileSystemService;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.jio.tmsapp.domain.FileSystem}.
 */
@Service
@Transactional
public class FileSystemServiceImpl implements FileSystemService {

    private static final Logger LOG = LoggerFactory.getLogger(FileSystemServiceImpl.class);

    private final FileSystemRepository fileSystemRepository;

    public FileSystemServiceImpl(FileSystemRepository fileSystemRepository) {
        this.fileSystemRepository = fileSystemRepository;
    }

    @Override
    public FileSystem save(FileSystem fileSystem) {
        LOG.debug("Request to save FileSystem : {}", fileSystem);
        return fileSystemRepository.save(fileSystem);
    }

    @Override
    public FileSystem update(FileSystem fileSystem) {
        LOG.debug("Request to update FileSystem : {}", fileSystem);
        return fileSystemRepository.save(fileSystem);
    }

    @Override
    public Optional<FileSystem> partialUpdate(FileSystem fileSystem) {
        LOG.debug("Request to partially update FileSystem : {}", fileSystem);

        return fileSystemRepository
            .findById(fileSystem.getId())
            .map(existingFileSystem -> {
                if (fileSystem.getName() != null) {
                    existingFileSystem.setName(fileSystem.getName());
                }
                if (fileSystem.getData() != null) {
                    existingFileSystem.setData(fileSystem.getData());
                }
                if (fileSystem.getDataContentType() != null) {
                    existingFileSystem.setDataContentType(fileSystem.getDataContentType());
                }
                if (fileSystem.getExt() != null) {
                    existingFileSystem.setExt(fileSystem.getExt());
                }
                if (fileSystem.getExtDirctory() != null) {
                    existingFileSystem.setExtDirctory(fileSystem.getExtDirctory());
                }
                if (fileSystem.getUrl() != null) {
                    existingFileSystem.setUrl(fileSystem.getUrl());
                }

                return existingFileSystem;
            })
            .map(fileSystemRepository::save);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<FileSystem> findAll(Pageable pageable) {
        LOG.debug("Request to get all FileSystems");
        return fileSystemRepository.findAll(pageable);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<FileSystem> findOne(Long id) {
        LOG.debug("Request to get FileSystem : {}", id);
        return fileSystemRepository.findById(id);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete FileSystem : {}", id);
        fileSystemRepository.deleteById(id);
    }
}
