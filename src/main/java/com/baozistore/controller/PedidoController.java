package com.baozistore.controller;
import com.baozistore.model.Pedido;
import com.baozistore.repository.*;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;
@RestController @RequestMapping("/pedidos")
public class PedidoController {
 private final PedidoRepository pedidos; private final ClienteRepository clientes; private final ProdutoRepository produtos;
 public PedidoController(PedidoRepository p, ClienteRepository c, ProdutoRepository pr){pedidos=p;clientes=c;produtos=pr;}
 @PostMapping @ResponseStatus(HttpStatus.CREATED)
 public Pedido criar(@Valid @RequestBody Pedido pedido){
  if(!clientes.existsById(pedido.getClienteId())) throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"clienteId não existe");
  if(!produtos.existsById(pedido.getProdutoId())) throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"produtoId não existe");
  return pedidos.save(pedido);
 }
 @GetMapping public List<Pedido> listar(){return pedidos.findAll();}
 @GetMapping("/{id}") public Pedido buscar(@PathVariable Long id){return pedidos.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Pedido não encontrado"));}
 @PutMapping("/{id}")
 public Pedido atualizar(@PathVariable Long id,
                         @Valid @RequestBody Pedido dados) {

     Pedido pedido = pedidos.findById(id)
         .orElseThrow(() -> new ResponseStatusException(
             HttpStatus.NOT_FOUND, "Pedido não encontrado"));

     if (!clientes.existsById(dados.getClienteId())) {
         throw new ResponseStatusException(
             HttpStatus.BAD_REQUEST, "clienteId não existe");
     }

     if (!produtos.existsById(dados.getProdutoId())) {
         throw new ResponseStatusException(
             HttpStatus.BAD_REQUEST, "produtoId não existe");
     }

     pedido.setClienteId(dados.getClienteId());
     pedido.setProdutoId(dados.getProdutoId());
     pedido.setQuantidade(dados.getQuantidade());

     return pedidos.save(pedido);
 }
 @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT)
 public void excluir(@PathVariable Long id){if(!pedidos.existsById(id)) throw new ResponseStatusException(HttpStatus.NOT_FOUND,"Pedido não encontrado"); pedidos.deleteById(id);}
}