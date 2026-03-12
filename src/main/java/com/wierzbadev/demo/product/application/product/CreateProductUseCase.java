package com.wierzbadev.demo.product.application.product;

import com.wierzbadev.demo.product.application.UseCase;
import com.wierzbadev.demo.product.application.dto.ProductDto;
import com.wierzbadev.demo.product.domain.*;
import com.wierzbadev.demo.product.domain.valueobject.AttributeName;
import com.wierzbadev.demo.product.domain.valueobject.AttributeValue;
import com.wierzbadev.demo.product.domain.valueobject.ProducerId;
import com.wierzbadev.demo.product.domain.valueobject.ProductName;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.transaction.annotation.Transactional;

import java.util.Map;
import java.util.stream.Collectors;

@UseCase
@RequiredArgsConstructor
@Slf4j
public class CreateProductUseCase {

    private final ProducerRepository producerRepository;
    private final ProductRepository productRepository;

    @Transactional
    public ProductDto execute(CreateProductCommand cmd) {
        Product product = Product.create(new ProductName(cmd.name()));

        ProducerId producerId = ProducerId.from(cmd.producerId());

        Producer producer = producerRepository.findById(producerId)
                        .orElseThrow(() -> new IllegalArgumentException("producer not found"));

        product.addProducer(producer);


        cmd.attributes().forEach((key, value) -> {
            ProductAttribute attribute = ProductAttribute.create(
                    new AttributeName(key), new AttributeValue(value)
            );

            product.addAttribute(attribute);
            log.info("Add product attribute: {} to product: {}", attribute.getId().value(), product.getId().value());
        });


        var saved = productRepository.save(product);
        log.info("Saved product {}", product.getId().value());

        return toDto(saved);
    }

    public ProductDto toDto(Product product) {

        Map<String, String> attributes =
                product.getAttributes()
                        .stream()
                        .collect(Collectors.toMap(
                                a -> a.getName().name(),
                                a -> a.getValue().value()
                        ));

        return new ProductDto(
                product.getId().value(),
                product.getName().value(),
                product.getProducer().getName().value(),
                attributes
        );
    }
}
