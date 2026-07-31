package br.com.dio.model;

import java.util.logging.Logger;

public class BancoDados
{
    private static final Logger LOGGER = Logger.getLogger(BancoDados.class.getName());

    public static void iniciarConexao()
    {
        LOGGER.info("Iniciou conexao");
    }

    public static void finalizarConexao()
    {
        LOGGER.info("Finalizou conexao");
    }

    public static void insereDados(Pessoa pessoa)
    {
        LOGGER.info("Inseriu dados");
    }

    public static void removeDados(Pessoa pessoa)
    {
        LOGGER.info("Removeu dados");
    }
}
