
package br.com.baozistore;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import br.com.baozistore.controller.ClienteController;
import br.com.baozistore.exception.ResourceNotFoundException;
import br.com.baozistore.model.Cliente;
import br.com.baozistore.repository.ClienteRepository;

@ExtendWith(MockitoExtension.class)
class ClienteControllerTest {

    @Mock
    private ClienteRepository repository;

    @InjectMocks
    private ClienteController controller;

    // TESTE 1 - Criar cliente
    @Test
    void deveCriarCliente() {

        Cliente cliente = new Cliente(
            "João",
            LocalDate.of(2026, 11, 28)
        );

        when(repository.save(any(Cliente.class)))
            .thenReturn(cliente);

        Cliente resultado = controller.criar(cliente);

        assertNotNull(resultado);
        assertEquals("João", resultado.getNome());

        verify(repository).save(cliente);
    }

    // TESTE 2 - Listar clientes
    @Test
    void deveListarClientes() {

        Cliente cliente = new Cliente(
            "Maria",
            LocalDate.of(2026, 11, 28)
        );

        when(repository.findAll())
            .thenReturn(List.of(cliente));

        List<Cliente> resultado = controller.listarTodos();

        assertEquals(1, resultado.size());
        assertEquals("Maria", resultado.get(0).getNome());
    }

    // TESTE 3 - Buscar cliente por ID
    @Test
    void deveBuscarClientePorId() {

        Cliente cliente = new Cliente(
            "Carlos",
            LocalDate.of(2026, 11, 28)
        );

        when(repository.findById(1L))
            .thenReturn(Optional.of(cliente));

        Cliente resultado = controller.buscarPorId(1L);

        assertNotNull(resultado);
        assertEquals("Carlos", resultado.getNome());
    }

    // TESTE 4 - Buscar cliente inexistente
    @Test
    void deveLancarErroQuandoClienteNaoExistir() {

        when(repository.findById(99L))
            .thenReturn(Optional.empty());

        assertThrows(
            ResourceNotFoundException.class,
            () -> controller.buscarPorId(99L)
        );
    }

    // TESTE 5 - Atualizar cliente
    @Test
    void deveAtualizarCliente() {

        Cliente cliente = new Cliente(
            "João",
            LocalDate.of(2026, 11, 28)
        );

        Cliente dados = new Cliente(
            "João Atualizado",
            LocalDate.of(2026, 11, 28)
        );

        when(repository.findById(1L))
            .thenReturn(Optional.of(cliente));

        when(repository.save(any(Cliente.class)))
            .thenAnswer(invocation -> invocation.getArgument(0));

        Cliente resultado = controller.atualizar(1L, dados);

        assertEquals("João Atualizado", resultado.getNome());

        verify(repository).save(cliente);
    }

    // TESTE 6 - Excluir cliente
    @Test
    void deveExcluirCliente() {

        Cliente cliente = new Cliente(
            "Pedro",
            LocalDate.of(2026, 11, 28)
        );

        when(repository.findById(1L))
            .thenReturn(Optional.of(cliente));

        controller.excluir(1L);

        verify(repository).delete(cliente);
    }
}