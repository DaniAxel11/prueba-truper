package com.dagm.testing.infrastructure.api;

import com.dagm.testing.application.dto.ProductoDto;
import com.dagm.testing.infrastructure.service.ProductoService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(
        value = "/order",
        produces = MediaType.APPLICATION_JSON_VALUE
)
@RequiredArgsConstructor
public class OrdenController {

    private final ProductoService service;

    @PostMapping("/save")
    public ResponseEntity<?> save(@RequestBody ProductoDto productosDto) {

        var response = service.save(productosDto);
        return response != null
                ? ResponseEntity.status(HttpStatus.CREATED).body(response)
                : ResponseEntity.badRequest().build();

    }


}
