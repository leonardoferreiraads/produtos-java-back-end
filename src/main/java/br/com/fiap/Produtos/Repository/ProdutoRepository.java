package br.com.fiap.Produtos.Repository;

import br.com.fiap.Produtos.Model.Produto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProdutoRepository extends JpaRepository<Produto, Long> {

}
