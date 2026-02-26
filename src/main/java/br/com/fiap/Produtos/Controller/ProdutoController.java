package br.com.fiap.Produtos.Controller;

import br.com.fiap.Produtos.Model.Produto;
import br.com.fiap.Produtos.Service.ProdutoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/produto")
public class ProdutoController {

    @Autowired
    private ProdutoService produtoService;

    //Método reponsável por criar um novo produto no banco de dados
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Produto salvar(@ResponseBody Produto produto){
        return produtoService.salvar(produto);
    }

    //Método reponsável por buscar id
    @GetMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public Produto buscarPorId(@PathVariable Long id){
        return produtoService.buscarPorId(id);
    }

    //Método responsável por retornar a lista dos produtos
    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public List<Produto> buscarTodos(){
        return produtoService.buscarTodos();
    }

    //Método responsável por excluir
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void excluir(@PathVariable Long id){
        produtoService.excluir(id);
    }

    //Método responsável por atualizar
    @PutMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public Produto atualizar(@PathVariable Long id, @RequestBody Produto produto){
        return produtoService.atualizar(id, produto);
    }

}
