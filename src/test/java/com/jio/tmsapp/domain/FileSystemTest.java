package com.jio.tmsapp.domain;

import static com.jio.tmsapp.domain.AuditInfoTestSamples.*;
import static com.jio.tmsapp.domain.DiscrimTestSamples.*;
import static com.jio.tmsapp.domain.DynamicDataTestSamples.*;
import static com.jio.tmsapp.domain.FileEnvelopeTestSamples.*;
import static com.jio.tmsapp.domain.FileSystemTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.jio.tmsapp.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class FileSystemTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(FileSystem.class);
        FileSystem fileSystem1 = getFileSystemSample1();
        FileSystem fileSystem2 = new FileSystem();
        assertThat(fileSystem1).isNotEqualTo(fileSystem2);

        fileSystem2.setId(fileSystem1.getId());
        assertThat(fileSystem1).isEqualTo(fileSystem2);

        fileSystem2 = getFileSystemSample2();
        assertThat(fileSystem1).isNotEqualTo(fileSystem2);
    }

    @Test
    void dynamicDataTest() {
        FileSystem fileSystem = getFileSystemRandomSampleGenerator();
        DynamicData dynamicDataBack = getDynamicDataRandomSampleGenerator();

        fileSystem.setDynamicData(dynamicDataBack);
        assertThat(fileSystem.getDynamicData()).isEqualTo(dynamicDataBack);

        fileSystem.dynamicData(null);
        assertThat(fileSystem.getDynamicData()).isNull();
    }

    @Test
    void auditInfoTest() {
        FileSystem fileSystem = getFileSystemRandomSampleGenerator();
        AuditInfo auditInfoBack = getAuditInfoRandomSampleGenerator();

        fileSystem.setAuditInfo(auditInfoBack);
        assertThat(fileSystem.getAuditInfo()).isEqualTo(auditInfoBack);

        fileSystem.auditInfo(null);
        assertThat(fileSystem.getAuditInfo()).isNull();
    }

    @Test
    void discrimTest() {
        FileSystem fileSystem = getFileSystemRandomSampleGenerator();
        Discrim discrimBack = getDiscrimRandomSampleGenerator();

        fileSystem.setDiscrim(discrimBack);
        assertThat(fileSystem.getDiscrim()).isEqualTo(discrimBack);

        fileSystem.discrim(null);
        assertThat(fileSystem.getDiscrim()).isNull();
    }

    @Test
    void fileEnvelopeTest() {
        FileSystem fileSystem = getFileSystemRandomSampleGenerator();
        FileEnvelope fileEnvelopeBack = getFileEnvelopeRandomSampleGenerator();

        fileSystem.setFileEnvelope(fileEnvelopeBack);
        assertThat(fileSystem.getFileEnvelope()).isEqualTo(fileEnvelopeBack);

        fileSystem.fileEnvelope(null);
        assertThat(fileSystem.getFileEnvelope()).isNull();
    }
}
