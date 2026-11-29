package com.atomcustom.backend.config;

import com.atomcustom.backend.model.CategoriaPeca;
import com.atomcustom.backend.model.PecaCustom;
import com.atomcustom.backend.model.Usuario;
import com.atomcustom.backend.repository.PecaCustomRepository;
import com.atomcustom.backend.repository.UsuarioRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initDatabase(PecaCustomRepository pecaRepo, UsuarioRepository usuarioRepo) {
        return args -> {
            if (usuarioRepo.count() == 0) {
                usuarioRepo.save(new Usuario("Fefucho", "fefucho@atomcustom.com.br", "123456"));
                usuarioRepo.save(new Usuario("Fabio", "fabio@atomcustom.com.br", "123456"));
            }

            if (pecaRepo.count() == 0) {
                // Pneus (TIRES)
                pecaRepo.save(new PecaCustom(
                        "Off-Road",
                        CategoriaPeca.TIRES,
                        "e8d7e.png",
                        "Moto off-road levantando terra",
                        "Pneu de cravos para trilhas e terrenos irregulares.",
                        true
                ));
                pecaRepo.save(new PecaCustom(
                        "Street",
                        CategoriaPeca.TIRES,
                        "64538.png",
                        "Pneu traseiro de moto street",
                        "Alta aderência e durabilidade para uso urbano e rodoviário.",
                        true
                ));
                pecaRepo.save(new PecaCustom(
                        "Corrida",
                        CategoriaPeca.TIRES,
                        "8cd80.png",
                        "Pneu de corrida",
                        "Composto macio de alta performance para pista.",
                        false
                ));
                pecaRepo.save(new PecaCustom(
                        "Personalizados - Faixa branca",
                        CategoriaPeca.TIRES,
                        "7259d.png",
                        "Pneu clássico com faixa branca",
                        "Estilo clássico retrô com faixa branca lateral.",
                        true
                ));

                // Guidões (HANDLEBARS)
                pecaRepo.save(new PecaCustom(
                        "Seca Sovaco",
                        CategoriaPeca.HANDLEBARS,
                        "06eb4.png",
                        "Guidão alto visto pelo piloto",
                        "Guidão alto estilo Ape Hanger. Requer verificação de altura conforme resolução CONTRAN.",
                        false
                ));
                pecaRepo.save(new PecaCustom(
                        "Drag Bar",
                        CategoriaPeca.HANDLEBARS,
                        "5a8b0.png",
                        "Guidão drag bar",
                        "Guidão reto e agressivo para postura esportiva.",
                        true
                ));
                pecaRepo.save(new PecaCustom(
                        "Clip On",
                        CategoriaPeca.HANDLEBARS,
                        "4e1c7.png",
                        "Motocicleta com guidão clip on",
                        "Semi-guidões fixados diretamente nas bengalas.",
                        false
                ));

                // Carenagens (FAIRINGS)
                pecaRepo.save(new PecaCustom(
                        "Carenagem Esportiva Vermelha",
                        CategoriaPeca.FAIRINGS,
                        "fbaf9.png",
                        "Moto esportiva vermelha com carenagem",
                        "Kit aerodinâmico completo para visual esportivo.",
                        false
                ));
                pecaRepo.save(new PecaCustom(
                        "Carenagem Trail Vermelha",
                        CategoriaPeca.FAIRINGS,
                        "d5172.png",
                        "Moto trail vermelha",
                        "Proteção reforçada e paralama elevado para uso misto.",
                        true
                ));
                pecaRepo.save(new PecaCustom(
                        "Carenagem Clássica Frontal",
                        CategoriaPeca.FAIRINGS,
                        "b4fee.png",
                        "Moto clássica com carenagem frontal",
                        "Bolha clássica estilo Café Racer.",
                        true
                ));
            }
        };
    }
}
