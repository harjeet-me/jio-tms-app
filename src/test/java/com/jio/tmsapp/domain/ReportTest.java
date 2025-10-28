package com.jio.tmsapp.domain;

import static com.jio.tmsapp.domain.AuditInfoTestSamples.*;
import static com.jio.tmsapp.domain.DiscrimTestSamples.*;
import static com.jio.tmsapp.domain.DynamicDataTestSamples.*;
import static com.jio.tmsapp.domain.ReportTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.jio.tmsapp.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class ReportTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(Report.class);
        Report report1 = getReportSample1();
        Report report2 = new Report();
        assertThat(report1).isNotEqualTo(report2);

        report2.setId(report1.getId());
        assertThat(report1).isEqualTo(report2);

        report2 = getReportSample2();
        assertThat(report1).isNotEqualTo(report2);
    }

    @Test
    void dynamicDataTest() {
        Report report = getReportRandomSampleGenerator();
        DynamicData dynamicDataBack = getDynamicDataRandomSampleGenerator();

        report.setDynamicData(dynamicDataBack);
        assertThat(report.getDynamicData()).isEqualTo(dynamicDataBack);

        report.dynamicData(null);
        assertThat(report.getDynamicData()).isNull();
    }

    @Test
    void auditInfoTest() {
        Report report = getReportRandomSampleGenerator();
        AuditInfo auditInfoBack = getAuditInfoRandomSampleGenerator();

        report.setAuditInfo(auditInfoBack);
        assertThat(report.getAuditInfo()).isEqualTo(auditInfoBack);

        report.auditInfo(null);
        assertThat(report.getAuditInfo()).isNull();
    }

    @Test
    void discrimTest() {
        Report report = getReportRandomSampleGenerator();
        Discrim discrimBack = getDiscrimRandomSampleGenerator();

        report.setDiscrim(discrimBack);
        assertThat(report.getDiscrim()).isEqualTo(discrimBack);

        report.discrim(null);
        assertThat(report.getDiscrim()).isNull();
    }
}
