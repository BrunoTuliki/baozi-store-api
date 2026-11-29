package br.com.baozistore.service;

import br.com.baozistore.exception.ResourceNotFoundException;
import br.com.baozistore.model.Pedido;
import br.com.baozistore.repository.ClienteRepository;
import br.com.baozistore.repository.PedidoRepository;
import br.com.baozistore.repository.ProdutoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PedidoService {
    private final PedidoRepository pedidoRepository;
    private final ClienteRepository clienteRepository;
    private final ProdutoRepository produtoRepository;

    public PedidoService(PedidoRepository pedidoRepository,
                         ClienteRepository clienteRepository,
                         ProdutoRepository produtoRepository) {
        this.pedidoRepository = pedidoRepository;
        this.clienteRepository = clienteRepository;
        this.produtoRepository = produtoRepository;
    }

    public Pedido criar(Pedido pedido) {
        validarReferencias(pedido);
        return pedidoRepository.save(pedido);
    }

    public Pedido atualizar(Long id, Pedido dados) {
        Pedido pedido = buscarPorId(id);
        validarReferencias(dados);
        pedido.setClienteId(dados.getClienteId());
        pedido.setProdutoId(dados.getProdutoId());
        pedido.setQuantidade(dados.getQuantidade());
        return pedidoRepository.save(pedido);
    }

    public Pedido buscarPorId(Long id) {
        return pedidoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Pedido não encontrado: " + id));
    }

    public List<Pedido> listarTodos() {
        return pedidoRepository.findAll();
    }

    public void excluir(Long id) {
        Pedido pedido = buscarPorId(id);
        pedidoRepository.delete(pedido);
    }

    private void validarReferencias(Pedido pedido) {
        if (pedido.getClienteId() == null ||
                !clienteRepository.existsById(pedido.getClienteId())) {
            throw new ResourceNotFoundException("Cliente não encontrado: " + pedido.getClienteId());
        }
        if (pedido.getProdutoId() == null ||
                !produtoRepository.existsById(pedido.getProdutoId())) {
            throw new ResourceNotFoundException("Produto não encontrado: " + pedido.getProdutoId());
        }
    }
}
