package com.relatosdepapel.msbookspayments.client;

import org.springframework.stereotype.Component;

@Component
public class BookClientFallback implements BookClient {

    @Override
    public BookDTO getBookById(Long id) {

        BookDTO fallbackDTO = new BookDTO();
        fallbackDTO.setId(id);
        fallbackDTO.setTitle("Servicio de Catálogo No Disponible");
        fallbackDTO.setPrice(0.0);
        return fallbackDTO;
    }
}
