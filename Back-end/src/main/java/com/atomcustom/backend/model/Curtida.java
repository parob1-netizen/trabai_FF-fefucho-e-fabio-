package com.atomcustom.backend.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(
    name = "curtidas",
    uniqueConstraints = @UniqueConstraint(columnNames = {"usuario_id", "peca_id"})
)
public class Curtida {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "usuario_id", nullable = false)
    private Usuario usuario;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "peca_id", nullable = false)
    private PecaCustom peca;

    @Column(name = "curtido_em", updatable = false)
    private LocalDateTime curtidoEm = LocalDateTime.now();

    public Curtida() {
    }

    public Curtida(Usuario usuario, PecaCustom peca) {
        this.usuario = usuario;
        this.peca = peca;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Usuario getUsuario() { return usuario; }
    public void setUsuario(Usuario usuario) { this.usuario = usuario; }

    public PecaCustom getPeca() { return peca; }
    public void setPeca(PecaCustom peca) { this.peca = peca; }

    public LocalDateTime getCurtidoEm() { return curtidoEm; }
    public void setCurtidoEm(LocalDateTime curtidoEm) { this.curtidoEm = curtidoEm; }
}
