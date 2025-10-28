package com.jio.tmsapp.domain;

import static com.jio.tmsapp.domain.AccountingProfileTestSamples.*;
import static com.jio.tmsapp.domain.AuditInfoTestSamples.*;
import static com.jio.tmsapp.domain.DiscrimTestSamples.*;
import static com.jio.tmsapp.domain.DynamicDataTestSamples.*;
import static com.jio.tmsapp.domain.TransactionTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.jio.tmsapp.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class TransactionTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(Transaction.class);
        Transaction transaction1 = getTransactionSample1();
        Transaction transaction2 = new Transaction();
        assertThat(transaction1).isNotEqualTo(transaction2);

        transaction2.setId(transaction1.getId());
        assertThat(transaction1).isEqualTo(transaction2);

        transaction2 = getTransactionSample2();
        assertThat(transaction1).isNotEqualTo(transaction2);
    }

    @Test
    void dynamicDataTest() {
        Transaction transaction = getTransactionRandomSampleGenerator();
        DynamicData dynamicDataBack = getDynamicDataRandomSampleGenerator();

        transaction.setDynamicData(dynamicDataBack);
        assertThat(transaction.getDynamicData()).isEqualTo(dynamicDataBack);

        transaction.dynamicData(null);
        assertThat(transaction.getDynamicData()).isNull();
    }

    @Test
    void auditInfoTest() {
        Transaction transaction = getTransactionRandomSampleGenerator();
        AuditInfo auditInfoBack = getAuditInfoRandomSampleGenerator();

        transaction.setAuditInfo(auditInfoBack);
        assertThat(transaction.getAuditInfo()).isEqualTo(auditInfoBack);

        transaction.auditInfo(null);
        assertThat(transaction.getAuditInfo()).isNull();
    }

    @Test
    void discrimTest() {
        Transaction transaction = getTransactionRandomSampleGenerator();
        Discrim discrimBack = getDiscrimRandomSampleGenerator();

        transaction.setDiscrim(discrimBack);
        assertThat(transaction.getDiscrim()).isEqualTo(discrimBack);

        transaction.discrim(null);
        assertThat(transaction.getDiscrim()).isNull();
    }

    @Test
    void accountTest() {
        Transaction transaction = getTransactionRandomSampleGenerator();
        AccountingProfile accountingProfileBack = getAccountingProfileRandomSampleGenerator();

        transaction.setAccount(accountingProfileBack);
        assertThat(transaction.getAccount()).isEqualTo(accountingProfileBack);

        transaction.account(null);
        assertThat(transaction.getAccount()).isNull();
    }
}
