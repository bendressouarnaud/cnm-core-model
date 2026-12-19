package com.cnmci.core.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

import static jakarta.persistence.FetchType.LAZY;

@Getter
@Setter
@SuperBuilder
@Entity
@NoArgsConstructor
@Table(
    indexes = {
        @Index(name = "utilisateur_mutation_id_idx", columnList = "utilisateur_id"),
        @Index(name = "commune_destination_mutation_id_idx", columnList = "commune_destination_id"),
        @Index(name = "commune_origine_mutation_id_idx", columnList = "commune_origine_id"),
        @Index(name = "quartier_origine_mutation_id_idx", columnList = "quartier_origine_id"),
        @Index(name = "quartier_destination_mutation_id_idx", columnList = "quartier_destination_id"),
    },
    uniqueConstraints = {
        @UniqueConstraint(
            name = "uk_requester_id_type_paiement",
            columnNames = {"requester_id", "requester_type", "statut_paiement"}
        )
    }
)
public class DemandeMutation extends AbstractEntity {

    @ManyToOne(fetch = LAZY)
    @JoinColumn(name = "commune_origine_id", nullable = false, foreignKey = @ForeignKey(name = "FK_commune_origine_mutation"))
    private Commune communeOrigine;

    @ManyToOne(fetch = LAZY)
    @JoinColumn(name = "quartier_origine_id", nullable = false, foreignKey = @ForeignKey(name = "FK_quartier_origine_mutation"))
    private Quartier quartierOrigine;

    @ManyToOne(fetch = LAZY)
    @JoinColumn(name = "commune_destination_id", nullable = false, foreignKey = @ForeignKey(name = "FK_commune_destination_mutation"))
    private Commune communeDestination;

    @ManyToOne(fetch = LAZY)
    @JoinColumn(name = "quartier_destination_id", nullable = false, foreignKey = @ForeignKey(name = "FK_quartier_destination_mutation"))
    private Quartier quartierDestination;

    @ManyToOne(fetch = LAZY)
    @JoinColumn(name = "utilisateur_id", nullable = false, foreignKey = @ForeignKey(name = "FK_utilisateur_mutation"))
    private Utilisateur utilisateur;

    private long requesterId;
    private String requesterType;
    private String numeroRegistre;
    private int statutPaiement;
}
