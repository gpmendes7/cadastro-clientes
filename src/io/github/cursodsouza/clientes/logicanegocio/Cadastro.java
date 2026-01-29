package io.github.cursodsouza.clientes.logicanegocio;

import io.github.cursodsouza.clientes.dominio.exception.CpfInvalidoException;

import java.util.Optional;
import java.util.UUID;

public interface Cadastro<T> {
    void salvar(T objetoCadastrar) throws Exception;
    Optional<T> buscar(UUID codigo);
    void deletar(UUID codigo);
    void atualizar(T objetoAtualizar);
    void imprimirRegistros();
}
