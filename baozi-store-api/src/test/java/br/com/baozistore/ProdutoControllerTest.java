package br.com.baozistore;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.util.List;
import java.util.Optional;


import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import br.com.baozistore.controller.ProdutoController;
import br.com.baozistore.exception.ResourceNotFoundException;
import br.com.baozistore.model.Produto;
import br.com.baozistore.repository.ProdutoRepository;

@ExtendWith(MockitoExtension.class)
class ProdutoControllerTest {

    @Mock
    private ProdutoRepository repository;

    @InjectMocks
    private ProdutoController controller;

    @Test
    void deveCriarProduto() {
        Produto produto = new Produto();

        when(repository.save(any(Produto.class)))
                .thenReturn(produto);

        Produto resultado = controller.criar(produto);

        assertNotNull(resultado);
        verify(repository).save(produto);
    }

    @Test
    void deveListarProdutos() {
        when(repository.findAll())
                .thenReturn(List.of(new Produto()));

        List<Produto> resultado = controller.listarTodos();

        assertEquals(1, resultado.size());
    }

    @Test
    void deveBuscarProdutoPorId() {
        Produto produto = new Produto();

        when(repository.findById(1L))
                .thenReturn(Optional.of(produto));

        Produto resultado = controller.buscarPorId(1L);

        assertNotNull(resultado);
    }

    @Test
    void deveLancarErroQuandoProdutoNaoExistir() {
        when(repository.findById(99L))
                .thenReturn(Optional.empty());

        assertThrows(
                ResourceNotFoundException.class,
                () -> controller.buscarPorId(99L)
        );
    }

    @Test
    void deveAtualizarProduto() {
        Produto produto = new Produto();

        when(repository.findById(1L))
                .thenReturn(Optional.of(produto));

        when(repository.save(any(Produto.class)))
                .thenReturn(produto);

        Produto resultado = controller.atualizar(1L, produto);

        assertNotNull(resultado);
        verify(repository).save(produto);
    }

    @Test
    void deveExcluirProduto() {
        Produto produto = new Produto();

        when(repository.findById(1L))
                .thenReturn(Optional.of(produto));

        controller.excluir(1L);

        verify(repository).delete(produto);	
        }
}