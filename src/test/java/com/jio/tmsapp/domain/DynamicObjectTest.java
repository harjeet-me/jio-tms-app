package com.jio.tmsapp.domain;

import static com.jio.tmsapp.domain.DiscrimTestSamples.*;
import static com.jio.tmsapp.domain.DynamicDataTestSamples.*;
import static com.jio.tmsapp.domain.DynamicObjectTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.jio.tmsapp.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class DynamicObjectTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(DynamicObject.class);
        DynamicObject dynamicObject1 = getDynamicObjectSample1();
        DynamicObject dynamicObject2 = new DynamicObject();
        assertThat(dynamicObject1).isNotEqualTo(dynamicObject2);

        dynamicObject2.setId(dynamicObject1.getId());
        assertThat(dynamicObject1).isEqualTo(dynamicObject2);

        dynamicObject2 = getDynamicObjectSample2();
        assertThat(dynamicObject1).isNotEqualTo(dynamicObject2);
    }

    @Test
    void discrimTest() {
        DynamicObject dynamicObject = getDynamicObjectRandomSampleGenerator();
        Discrim discrimBack = getDiscrimRandomSampleGenerator();

        dynamicObject.setDiscrim(discrimBack);
        assertThat(dynamicObject.getDiscrim()).isEqualTo(discrimBack);

        dynamicObject.discrim(null);
        assertThat(dynamicObject.getDiscrim()).isNull();
    }

    @Test
    void dynamicDataTest() {
        DynamicObject dynamicObject = getDynamicObjectRandomSampleGenerator();
        DynamicData dynamicDataBack = getDynamicDataRandomSampleGenerator();

        dynamicObject.setDynamicData(dynamicDataBack);
        assertThat(dynamicObject.getDynamicData()).isEqualTo(dynamicDataBack);

        dynamicObject.dynamicData(null);
        assertThat(dynamicObject.getDynamicData()).isNull();
    }
}
