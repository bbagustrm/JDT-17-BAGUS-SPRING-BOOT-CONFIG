package org.indivaragroup.spring.dasar.config.challenge.runner;

import lombok.RequiredArgsConstructor;
import org.indivaragroup.spring.dasar.config.challenge.service.GreetingMessageService;
import org.indivaragroup.spring.dasar.config.challenge.service.ResourceReaderService;
import org.indivaragroup.spring.dasar.config.challenge.service.StoreInfoService;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

import java.util.Locale;

@Component
@RequiredArgsConstructor
public class AppRunner implements ApplicationRunner {

    private final StoreInfoService storeInfoService;
    private final GreetingMessageService greetingMessageService;
    private final ResourceReaderService resourceReaderService;

    @Override
    public void run(ApplicationArguments args) throws Exception {
        // 1. Print banner
        System.out.println(resourceReaderService.readBanner());

        System.out.println();

        // 2. Print store info
        storeInfoService.printStoreInfo();

        System.out.println();

        System.out.println("[EN]");
        System.out.println(greetingMessageService.getGreeting(Locale.ENGLISH));
        System.out.println(greetingMessageService.getStatus(Locale.ENGLISH)
        );

        System.out.println();

        System.out.println("[ID]");
        System.out.println(greetingMessageService.getGreeting(new Locale("id")));
        System.out.println(greetingMessageService.getStatus(new Locale("id")));
    }
}