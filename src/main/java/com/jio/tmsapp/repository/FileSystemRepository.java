package com.jio.tmsapp.repository;

import com.jio.tmsapp.domain.FileSystem;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the FileSystem entity.
 */
@SuppressWarnings("unused")
@Repository
public interface FileSystemRepository extends JpaRepository<FileSystem, Long> {}
