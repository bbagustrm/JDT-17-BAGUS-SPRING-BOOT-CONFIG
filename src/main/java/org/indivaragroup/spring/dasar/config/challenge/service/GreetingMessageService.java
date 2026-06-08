package org.indivaragroup.spring.dasar.config.challenge.service;

import lombok.RequiredArgsConstructor;
import org.indivaragroup.spring.dasar.config.challenge.config.StoreProperties;
import org.springframework.context.MessageSource;
import org.springframework.stereotype.Service;

import java.util.Locale;

@Service
@RequiredArgsConstructor
public class GreetingMessageService {

    private final MessageSource messageSource;
    private final StoreProperties storeProperties;

    public String getGreeting(Locale locale) {

        return messageSource.getMessage("store.greeting", new Object[]{storeProperties.getName(), storeProperties.getCity()}, locale);
    }

    public String getStatus(Locale locale) {

        String key = storeProperties.getActive() ? "store.status.active" : "store.status.inactive";

        return messageSource.getMessage(key, null, locale);
    }
}