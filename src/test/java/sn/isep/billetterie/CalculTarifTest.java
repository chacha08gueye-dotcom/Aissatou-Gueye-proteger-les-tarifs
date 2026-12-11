package sn.isep.billetterie;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.Assertions.*;

class CalculTarifTest {

    @ParameterizedTest(name = "zone {0}, {1} ans, etudiant={2} : {3} FCFA")
    @CsvSource({
        "1, 30, false, 200",
        "2, 30, false, 400",
        "3, 30, false, 600",
        "1, 4, false, 0",
        "1, 5, false, 200",
        "1, 65, false, 100",
        "1, 20, true, 150",
        "2, 60, true, 200",
        "1,59,false,200",
        "1,0,false,0",
    })
    void prix(int zone, int age, boolean etudiant, int attendu) {
        CalculTarif calcul = new CalculTarif();
        assertThat(calcul.prix(zone, age, etudiant)).isEqualTo(attendu);
    }

        @ParameterizedTest(name = "zone {0} est refusee")
    @ValueSource(ints = {0, 4, -1})
    void une_zone_invalide_est_refusee(int zone) {
        CalculTarif calcul = new CalculTarif();
        assertThatThrownBy(() -> calcul.prix(zone, 30, false))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessage("Zone inconnue : " + zone);
    }

    @Test
    void un_age_negatif_est_refuse() {
        CalculTarif calcul = new CalculTarif();
        assertThatThrownBy(() -> calcul.prix(1, -1, false))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessage("Age negatif : -1");
    }
}