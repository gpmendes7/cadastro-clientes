package io.github.cursodsouza.clientes.logicanegocio;

import io.github.cursodsouza.clientes.dominio.Cliente;
import io.github.cursodsouza.clientes.dominio.exception.CpfInvalidoException;
import io.github.cursodsouza.clientes.dominio.exception.DadoObrigatorioException;

public class ValidadorCliente {

    public static void validar(Cliente cliente) throws CpfInvalidoException {
        if(cliente.getCpf().length() != 11) {
            throw new CpfInvalidoException("Cpf inválido!");
        }

        validarDadosObrigatorios(cliente);
    }

    private static void validarDadosObrigatorios(Cliente cliente) {
        if(cliente.getNome() == null){
            throw new DadoObrigatorioException("Campo nome é obrigatório!");
        }

        if(cliente.getSexo() == null){
            throw new DadoObrigatorioException("Campo sexo é obrigatório!");
        }

        if(cliente.getFoto() == null) {
            throw new DadoObrigatorioException("Foto do Cliente é obrigatória");
        }
    }

}
