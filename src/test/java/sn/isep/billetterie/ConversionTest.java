package sn.isep.billetterie;

import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.*;

class ConversionTest {

  @Test
  void zero_franc_donne_zero_euro() {
    Conversion conversion = new Conversion();
    assertThat(conversion.enEuros(0)).isEqualTo(0.0);
  }

  @Test
  void six_cent_cinquante_cinq_mille_francs_donnent_mille_euros() {
    Conversion conversion = new Conversion();
    assertThat(conversion.enEuros(655957)).isEqualTo(1000.0);
  }

  @Test
  void mille_francs_donnent_environ_1_5245_euro() {
    Conversion conversion = new Conversion();
    // Comme le TP dit : essaie d'abord comme ça, ça va ECHOUER
    assertThat(conversion.enEuros(1000)).isCloseTo(1.5245, within(0.0001));
  }

  @Test
  void un_montant_negatif_est_refuse() {
    Conversion conversion = new Conversion();
    assertThatThrownBy(() -> conversion.enEuros(-100))
      .isInstanceOf(IllegalArgumentException.class);
  }
}
