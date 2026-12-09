package com.barberia.backend.inventario.controller;


import com.barberia.backend.inventario.dto.ProductoDto;
import com.barberia.backend.inventario.service.ProductoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;

import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/productos")
@Tag(
        name = "Gestion de Inventario",
        description = "CRUD para gestionar inventario"
)
public class ProductoController {


    private final ProductoService productoService;

    public ProductoController( ProductoService productoService) {

        this.productoService = productoService;
    }


    @Operation(
            summary = "Consultar lista de productos",
            description = "Permite obtener la lista completa de todos los productos registrados"
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Lista de productos obtenida correctamente"
            )
    })

    @GetMapping
    public ResponseEntity <List<ProductoDto>> getAllProductos(){
        List <ProductoDto> productoDtoList =  productoService.getAllProductos();
        return ResponseEntity.ok(productoDtoList);
    }


    @Operation(
            summary = "Consultar producto por su id",
            description = "Permite consultar un producto por su identificador único"
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Producto encontrado",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = ProductoDto.class)

                    )

            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "No existe un producto con ese ID"
            )
    })
   @GetMapping("/{id}")
    public ResponseEntity <ProductoDto> getProductoById(
            @Parameter(
                    description = "Identificador unico del producto",
                    example = "1",
                    required = true
            )
            @PathVariable Long id){

        ProductoDto productoDto = productoService.getProductById(id);

        if(productoDto == null){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(productoDto);
    }


    @Operation(
            summary = "Registrar una producto",
            description = "Permite registrar un nuevo producto en el sistema."
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "201",
                    description = "Producto registrado correctamente",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = ProductoDto.class)
                    )
            ),@ApiResponse(
                    responseCode = "400",
                    description = "Los datos enviados son invalidos"
            )
    })
    @PostMapping
    public ResponseEntity <ProductoDto> createProducto (
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "Informacion del producto que se va a registrar",
                    required = true,
                    content = @Content(
                            schema = @Schema(implementation = ProductoDto.class)
                    )

            )
            @Valid @RequestBody ProductoDto productoDto){

        ProductoDto guardado = productoService.saveProducto(productoDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(guardado);

    }



    @Operation(
            summary = "Actualizar un producto",
            description = "Actualiza la información de un producto existente."
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Producto actualizado correctamente"
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Producto no encontrado"
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Los datos enviados son inválidos"
            )

    })
    @PutMapping("/{id}")
    public ResponseEntity <ProductoDto> updateProducto (
            @Parameter(
                    description = "Identificador unico del producto",
                    example = "1",
                    required = true
            )
            @PathVariable Long id,
            @Valid @RequestBody ProductoDto productoDto){

        ProductoDto existingProducto = productoService.getProductById(id);
        if(existingProducto == null){
            return ResponseEntity.notFound().build();
        }

        ProductoDto correctUpdate = productoService.updateProducto(existingProducto, productoDto);

        return ResponseEntity.ok(correctUpdate);

    }




    @Operation(
            summary = "Eliminar un producto",
            description = "Elimina un producto mediante su identificador."
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "204",
                    description = "Producto eliminado correctamente"
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Producto no encontrado"
            )
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePersona(
            @Parameter(
                    description = "Identificador único del producto",
                    example = "1",
                    required = true

            )
            @PathVariable Long id){

        ProductoDto productoDto = productoService.getProductById(id);

        if(productoDto == null){
            return ResponseEntity.notFound().build();
        }

        productoService.deleteProducto(id);
        return ResponseEntity.noContent().build();
    }
}
