package org.springboot.productinventorysystem.exception;

import org.springboot.productinventorysystem.entity.ResponseStructure;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;

@ControllerAdvice
public class ProductExceptionHandler  {
	public ResponseEntity<ResponseStructure<String>> handlePNFE(ProductNotFoundException e){
		ResponseStructure<String> structure = new ResponseStructure<>();
		structure.setMessage(e.getMessage());
		structure.setStatuscode(HttpStatus.NOT_FOUND.value());
		structure.setData("Product Not Found");
		
		return new ResponseEntity<ResponseStructure<String>>(structure, HttpStatus.NOT_FOUND);
	}
	
	
	

}
