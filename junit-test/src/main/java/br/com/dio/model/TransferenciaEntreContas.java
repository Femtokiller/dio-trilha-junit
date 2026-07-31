package br.com.dio.model;

public class TransferenciaEntreContas
{
    public void transfere(Conta origem, Conta destino, int valor) throws IllegalArgumentException
    {
        if(valor <= 0 )
            throw new IllegalArgumentException("Valor tem que ser maior que  0");
    }
}
