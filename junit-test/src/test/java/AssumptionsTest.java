import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Assumptions;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.condition.*;

public class AssumptionsTest
{
    @Test
    void validarUsuarioFabio()
    {
        Assumptions.assumeTrue("binho".equals(System.getenv("USERNAME")));
        //Assumptions.assumeFalse("binho".equals(System.getenv("USERNAME")));
        Assertions.assertTrue(true);
    }

    @Test
    @EnabledIfEnvironmentVariable(named="USERNAME", matches = "binho")
    void validarUsuarioFabio2()
    {
        Assertions.assertTrue(true);
    }

    @Test
    @DisabledIfEnvironmentVariable(named="USERNAME", matches = "root")
    void validarUsuarioFabio3()
    {
        Assertions.assertTrue(true);
    }

    @Test
    @EnabledOnOs({OS.WINDOWS, OS.MAC, OS.LINUX})
    void validarUsuarioFabio4()
    {
        Assertions.assertTrue(true);
    }

    @Test
    @EnabledOnJre(JRE.JAVA_25)
    void validarUsuarioFabio5()
    {
        Assertions.assertTrue(true);
    }

    @Test
    @EnabledForJreRange(min = JRE.JAVA_17, max = JRE.JAVA_24)
    void validarUsuarioFabio6()
    {
        Assertions.assertTrue(true);
    }
}
