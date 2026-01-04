package com.upiiz.cliente_api.controller;

import com.upiiz.cliente_api.dto.ApiResponse;
import com.upiiz.cliente_api.model.Cliente;
import com.upiiz.cliente_api.repository.ClienteRepository;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/api/clientes")
@Tag(name = "Clientes", description = "Operaciones relacionadas con clientes")
public class ClienteController {

    private final ClienteRepository repository;

    public ClienteController(ClienteRepository repository) {
        this.repository = repository;
    }

    // ================== POST ==================
    @Operation(summary = "Registrar un cliente")
    @ApiResponses({
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "201", description = "Cliente creado correctamente"),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "409", description = "Cliente duplicado"),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "500", description = "Error del servidor")
    })
    @PostMapping
    public ResponseEntity<ApiResponse<Cliente>> crear(@RequestBody Cliente cliente) {

        if (repository.existsByCorreo(cliente.getCorreo())) {
            return ResponseEntity.status(HttpStatus.CONFLICT)
                    .body(new ApiResponse<>("ERROR", "Cliente duplicado", null));
        }

        Cliente guardado = repository.save(cliente);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new ApiResponse<>("OK", "Cliente creado correctamente", guardado));
    }

    // ================== GET ==================
    @Operation(summary = "Obtener cliente por ID")
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Cliente>> obtener(@PathVariable Long id) {

        Optional<Cliente> cliente = repository.findById(id);

        if (cliente.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ApiResponse<>("ERROR", "Cliente no encontrado", null));
        }

        return ResponseEntity.ok(
                new ApiResponse<>("OK", "Cliente encontrado", cliente.get()));
    }

    // ================== PUT ==================
    @Operation(summary = "Actualizar cliente")
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<Cliente>> actualizar(
            @PathVariable Long id,
            @RequestBody Cliente cliente) {

        if (!repository.existsById(id)) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ApiResponse<>("ERROR", "Cliente no encontrado", null));
        }

        cliente.setId(id);
        Cliente actualizado = repository.save(cliente);

        return ResponseEntity.ok(
                new ApiResponse<>("OK", "Cliente actualizado", actualizado));
    }

    // ================== DELETE ==================
    @Operation(summary = "Eliminar cliente")
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> eliminar(@PathVariable Long id) {

        if (!repository.existsById(id)) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ApiResponse<>("ERROR", "Cliente no encontrado", null));
        }

        repository.deleteById(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
}
