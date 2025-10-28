package com.jio.tmsapp.domain;

import static com.jio.tmsapp.domain.AuditInfoTestSamples.*;
import static com.jio.tmsapp.domain.CompanyProfileTestSamples.*;
import static com.jio.tmsapp.domain.DiscrimTestSamples.*;
import static com.jio.tmsapp.domain.DynamicDataTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.jio.tmsapp.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class CompanyProfileTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(CompanyProfile.class);
        CompanyProfile companyProfile1 = getCompanyProfileSample1();
        CompanyProfile companyProfile2 = new CompanyProfile();
        assertThat(companyProfile1).isNotEqualTo(companyProfile2);

        companyProfile2.setId(companyProfile1.getId());
        assertThat(companyProfile1).isEqualTo(companyProfile2);

        companyProfile2 = getCompanyProfileSample2();
        assertThat(companyProfile1).isNotEqualTo(companyProfile2);
    }

    @Test
    void dynamicDataTest() {
        CompanyProfile companyProfile = getCompanyProfileRandomSampleGenerator();
        DynamicData dynamicDataBack = getDynamicDataRandomSampleGenerator();

        companyProfile.setDynamicData(dynamicDataBack);
        assertThat(companyProfile.getDynamicData()).isEqualTo(dynamicDataBack);

        companyProfile.dynamicData(null);
        assertThat(companyProfile.getDynamicData()).isNull();
    }

    @Test
    void auditInfoTest() {
        CompanyProfile companyProfile = getCompanyProfileRandomSampleGenerator();
        AuditInfo auditInfoBack = getAuditInfoRandomSampleGenerator();

        companyProfile.setAuditInfo(auditInfoBack);
        assertThat(companyProfile.getAuditInfo()).isEqualTo(auditInfoBack);

        companyProfile.auditInfo(null);
        assertThat(companyProfile.getAuditInfo()).isNull();
    }

    @Test
    void discrimTest() {
        CompanyProfile companyProfile = getCompanyProfileRandomSampleGenerator();
        Discrim discrimBack = getDiscrimRandomSampleGenerator();

        companyProfile.setDiscrim(discrimBack);
        assertThat(companyProfile.getDiscrim()).isEqualTo(discrimBack);

        companyProfile.discrim(null);
        assertThat(companyProfile.getDiscrim()).isNull();
    }
}
