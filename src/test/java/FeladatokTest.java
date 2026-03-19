import controller.Program;
import model.Szo;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class FeladatokTest {

    static List<Szo> tesztLista;

    @BeforeAll
    static void feltolt() {
        tesztLista = new ArrayList<>();

        tesztLista.add(new Szo("jozsi"));
        tesztLista.add(new Szo("medic"));
        tesztLista.add(new Szo("loco"));
        tesztLista.add(new Szo("medic"));
    }

    @Test
    void szavakSzama() {
        assertEquals(4, Program.hanySzo(tesztLista), "A szavak száma nem egyezik!");
    }

    @Test
    void leghosszabbSzo() {

        assertEquals("jozsi", Program.leghosszabb_szo(tesztLista));
    }

    @Test
    void betukSzama() {

        assertEquals(2, Program.hanybanVanE(tesztLista));
    }

    @Test
    void csere() {

        String eredeti = "medic";
        String elvart = "cedim";
        assertEquals(elvart, Program.elsoUtolsoCsere(eredeti));


        assertEquals("a", Program.elsoUtolsoCsere("a"));
    }

    @Test
    void egyformaSzavak() {

        assertTrue(Program.vanE(tesztLista), "Kellene lennie egyforma szónak!");
    }

    @Test
    void betuStatisztika() {

        List<Szo> teszt = List.of(new Szo("Alma"));

        String eredmeny = Program.betuStatisztika(teszt);

        assertAll("Statisztika tartalmi ellenőrzése",
                () -> assertTrue(eredmeny.toLowerCase().contains("alma"), "A szónak szerepelnie kell a kimenetben"),
                () -> assertTrue(eredmeny.contains("a: 2"), "Az 'a' betűnek 2-szer kellene szerepelnie (A és l m a)"),
                () -> assertTrue(eredmeny.contains("l: 1"), "Az 'l' betűnek 1-szer kellene szerepelnie")
        );
    }
}