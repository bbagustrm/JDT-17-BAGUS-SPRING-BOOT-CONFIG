package org.indivaragroup.spring.dasar.config.resource.file;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class ResourceSampleLoaderTest {


    @Autowired
    private RecourceSampleLoader recourceSampleLoader;

    @Test
    void testResourceSampleLoader()  throws Exception {
        recourceSampleLoader.sampleResource();
    }

}
