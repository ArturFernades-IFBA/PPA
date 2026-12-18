package com.ifba.amparatech.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import java.util.Map;

@RestControllerAdvice(assignableTypes = {VitimaController.class, AgressorController.class})
public class ConflitoCadastroHandler {
    @ExceptionHandler(DataIntegrityViolationException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public Map<String,String> conflito() { return Map.of("mensagem", "Operação em conflito com um CPF cadastrado ou com registros vinculados."); }
}
