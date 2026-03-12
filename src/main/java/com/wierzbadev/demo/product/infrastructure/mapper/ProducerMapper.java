package com.wierzbadev.demo.product.infrastructure.mapper;

import com.wierzbadev.demo.product.domain.Producer;
import com.wierzbadev.demo.product.domain.valueobject.CountryName;
import com.wierzbadev.demo.product.domain.valueobject.ProducerId;
import com.wierzbadev.demo.product.domain.valueobject.ProducerName;
import com.wierzbadev.demo.product.infrastructure.entity.ProducerEntity;
import org.springframework.stereotype.Component;

@Component
public class ProducerMapper {

    public Producer toDomain(ProducerEntity e) {
        return Producer.restore(
                ProducerId.from(e.getId()),
                new ProducerName(e.getName()),
                new CountryName(e.getCountry())
        );
    }

    public ProducerEntity toEntity(Producer d) {
        ProducerEntity entity = new ProducerEntity();

        entity.setId(d.getId().id());
        entity.setName(d.getName().value());
        entity.setCountry(d.getCountryName().name());

        return entity;
    }
}
