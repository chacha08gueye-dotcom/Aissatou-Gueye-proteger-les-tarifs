package sn.isep.billetterie;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.List;
import static org.assertj.core.api.Assertions.assertThat;

    class VoisinGenantTest {

    static List<Integer> prix = new ArrayList<>();



    @BeforeEach
    void nettoyer() {
        prix.clear();
    }
    @Test
    void premier_test_ajoute_un_prix() {
    prix.add(200);
    assertThat(prix).hasSize(1);
    }

    @Test
    void deuxieme_test_ajoute_un_prix() {
    prix.add(400);
    assertThat(prix).hasSize(1);
    }
    }
