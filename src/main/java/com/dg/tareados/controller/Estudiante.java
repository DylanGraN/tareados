package com.dg.tareados.controller;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/demo")
public class Estudiante {
	@GetMapping("/get")
	public String getEstudiante() {
		return "Hola Mundo desde microservicio Get";
	}
	 @PostMapping("/post")
	    public String postEstudiante() {
	        return "Hola Mundo desde microservicio POST";
	    }

	 
	    @PutMapping("/put")
	    public String putEstudiante() {
	        return "Hola Mundo desde microservicio PUT";
	    }

	  
	    @DeleteMapping("/delete")
	    public String deleteEstudiante() {
	        return "Hola Mundo desde microservicio DELETE";
	    }

}
