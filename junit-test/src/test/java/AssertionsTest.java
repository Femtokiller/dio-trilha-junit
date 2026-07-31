import br.com.dio.model.Pessoa;

import org.junit.jupiter.api.Test;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

public class AssertionsTest
{
    @Test
    void validarLancamento()
    {
        int[] primeiroLancamento = {1,2,3,4,5};
        int[] segundoLancamento = {10,20,30,40,50};
        //int[] segundoLancamento = {1,2,3,4,5};

        //assertArrayEquals(primeiroLancamento, segundoLancamento);
        assertNotEquals(primeiroLancamento, segundoLancamento);
    }

    @Test
    void validaObjetosNulo()
    {
        Pessoa pessoa = null;
        assertNull(pessoa);

        pessoa = new Pessoa(LocalDate.of(2020, 1, 1), "Julia");
        assertNotNull(pessoa);
    }

    @Test
    void validarTiposDiferentes()
    {
        double valor1 = 5.0;
        double valor2 = 5.0;
        assertEquals(valor1, valor2);
    }
}
