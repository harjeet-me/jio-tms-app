package com.jio.tmsapp.domain;

import static com.jio.tmsapp.domain.DiscrimTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.jio.tmsapp.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class DiscrimTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(Discrim.class);
        Discrim discrim1 = getDiscrimSample1();
        Discrim discrim2 = new Discrim();
        assertThat(discrim1).isNotEqualTo(discrim2);

        discrim2.setId(discrim1.getId());
        assertThat(discrim1).isEqualTo(discrim2);

        discrim2 = getDiscrimSample2();
        assertThat(discrim1).isNotEqualTo(discrim2);
    }
}
