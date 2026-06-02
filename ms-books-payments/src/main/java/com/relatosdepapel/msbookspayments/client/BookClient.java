package com.relatosdepapel.msbookspayments.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "MS-BOOKS-CATALOGUE", fallback = BookClientFallback.class)
public interface BookClient {


    @GetMapping("/books/{id}")
    BookDTO getBookById(@PathVariable("id") Long id);


    class BookDTO {
        private Long id;
        private String title;
        private double price;

        public Long getId() { return id; }
        public void setId(Long id) { this.id = id; }
        public String getTitle() { return title; }
        public void setTitle(String title) { this.title = title; }
        public double getPrice() { return price; }
        public void setPrice(double price) { this.price = price; }
    }
}
