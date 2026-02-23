package com.example.tarea1.service;


import com.example.tarea1.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

@Slf4j
@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;


    @KafkaListener(topics = "precio-topic", groupId = "precio-groupId")
    public void consumirPrecio(String mensaje){
        log.info("Mensaje recibido: {}", mensaje);

        String[] datos = mensaje.split(":");
        Long id = Long.valueOf(datos[0]);
        Double nuevoPrecio = Double.valueOf(datos[1]);

        productRepository.findById(id)
                .switchIfEmpty(Mono.fromRunnable(() -> log.warn("No se encontro el producto con su ID: {} ", id)))
                .flatMap(product -> {
                    log.info("Actualizando {} de {} a {} ", product.getNombre(), product.getPrecio(), nuevoPrecio);
                    product.setPrecio(nuevoPrecio);
                    return productRepository.save(product);
                })
                .subscribe();

    }

}
