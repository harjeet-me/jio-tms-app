package com.jio.tmsapp.domain;

import static com.jio.tmsapp.domain.AccountingProfileTestSamples.*;
import static com.jio.tmsapp.domain.AuditInfoTestSamples.*;
import static com.jio.tmsapp.domain.DiscrimTestSamples.*;
import static com.jio.tmsapp.domain.DynamicDataTestSamples.*;
import static com.jio.tmsapp.domain.TransactionTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.jio.tmsapp.web.rest.TestUtil;
import java.util.HashSet;
import java.util.Set;
import org.junit.jupiter.api.Test;

class AccountingProfileTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(AccountingProfile.class);
        AccountingProfile accountingProfile1 = getAccountingProfileSample1();
        AccountingProfile accountingProfile2 = new AccountingProfile();
        assertThat(accountingProfile1).isNotEqualTo(accountingProfile2);

        accountingProfile2.setId(accountingProfile1.getId());
        assertThat(accountingProfile1).isEqualTo(accountingProfile2);

        accountingProfile2 = getAccountingProfileSample2();
        assertThat(accountingProfile1).isNotEqualTo(accountingProfile2);
    }

    @Test
    void dynamicDataTest() {
        AccountingProfile accountingProfile = getAccountingProfileRandomSampleGenerator();
        DynamicData dynamicDataBack = getDynamicDataRandomSampleGenerator();

        accountingProfile.setDynamicData(dynamicDataBack);
        assertThat(accountingProfile.getDynamicData()).isEqualTo(dynamicDataBack);

        accountingProfile.dynamicData(null);
        assertThat(accountingProfile.getDynamicData()).isNull();
    }

    @Test
    void auditInfoTest() {
        AccountingProfile accountingProfile = getAccountingProfileRandomSampleGenerator();
        AuditInfo auditInfoBack = getAuditInfoRandomSampleGenerator();

        accountingProfile.setAuditInfo(auditInfoBack);
        assertThat(accountingProfile.getAuditInfo()).isEqualTo(auditInfoBack);

        accountingProfile.auditInfo(null);
        assertThat(accountingProfile.getAuditInfo()).isNull();
    }

    @Test
    void transactionTest() {
        AccountingProfile accountingProfile = getAccountingProfileRandomSampleGenerator();
        Transaction transactionBack = getTransactionRandomSampleGenerator();

        accountingProfile.addTransaction(transactionBack);
        assertThat(accountingProfile.getTransactions()).containsOnly(transactionBack);
        assertThat(transactionBack.getAccount()).isEqualTo(accountingProfile);

        accountingProfile.removeTransaction(transactionBack);
        assertThat(accountingProfile.getTransactions()).doesNotContain(transactionBack);
        assertThat(transactionBack.getAccount()).isNull();

        accountingProfile.transactions(new HashSet<>(Set.of(transactionBack)));
        assertThat(accountingProfile.getTransactions()).containsOnly(transactionBack);
        assertThat(transactionBack.getAccount()).isEqualTo(accountingProfile);

        accountingProfile.setTransactions(new HashSet<>());
        assertThat(accountingProfile.getTransactions()).doesNotContain(transactionBack);
        assertThat(transactionBack.getAccount()).isNull();
    }

    @Test
    void discrimTest() {
        AccountingProfile accountingProfile = getAccountingProfileRandomSampleGenerator();
        Discrim discrimBack = getDiscrimRandomSampleGenerator();

        accountingProfile.setDiscrim(discrimBack);
        assertThat(accountingProfile.getDiscrim()).isEqualTo(discrimBack);

        accountingProfile.discrim(null);
        assertThat(accountingProfile.getDiscrim()).isNull();
    }
}
