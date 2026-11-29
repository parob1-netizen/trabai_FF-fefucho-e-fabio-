package com.atomcustom.backend.controller;

import com.atomcustom.backend.dto.ChecklistLegalResponse;
import com.atomcustom.backend.dto.CurtidaResponse;
import com.atomcustom.backend.model.PecaCustom;
import com.atomcustom.backend.service.PecaCustomService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/pecas")
public class PecaCustomController {

    private final PecaCustomService service;

    public PecaCustomController(PecaCustomService service) {
        this.service = service;
    }

    @GetMapping
    public List<PecaCustom> listar(@RequestParam(required = false) String categoria) {
        if (categoria != null && !categoria.isBlank()) {
            return service.listarPorCategoria(categoria);
        }
        return service.listarTodas();
    }

    @GetMapping("/{id}")
    public PecaCustom buscarPorId(@PathVariable Long id) {
        return service.buscarPorId(id);
    }

    @GetMapping("/{id}/checklist-legal")
    public ChecklistLegalResponse checklistLegal(@PathVariable Long id) {
        return service.gerarChecklistLegal(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public PecaCustom criar(@Valid @RequestBody PecaCustom peca) {
        return service.criar(peca);
    }

    @PutMapping("/{id}")
    public PecaCustom atualizar(@PathVariable Long id, @Valid @RequestBody PecaCustom peca) {
        return service.atualizar(id, peca);
    }

    @PostMapping("/{id}/curtir")
    public CurtidaResponse alternarCurtida(@PathVariable Long id, @RequestParam(defaultValue = "1") Long usuarioId) {
        return service.alternarCurtida(id, usuarioId);
    }

    @GetMapping("/favoritos/{usuarioId}")
    public List<PecaCustom> listarFavoritos(@PathVariable Long usuarioId) {
        return service.listarFavoritosDoUsuario(usuarioId);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deletar(@PathVariable Long id) {
        service.deletar(id);
    }
}
