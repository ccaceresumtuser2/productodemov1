package com.udc.app.rest.infraestructura.adaptador;
import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Repository;

import com.udc.app.rest.dominio.dto.Producto;
import com.udc.app.rest.dominio.port.out.ProductoPortOut;

@Repository
public class ProductoAdapter implements ProductoPortOut{
	public List<Producto> getProductos(){
		List<Producto> productos = new ArrayList<>();
		productos.add(new Producto(1,"Fresa",20000));
		productos.add(new Producto(2,"Manzana",30000));
		productos.add(new Producto(3,"Pera",12000));
		return productos;
	}
}
