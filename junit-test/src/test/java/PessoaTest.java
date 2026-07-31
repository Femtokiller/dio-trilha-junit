import br.com.dio.model.Pessoa;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

public class PessoaTest
{
    @Test
    void validarCalculoDeIdade()
    {
        Pessoa pessoa = new Pessoa(LocalDate.of(2020, 1, 1), "Julia");
        Assertions.assertEquals(6, pessoa.getIdade());
    }

    @Test
    void deveRetornarSeMaiorIdade()
    {
        Pessoa pessoa = new Pessoa(LocalDate.of(2000, 1, 1), "Julia");
        Assertions.assertTrue(pessoa.maiorDeIdade());
    }
}
