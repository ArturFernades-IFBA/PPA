package com.ifba.amparatech.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.ifba.amparatech.service.MedidaProtetivaService;
import com.ifba.amparatech.service.PessoasService;
import jakarta.validation.Valid;
import jakarta.transaction.Transactional;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import com.ifba.amparatech.model.Medida_protetiva;

@RestController
@RequestMapping("/api/medidas")
public class MedidaProtetivaController {
    @Autowired
    private MedidaProtetivaService medidas;
    @Autowired
    private PessoasService pessoas;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public void incluirMedida(@Valid @RequestBody FormularioMedida m) {
        Medida_protetiva medida = new Medida_protetiva();
        medida.setStatus("REGISTRADA");
        preencherESalvar(medida, m);
    }

    @PostMapping("/{id}/encerrar")
    @Transactional
    public void encerrar(@PathVariable int id) {
        Medida_protetiva medida = medidas.buscarPorId(id).orElse(null);
        if (medida == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Medida inexistente.");
        }
        medida.setStatus("ENCERRADA");
        medidas.salvar(medida);
    }
    @GetMapping
    public java.util.List<Medida_protetiva> listar() {
        return medidas.buscarTodos();
    }

    @GetMapping("/{id}")
    public Medida_protetiva buscarPorId(@PathVariable int id) {
        return medidas.buscarPorId(id).orElseThrow(() ->
            new ResponseStatusException(HttpStatus.NOT_FOUND, "Registro inexistente."));
    }

    @PutMapping("/{id}")
    @Transactional
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void atualizar(@PathVariable int id, @Valid @RequestBody FormularioMedida m) {
        Medida_protetiva medida = buscarPorId(id);
        preencherESalvar(medida, m);
    }

    @DeleteMapping("/{id}")
    @Transactional
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void excluir(@PathVariable int id) {
        buscarPorId(id);
        medidas.excluir(id);
    }

    private void preencherESalvar(Medida_protetiva medida, FormularioMedida m) {
        if (m.getFim().isBefore(m.getInicio())) throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "O fim antecede o início.");
        medida.setVitima(pessoas.buscarVitima(m.getVitima()));
        medida.setAgressor(pessoas.buscarAgressor(m.getAgressor()));
        medida.setTipo(m.getTipo().strip());
        medida.setData_inicio(m.getInicio());
        medida.setData_fim(m.getFim());
        medidas.salvar(medida);
    }
}
