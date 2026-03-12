package com.wierzbadev.demo.product.domain;

import com.wierzbadev.demo.product.domain.valueobject.CountryName;
import com.wierzbadev.demo.product.domain.valueobject.ProducerId;
import com.wierzbadev.demo.product.domain.valueobject.ProducerName;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public class Producer {

    private final ProducerId id;

    private ProducerName name;

    private CountryName countryName;

    public void update(ProducerName name, CountryName country) {
        if (name != null) {
            this.name = name;
        }

        if (country != null) {
            this.countryName = country;
        }
    }

    public static Producer restore(
            ProducerId id,
            ProducerName name,
            CountryName countryName
    ) {
        return new Producer(
                id,
                name,
                countryName
        );
    }

    public static Producer create(
            ProducerName name,
            CountryName countryName
    ) {
        return new Producer(
                ProducerId.newId(),
                name,
                countryName
        );
    }
}
