import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class szyfrTest {

    @Test
    void szyfrujPrzestawieniowoJezeliPusteSlowo() {
        Assertions.assertEquals("",szyfry.szyfrujPrzestawieniowo(""));
    }
    @Test
    void szyfrujPrzestawieniowoJezeliJednaLitera() {
        Assertions.assertEquals("x",szyfry.szyfrujPrzestawieniowo("x"));
    }
    @Test
    void szyfrujPrzestawieniowoJezeliParzystaDlugoscSlowa() {
        Assertions.assertEquals("atam",szyfry.szyfrujPrzestawieniowo("tama"));
    }
    @Test
    void szyfrujPrzestawieniowoJezeliNieParzystaDlugoscSlowa() {
        Assertions.assertEquals("odemk",szyfry.szyfrujPrzestawieniowo("domek"));
    }
}