
package com.barberia.backend.ventas.controller;

import com.barberia.backend.ventas.dto.*;
import com.barberia.backend.ventas.model.*;
import com.barberia.backend.ventas.service.VentaService;
import jakarta.validation.Valid;

import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;
import java.util.Map;

@Tag(
        name = "Ventas",
        description = "API para registrar, consultar, actualizar y anular ventas de BarberIA."
)
@RestController
@RequestMapping("/api/ventas")
@CrossOrigin(origins = {
        "http://127.0.0.1:5500",
        "http://localhost:5500",
        "http://127.0.0.1:5501",
        "http://localhost:5501"
})
public class VentaController {

    private final VentaService service;

    public VentaController(VentaService service) {
        this.service = service;
    }

    // GET: Consultar todas las ventas
    @Operation(
            summary = "Listar ventas",
            description = "Consulta todas las ventas o permite filtrarlas por estado."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Consulta exitosa"
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Estado no válido",
                    content = @Content
            )
    })
    @GetMapping
    public ResponseEntity<List<Venta>> listar(

            @Parameter(
                    description = "Filtrar ventas por estado",
                    example = "REGISTRADA"
            )
            @RequestParam(required = false) EstadoVenta estado) {

        if (estado != null) {
            return ResponseEntity.ok(
                    service.listarPorEstado(estado));
        }

        return ResponseEntity.ok(service.listar());
    }

    // GET: Consultar una venta por ID
    @Operation(
            summary = "Consultar venta por ID",
            description = "Busca una venta mediante su identificador."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Venta encontrada"
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Venta no encontrada",
                    content = @Content
            )
    })
    @GetMapping("/{id}")
    public ResponseEntity<Venta> buscar(

            @Parameter(
                    description = "Identificador de la venta",
                    example = "1"
            )
            @PathVariable Long id) {

        return ResponseEntity.ok(service.buscarPorId(id));
    }

    // POST: Registrar una venta
    @Operation(
            summary = "Registrar una venta",
            description = "Registra una venta de productos, servicios o ambos."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "201",
                    description = "Venta registrada correctamente"
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Datos de venta incorrectos",
                    content = @Content(
                            mediaType = "application/json",
                            examples = @ExampleObject(
                                    name = "Error de validación",
                                    value = """
                                            {
                                              "estado": 400,
                                              "mensaje": "Error de validación",
                                              "errores": {
                                                "detalles[0].cantidad": "La cantidad debe ser mayor que cero"
                                              }
                                            }
                                            """
                            )
                    )
            )
    })
    @PostMapping
    public ResponseEntity<Venta> registrar(
            @Valid @RequestBody VentaRequest request) {

        Venta venta = service.registrar(request);

        return ResponseEntity
                .created(URI.create("/api/ventas/" + venta.getId()))
                .body(venta);
    }

    // PUT: Actualizar datos de una venta
    @Operation(
            summary = "Actualizar venta",
            description = "Permite actualizar el cliente y el método de pago de una venta."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Venta actualizada correctamente"
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Datos incorrectos",
                    content = @Content(
                            mediaType = "application/json",
                            examples = @ExampleObject(
                                    name = "Error de validación",
                                    value = """
                                            {
                                              "estado": 400,
                                              "mensaje": "Error de validación",
                                              "errores": {
                                                "metodoPago": "El método de pago es obligatorio"
                                              }
                                            }
                                            """
                            )
                    )
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Venta no encontrada",
                    content = @Content
            )
    })
    @PutMapping("/{id}")
    public ResponseEntity<Venta> actualizar(

            @Parameter(
                    description = "Identificador de la venta",
                    example = "1"
            )
            @PathVariable Long id,

            @Valid @RequestBody VentaRequest request) {

        return ResponseEntity.ok(
                service.actualizar(id, request));
    }

    // PATCH: Actualizar método de pago
    @Operation(
            summary = "Cambiar método de pago",
            description = "Permite cambiar el método de pago a efectivo o transferencia bancaria."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Método de pago actualizado"
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Método de pago incorrecto",
                    content = @Content
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Venta no encontrada",
                    content = @Content
            )
    })
    @PatchMapping("/{id}")
    public ResponseEntity<Venta> actualizarParcial(

            @Parameter(
                    description = "Identificador de la venta",
                    example = "1"
            )
            @PathVariable Long id,

            @RequestBody Map<String, MetodoPago> request) {

        return ResponseEntity.ok(
                service.actualizarMetodoPago(
                        id, request.get("metodoPago")));
    }

    // DELETE: Anular una venta
    @Operation(
            summary = "Anular venta",
            description = "Anula una venta registrada mediante un motivo obligatorio, sin eliminarla de la base de datos."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "204",
                    description = "Venta anulada correctamente",
                    content = @Content
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Motivo de anulación incorrecto",
                    content = @Content
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Venta no encontrada",
                    content = @Content
            ),
            @ApiResponse(
                    responseCode = "409",
                    description = "La venta ya está anulada",
                    content = @Content
            )
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> anular(

            @Parameter(
                    description = "Identificador de la venta",
                    example = "1"
            )
            @PathVariable Long id,

            @Parameter(
                    description = "Motivo obligatorio de la anulación",
                    example = "Error de registro"
            )
            @RequestParam String motivo) {

        service.anular(id, motivo);

        return ResponseEntity.noContent().build();
    }

    // GET: Consultar comprobante interno
    @Operation(
            summary = "Consultar comprobante",
            description = "Consulta el comprobante interno con los detalles y el total de la venta."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Comprobante encontrado",
                    content = @Content(
                            mediaType = "application/json",
                            examples = @ExampleObject(
                                    name = "Comprobante de venta",
                                    value = """
                                            {
                                              "numeroComprobante": "BIA-5",
                                              "fecha": "2026-11-29T16:00:00",
                                              "metodoPago": "EFECTIVO",
                                              "estado": "REGISTRADA",
                                              "detalles": [
                                                {
                                                  "id": 7,
                                                  "tipoItem": "PRODUCTO",
                                                  "itemId": 1,
                                                  "nombre": "Cera para cabello",
                                                  "cantidad": 2,
                                                  "precioUnitario": 15000,
                                                  "subtotal": 30000
                                                },
                                                {
                                                  "id": 8,
                                                  "tipoItem": "SERVICIO",
                                                  "itemId": 1,
                                                  "nombre": "Corte de cabello",
                                                  "cantidad": 1,
                                                  "precioUnitario": 18000,
                                                  "subtotal": 18000
                                                }
                                              ],
                                              "total": 48000
                                            }
                                            """
                            )
                    )
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Venta no encontrada",
                    content = @Content
            )
    })
    @GetMapping("/{id}/comprobante")
    public ResponseEntity<?> comprobante(

            @Parameter(
                    description = "Identificador de la venta",
                    example = "1"
            )
            @PathVariable Long id) {

        Venta venta = service.buscarPorId(id);

        return ResponseEntity.ok(Map.of(
                "numeroComprobante", "BIA-" + venta.getId(),
                "fecha", venta.getFecha(),
                "metodoPago", venta.getMetodoPago(),
                "estado", venta.getEstado(),
                "detalles", venta.getDetalles(),
                "total", venta.getTotal()
        ));
    }
}
