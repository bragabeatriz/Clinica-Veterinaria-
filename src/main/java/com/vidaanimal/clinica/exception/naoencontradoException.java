package com.vidaanimal.clinica.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.NOT_FOUND)
public class naoencontradoException extends RuntimeException {

	
	private static final long serialVersionUID = 1L;

	public naoencontradoException(String msg) {
        super(msg);
    }
}
