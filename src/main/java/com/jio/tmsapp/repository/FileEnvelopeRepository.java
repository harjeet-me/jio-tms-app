package com.jio.tmsapp.repository;

import com.jio.tmsapp.domain.FileEnvelope;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the FileEnvelope entity.
 */
@Repository
public interface FileEnvelopeRepository extends JpaRepository<FileEnvelope, Long> {
    default Optional<FileEnvelope> findOneWithEagerRelationships(Long id) {
        return this.findOneWithToOneRelationships(id);
    }

    default List<FileEnvelope> findAllWithEagerRelationships() {
        return this.findAllWithToOneRelationships();
    }

    default Page<FileEnvelope> findAllWithEagerRelationships(Pageable pageable) {
        return this.findAllWithToOneRelationships(pageable);
    }

    @Query(
        value = "select fileEnvelope from FileEnvelope fileEnvelope left join fetch fileEnvelope.owner",
        countQuery = "select count(fileEnvelope) from FileEnvelope fileEnvelope"
    )
    Page<FileEnvelope> findAllWithToOneRelationships(Pageable pageable);

    @Query("select fileEnvelope from FileEnvelope fileEnvelope left join fetch fileEnvelope.owner")
    List<FileEnvelope> findAllWithToOneRelationships();

    @Query("select fileEnvelope from FileEnvelope fileEnvelope left join fetch fileEnvelope.owner where fileEnvelope.id =:id")
    Optional<FileEnvelope> findOneWithToOneRelationships(@Param("id") Long id);
}
