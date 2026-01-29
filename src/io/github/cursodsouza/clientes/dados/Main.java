package io.github.cursodsouza.clientes.dados;

import io.github.cursodsouza.clientes.dominio.Cliente;
import io.github.cursodsouza.clientes.dominio.enums.TipoSexo;

import java.sql.SQLException;
import java.util.List;
import java.util.UUID;

public class Main {

    public static void main(String[] args) throws SQLException {
        var conexao = FabricaConexoes.criarConexao();
        ClienteDAO dao = new ClienteDAO(conexao);

        List<Cliente> lista = dao.listar();

        lista.forEach(System.out::println);

        conexao.close();
    }

    private static void exemploDelete() throws SQLException {
        var conexao = FabricaConexoes.criarConexao();
        ClienteDAO dao = new ClienteDAO(conexao);

        dao.deletar(UUID.fromString("d96efbbc-175a-45b4-aefc-0e0534f20495"));

        conexao.close();
    }

    private static void exemploAtualizacao() throws SQLException {
        var conexao = FabricaConexoes.criarConexao();
        ClienteDAO dao = new ClienteDAO(conexao);

        Cliente cliente = new Cliente();
        cliente.setCodigo(UUID.fromString("d96efbbc-175a-45b4-aefc-0e0534f20495"));
        cliente.setNome("mariazinha");
        cliente.setSexo(TipoSexo.F);
        cliente.setCpf("121212121");
        cliente.setIdade(20);

        dao.atualizar(cliente);

        conexao.close();
    }

    private static void exemploInsert() throws SQLException {
        Cliente cliente = new Cliente();
        cliente.setNome("zezinho");
        cliente.setSexo(TipoSexo.M);
        cliente.setCpf("01234567890");
        cliente.setIdade(20);

        var conexao = FabricaConexoes.criarConexao();
        ClienteDAO dao = new ClienteDAO(conexao);

        dao.inserir(cliente);

        conexao.close();
    }

}
