package com.atomcustom.backend.service;

import com.atomcustom.backend.dto.ChecklistLegalResponse;
import com.atomcustom.backend.dto.CurtidaResponse;
import com.atomcustom.backend.model.CategoriaPeca;
import com.atomcustom.backend.model.Curtida;
import com.atomcustom.backend.model.PecaCustom;
import com.atomcustom.backend.model.Usuario;
import com.atomcustom.backend.repository.CurtidaRepository;
import com.atomcustom.backend.repository.PecaCustomRepository;
import com.atomcustom.backend.repository.UsuarioRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

@Service
public class PecaCustomService {

    private final PecaCustomRepository pecaRepository;
    private final UsuarioRepository usuarioRepository;
    private final CurtidaRepository curtidaRepository;

    public PecaCustomService(PecaCustomRepository pecaRepository,
                             UsuarioRepository usuarioRepository,
                             CurtidaRepository curtidaRepository) {
        this.pecaRepository = pecaRepository;
        this.usuarioRepository = usuarioRepository;
        this.curtidaRepository = curtidaRepository;
    }

    public List<PecaCustom> listarTodas() {
        return pecaRepository.findAll();
    }

    public List<PecaCustom> listarPorCategoria(String categoriaStr) {
        try {
            CategoriaPeca categoria = CategoriaPeca.valueOf(categoriaStr.toUpperCase());
            return pecaRepository.findByCategory(categoria);
        } catch (IllegalArgumentException e) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "Categoria inválida. Use: TIRES, HANDLEBARS ou FAIRINGS");
        }
    }

    public PecaCustom buscarPorId(Long id) {
        return pecaRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Peça não encontrada"));
    }

    @Transactional
    public PecaCustom criar(PecaCustom peca) {
        return pecaRepository.save(peca);
    }

    @Transactional
    public PecaCustom atualizar(Long id, PecaCustom dadosAtualizados) {
        PecaCustom existente = buscarPorId(id);
        existente.setTitle(dadosAtualizados.getTitle());
        existente.setCategory(dadosAtualizados.getCategory());
        existente.setImage(dadosAtualizados.getImage());
        existente.setAlt(dadosAtualizados.getAlt());
        existente.setDescription(dadosAtualizados.getDescription());
        existente.setSeloConformidadeVerde(dadosAtualizados.isSeloConformidadeVerde());
        return pecaRepository.save(existente);
    }

    @Transactional
    public CurtidaResponse alternarCurtida(Long pecaId, Long usuarioId) {
        PecaCustom peca = buscarPorId(pecaId);
        Usuario usuario = usuarioRepository.findById(usuarioId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Usuário não encontrado"));

        Optional<Curtida> curtidaExistente = curtidaRepository.findByUsuarioIdAndPecaId(usuarioId, pecaId);
        boolean curtidoAgora;

        if (curtidaExistente.isPresent()) {
            curtidaRepository.delete(curtidaExistente.get());
            curtidoAgora = false;
        } else {
            curtidaRepository.save(new Curtida(usuario, peca));
            curtidoAgora = true;
        }

        int totalLikes = curtidaRepository.countByPecaId(pecaId);
        return new CurtidaResponse(pecaId, usuarioId, curtidoAgora, totalLikes);
    }

    public List<PecaCustom> listarFavoritosDoUsuario(Long usuarioId) {
        if (!usuarioRepository.existsById(usuarioId)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Usuário não encontrado");
        }
        return curtidaRepository.findByUsuarioId(usuarioId)
                .stream()
                .map(Curtida::getPeca)
                .toList();
    }

    public ChecklistLegalResponse gerarChecklistLegal(Long id) {
        PecaCustom peca = buscarPorId(id);
        if (peca.isSeloConformidadeVerde()) {
            return new ChecklistLegalResponse(
                    peca.getTitle(),
                    true,
                    "Selo Verde: Não altera características estruturais originais.",
                    List.of("Nota Fiscal da peça para comprovação de procedência.")
            );
        } else {
            return new ChecklistLegalResponse(
                    peca.getTitle(),
                    false,
                    "Requer regularização junto ao DETRAN/INMETRO.",
                    List.of(
                            "1. Solicitar Autorização Prévia no DETRAN antes da instalação.",
                            "2. Guardar Notas Fiscais das peças e do serviço da oficina.",
                            "3. Realizar vistoria em posto credenciado pelo INMETRO para obter o CSV (Certificado de Segurança Veicular).",
                            "4. Emitir novo CRLV no DETRAN com a modificação averbada."
                    )
            );
        }
    }

    @Transactional
    public void deletar(Long id) {
        PecaCustom peca = buscarPorId(id);
        pecaRepository.delete(peca);
    }
}
