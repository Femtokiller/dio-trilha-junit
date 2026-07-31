import org.junit.jupiter.api.*;

@TestMethodOrder(MethodOrderer.DisplayName.class)
public class OrdemTestDisplayName
{
    @Test
    @DisplayName("Teste A")
    void validaFluxoA(){
        Assertions.assertTrue(true);
    }

    @DisplayName("Fluxo B")
    @Test
    void validaFluxoB(){
        Assertions.assertTrue(true);
    }

    @DisplayName("Fluxo C")
    @Test
    void validaFluxoC(){
        Assertions.assertTrue(true);
    }

    @DisplayName("Fluxo D")
    @Test
    void validaFluxoD(){
        Assertions.assertTrue(true);
    }
}
