package com.atomcustom.backend.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "pecas_custom")
public class PecaCustom {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "O título da peça é obrigatório")
    @Column(nullable = false, length = 120)
    private String title;

    @NotNull(message = "A categoria é obrigatória (TIRES, HANDLEBARS ou FAIRINGS)")
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    private CategoriaPeca category;

    @Column(length = 255)
    private String image;

    @Column(length = 255)
    private String alt;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Column(name = "selo_conformidade_verde", nullable = false)
    private boolean seloConformidadeVerde;

    @JsonIgnore
    @OneToMany(mappedBy = "peca", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Curtida> curtidas = new ArrayList<>();

    public PecaCustom() {
    }

    public PecaCustom(String title, CategoriaPeca category, String image, String alt, String description, boolean seloConformidadeVerde) {
        this.title = title;
        this.category = category;
        this.image = image;
        this.alt = alt;
        this.description = description;
        this.seloConformidadeVerde = seloConformidadeVerde;
    }

    @Transient
    public int getTotalLikes() {
        return curtidas != null ? curtidas.size() : 0;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public CategoriaPeca getCategory() { return category; }
    public void setCategory(CategoriaPeca category) { this.category = category; }

    public String getImage() { return image; }
    public void setImage(String image) { this.image = image; }

    public String getAlt() { return alt; }
    public void setAlt(String alt) { this.alt = alt; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public boolean isSeloConformidadeVerde() { return seloConformidadeVerde; }
    public void setSeloConformidadeVerde(boolean seloConformidadeVerde) { this.seloConformidadeVerde = seloConformidadeVerde; }

    public List<Curtida> getCurtidas() { return curtidas; }
    public void setCurtidas(List<Curtida> curtidas) { this.curtidas = curtidas; }
}
