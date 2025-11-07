package com.udc.app.rest.aplicacion.service.usecase;

import java.util.List;

import org.springframework.stereotype.Service;

import com.udc.app.rest.dominio.dto.Producto;
import com.udc.app.rest.dominio.port.in.ProductoPortIn;
import com.udc.app.rest.dominio.port.out.ProductoPortOut;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class ProductService implements ProductoPortIn {

	private final ProductoPortOut productoPortOut;
	@Override
	public List<Producto> getProductos() {
		// TODO Auto-generated method stub
		return productoPortOut.getProductos();
	}

}
