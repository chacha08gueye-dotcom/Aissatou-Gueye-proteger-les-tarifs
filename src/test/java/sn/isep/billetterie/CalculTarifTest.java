package sn.isep.billetterie;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class CalculTarifTest {

    private final CalculTarif calcul = new CalculTarif();

    @Test
    void un_adulte_en_zone_1_paie_200_francs() {
        // Arrange : le calculateur est prêt (champ ci-dessus)
        // Act
        int prix = calcul.prix(1, 30, false);
        // Assert
        assertThat(prix).isEqualTo(200);
    }
// TODO chapitre 2 : un test par ligne du tableau des tarifs.
// TODO chapitre 3 : paramétrer les limites (4 et 5 ans, 59 et 60 ans) et les refus.
    @Test
    void un_adulte_en_Zone_3_paie_600_frans() {
        CalculTarif calcul = new CalculTarif();
        assertThat(calcul.prix(3, 30, false)).isEqualTo(600);
    }
    @Test
    void senior_70_ans_en_Zone_2_paie_200_francs() {
        CalculTarif calcul = new CalculTarif();
        assertThat(calcul.prix(2, 70, false)).isEqualTo(200);
    }
    @Test
    void un_etudiant_60_ans_en_Zone_2_paie_200_francs() {
        CalculTarif calcul = new CalculTarif();
        assertThat(calcul.prix(2, 60, true)).isEqualTo(200);
    }
    @Test
    void un_etudiant_20_ans_en_Zone_2_paie_300_francs() {
        CalculTarif calcul = new CalculTarif();
        assertThat(calcul.prix(2, 20, true)).isEqualTo(300);
    }
    @Test
    void un_enfant_de_4_ans_paie_0_franc() {
        CalculTarif calcul = new CalculTarif();
        assertThat(calcul.prix(1, 4, false)).isEqualTo(0);
    }

    @Test
    void un_enfant_de_5_ans_en_Zone_1_paie_200_francs() {
        CalculTarif calcul = new CalculTarif();
        assertThat(calcul.prix(1, 5, false)).isEqualTo(200);
        }
    @Test
    void un_adulte_en_Zone_1_paie_200_francs() {
        CalculTarif calcul = new CalculTarif();
        assertThat(calcul.prix(1, 30, false)).isEqualTo(200);
    }

    @Test
    void un_adulte_en_Zone_3_paie_600_francs() {
        CalculTarif calcul = new CalculTarif();
        assertThat(calcul.prix(3, 30, false)).isEqualTo(600);
    }

    @Test
    void un_etudiant_en_Zone_1_paie_150_francs() {
        CalculTarif calcul = new CalculTarif();
        assertThat(calcul.prix(1, 20, true)).isEqualTo(150);
    }

    @Test
    void un_senior_en_Zone_1_paie_100_francs() {
        CalculTarif calcul = new CalculTarif();
        assertThat(calcul.prix(1, 65, false)).isEqualTo(100);
    }
}
