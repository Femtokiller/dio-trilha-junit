import org.junit.jupiter.api.*;

@TestMethodOrder(MethodOrderer.MethodName.class)
public class OrdemTestMethodName
{
    @Test
    void validaFluxoA(){
        Assertions.assertTrue(true);
    }

    @Test
    void validaFluxoB(){
        Assertions.assertTrue(true);
    }

    @Test
    void validaFluxoC(){
        Assertions.assertTrue(true);
    }

    @Test
    void validaFluxoD(){
        Assertions.assertTrue(true);
    }
}
