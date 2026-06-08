package org.indivaragroup.spring.dasar.config.resource.i18n;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.MessageSource;

import java.util.Locale;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest
public class MessageSourceConfigurationTest {
    @Autowired
    private MessageSource messageSource;

    @Test
    void testHelloEnglish() {
        String message = messageSource.getMessage(
                "error.field.messages.name",
                new Object[]{"buahlil"},
                Locale.ENGLISH
        );

        assertEquals(
                "this name [buahlil] is already exists",
                message
        );
    }

    @Test
    void testHelloIndonesian() {
        String message = messageSource.getMessage(
                "error.field.messages.name",
                new Object[]{"buahlil"},
                Locale.of("id")
        );

        assertEquals(
                "nama ini [buahlil] sudah ada",
                message
        );
    }


}
