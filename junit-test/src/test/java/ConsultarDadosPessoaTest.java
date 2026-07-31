import br.com.dio.model.BancoDados;
import br.com.dio.model.Pessoa;
import org.junit.jupiter.api.*;

import java.time.LocalDate;

public class ConsultarDadosPessoaTest
{
    @BeforeAll
    static void ConfiguraConexao(){
        BancoDados.iniciarConexao();
    }

    @Test
    void validaDadosRetorno(){
        Assertions.assertTrue(false);
    }

    @Test
    void validaDadosRetorno2(){
        Assertions.assertTrue(true);
    }

    @AfterAll
    static void FinalizarConexao(){
        BancoDados.finalizarConexao();
    }

    @BeforeEach
    void insereDadosTeste(){
        Pessoa pessoa = new Pessoa(LocalDate.of(2020, 1, 1), "Julia");
        BancoDados.insereDados(pessoa);
    }

    @AfterEach
    void removeDadosTeste(){
        Pessoa pessoa = new Pessoa(LocalDate.of(2020, 1, 1), "Julia");
        BancoDados.removeDados(pessoa);
    }
}
