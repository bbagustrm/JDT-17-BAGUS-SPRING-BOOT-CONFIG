package org.indivaragroup.spring.dasar.config.challenge.config;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;
import org.springframework.validation.annotation.Validated;

@ConfigurationProperties(prefix = "store")
@Validated
@Component
public class StoreProperties {

    @NotBlank
    private String name;

    @NotBlank
    private String city;

    private String currency;

    @Min(1)
    private Integer maxDailyOrder;

    private Boolean active;

    // getter dan setter

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public Integer getMaxDailyOrder() {
        return maxDailyOrder;
    }

    public void setMaxDailyOrder(Integer maxDailyOrder) {
        this.maxDailyOrder = maxDailyOrder;
    }

    public Boolean getActive() {
        return active;
    }

    public void setActive(Boolean active) {
        this.active = active;
    }
}