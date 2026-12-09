package tn.esprit.backend.controller;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.dto.EntrepriseDTO;
import tn.esprit.backend.dto.EquipeDTO;
import tn.esprit.backend.dto.ProjetDTO;
import tn.esprit.backend.dto.ProjetDetailleDTO;
import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.entity.Equipe;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.entity.ProjetDetaille;
import tn.esprit.backend.service.IEntrepriseService;
import tn.esprit.backend.service.IEquipeService;
import tn.esprit.backend.service.IProjetDetailleService;
import tn.esprit.backend.service.IProjetService;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ControllerUnitTests {

    @Mock
    private IEntrepriseService entrepriseService;

    @Mock
    private IEquipeService equipeService;

    @Mock
    private IProjetService projetService;

    @Mock
    private IProjetDetailleService projetDetailleService;

    @Test
    void testEntrepriseControllerAddAndUpdate() {
        EntrepriseController controller = new EntrepriseController(entrepriseService);
        EntrepriseDTO dto = new EntrepriseDTO();
        dto.setId(1L);
        dto.setNom("Esprit");
        dto.setAdresse("Tunis");

        Entreprise expected = Entreprise.builder().id(1L).nom("Esprit").adresse("Tunis").build();
        when(entrepriseService.addEntreprise(any(Entreprise.class))).thenReturn(expected);
        when(entrepriseService.updateEntreprise(any(Entreprise.class))).thenReturn(expected);

        assertEquals("Esprit", controller.addEntreprise(dto).getNom());
        assertEquals("Tunis", controller.updateEntreprise(dto).getAdresse());
    }

    @Test
    void testEquipeControllerAddAndUpdate() {
        EquipeController controller = new EquipeController(equipeService);
        EquipeDTO dto = new EquipeDTO();
        dto.setId(1L);
        dto.setNom("Alpha");
        dto.setSpecialite("DevOps");

        Equipe expected = Equipe.builder().id(1L).nom("Alpha").specialite("DevOps").build();
        when(equipeService.addEquipe(any(Equipe.class))).thenReturn(expected);
        when(equipeService.updateEquipe(any(Equipe.class))).thenReturn(expected);

        assertEquals("Alpha", controller.addEquipe(dto).getNom());
        assertEquals("DevOps", controller.updateEquipe(dto).getSpecialite());
    }

    @Test
    void testProjetControllerAddAndUpdate() {
        ProjetController controller = new ProjetController(projetService);
        ProjetDTO dto = new ProjetDTO();
        dto.setId(1L);
        dto.setSujet("CI/CD");

        Projet expected = Projet.builder().id(1L).sujet("CI/CD").build();
        when(projetService.addProjet(any(Projet.class))).thenReturn(expected);
        when(projetService.updateProjet(any(Projet.class))).thenReturn(expected);

        assertEquals("CI/CD", controller.addProjet(dto).getSujet());
        assertEquals("CI/CD", controller.updateProjet(dto).getSujet());
    }

    @Test
    void testProjetDetailleControllerAddAndUpdate() {
        ProjetDetailleController controller = new ProjetDetailleController(projetDetailleService);
        ProjetDetailleDTO dto = new ProjetDetailleDTO();
        dto.setId(1L);
        dto.setDescription("Pipeline");
        dto.setTechnologie("Jenkins");
        dto.setCoutProvisoire(1000.0);
        dto.setDateDebut(LocalDate.of(2026, 1, 1));

        ProjetDetaille expected = ProjetDetaille.builder()
                .id(1L)
                .description("Pipeline")
                .technologie("Jenkins")
                .coutProvisoire(1000.0)
                .dateDebut(LocalDate.of(2026, 1, 1))
                .build();
        when(projetDetailleService.addProjetDetaille(any(ProjetDetaille.class))).thenReturn(expected);
        when(projetDetailleService.updateProjetDetaille(any(ProjetDetaille.class))).thenReturn(expected);

        assertEquals("Pipeline", controller.addProjetDetaille(dto).getDescription());
        assertEquals("Jenkins", controller.updateProjetDetaille(dto).getTechnologie());
    }
}
