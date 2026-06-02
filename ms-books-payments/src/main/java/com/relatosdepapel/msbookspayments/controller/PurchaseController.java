package com.relatosdepapel.msbookspayments.controller;

import com.relatosdepapel.msbookspayments.client.BookClient;
import com.relatosdepapel.msbookspayments.model.Purchase;
import com.relatosdepapel.msbookspayments.repository.PurchaseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/purchases")
public class PurchaseController {

    private final PurchaseRepository purchaseRepository;
    private final BookClient bookClient;

    @Autowired
    public PurchaseController(PurchaseRepository purchaseRepository, BookClient bookClient) {
        this.purchaseRepository = purchaseRepository;
        this.bookClient = bookClient;
    }

    @GetMapping
    public List<Purchase> getAllPurchases() {
        return purchaseRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Purchase> getPurchaseById(@PathVariable Long id) {
        return purchaseRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePurchase (@PathVariable Long id) {
        if (!purchaseRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        purchaseRepository.deleteById(id);
        return ResponseEntity.ok().build();
    }

    @PostMapping
    public ResponseEntity<?> registerPurchase(@RequestBody PurchaseRequest request) {

        BookClient.BookDTO book = bookClient.getBookById(request.getBookId());

        if (book == null || book.getId() == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Libro no encontrado en catálogo");
        }

        Purchase purchase = new Purchase();
        purchase.setBookId(book.getId());
        purchase.setQuantity(request.getQuantity());
        purchase.setTotalPrice(request.getQuantity() * book.getPrice());
        purchase.setDate(LocalDateTime.now());

        Purchase saved = purchaseRepository.save(purchase);

        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

}
