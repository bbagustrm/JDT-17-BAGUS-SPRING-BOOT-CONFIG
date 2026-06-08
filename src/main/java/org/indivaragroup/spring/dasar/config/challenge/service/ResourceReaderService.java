package org.indivaragroup.spring.dasar.config.challenge.service;

import lombok.RequiredArgsConstructor;
import org.springframework.core.io.Resource;
import org.springframework.core.io.ResourceLoader;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.nio.charset.StandardCharsets;

@Service
@RequiredArgsConstructor
public class ResourceReaderService {

    private final ResourceLoader resourceLoader;

    public String readBanner() throws IOException {
        Resource resource = resourceLoader.getResource("classpath:banner-store.txt");
        return resource.getContentAsString(StandardCharsets.UTF_8);

    }

}