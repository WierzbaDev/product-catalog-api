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

    public void updateProducer(ProducerName name) {
        this.name = name;
    }

    public void updateCountryName(CountryName countryName) {
        this.countryName = countryName;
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
