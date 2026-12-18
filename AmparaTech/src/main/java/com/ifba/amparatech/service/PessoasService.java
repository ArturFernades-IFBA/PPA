package com.ifba.amparatech.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ifba.amparatech.model.Vitima;
import com.ifba.amparatech.model.Agressor;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;

@Service
public class PessoasService {
    @Autowired
    private VitimaService vitimas;
    @Autowired
    private AgressorService agressores;

    public Vitima buscarVitima(int id) {
        Vitima pessoa = vitimas.buscarPorId(id).orElse(null);
        if (pessoa == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Cadastro inexistente.");
        }
        return pessoa;
    }

    public Agressor buscarAgressor(int id) {
        Agressor pessoa = agressores.buscarPorId(id).orElse(null);
        if (pessoa == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Cadastro inexistente.");
        }
        return pessoa;
    }
}
