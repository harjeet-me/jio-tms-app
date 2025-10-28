package com.jio.tmsapp.domain;

import static com.jio.tmsapp.domain.AccountHistoryTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.jio.tmsapp.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class AccountHistoryTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(AccountHistory.class);
        AccountHistory accountHistory1 = getAccountHistorySample1();
        AccountHistory accountHistory2 = new AccountHistory();
        assertThat(accountHistory1).isNotEqualTo(accountHistory2);

        accountHistory2.setId(accountHistory1.getId());
        assertThat(accountHistory1).isEqualTo(accountHistory2);

        accountHistory2 = getAccountHistorySample2();
        assertThat(accountHistory1).isNotEqualTo(accountHistory2);
    }
}
