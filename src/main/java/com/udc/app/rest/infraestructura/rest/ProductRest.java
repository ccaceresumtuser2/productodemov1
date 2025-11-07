package com.udc.app.rest.infraestructura.rest;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.udc.app.rest.dominio.dto.Producto;
import com.udc.app.rest.dominio.port.in.ProductoPortIn;

import lombok.AllArgsConstructor;

@RestController
@RequestMapping("/producto/")
@AllArgsConstructor
public class ProductRest {
	private final ProductoPortIn productoPortIn;
	@GetMapping("/getAll")
	public ResponseEntity<List<Producto>> getProductAll() {
		return new ResponseEntity<>(productoPortIn.getProductos(),HttpStatus.OK);
	}
	@GetMapping("/{id}")
	public ResponseEntity<Producto> getProductid(@PathVariable int id){
		List<Producto> productos = productoPortIn.getProductos();
		Producto encontrado = productos.stream()
		        .filter(p -> p.getId() == id)
		        .findFirst()
		        .orElse(null);
		return new ResponseEntity<>(encontrado,HttpStatus.OK);
	}
	@PostMapping("/create")
	public ResponseEntity<Producto> createProduct(@RequestBody Producto producto) {
		return new ResponseEntity<>(producto,HttpStatus.CREATED);
	}
	@PutMapping("/edit")
	public ResponseEntity<Producto> editProduct(@RequestBody Producto producto) {
		return new ResponseEntity<>(producto,HttpStatus.OK);
	}
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> delProduct(@PathVariable int id){
		System.out.println("Registro eliminado id->"+id);
		return new ResponseEntity<>(HttpStatus.NO_CONTENT);
	}
}
