
package dao;

import domain.Categoria;
import domain.Produto;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author jean_
 */
public class ProdutoDAO {
          
    public void inserir(Produto prod) throws ClassNotFoundException, SQLException{
        // Insere todos os dados do produto no banco de dados       
	// Observe que o parâmetro é um objeto do tipo Produto (prod), 
        // portanto você deverá ler de um Frame os dados, criar um objeto 
        // do tipo Produto e passar como parâmetro para essa função
        //
        // O ID do produto é auto numeração
	//
	// INSERT INTO nome_tabela (CAMPOS separados por virgula)  VALUES 
        //    ( VALORES separados por vírgula )
        
        String sql = "INSERT INTO produto (nome, quantidade, preco, idcategoria)  VALUES (?,?,?,?)";
        
        PreparedStatement pstmnt = ConexaoPostgres.obterConexsao().prepareStatement(sql,PreparedStatement.RETURN_GENERATED_KEYS);
        int index = 1;
        pstmnt.setString(index++, prod.getNome());
        pstmnt.setInt(index++, prod.getQuatidade());
        pstmnt.setFloat(index++, prod.getPreco());
        pstmnt.setInt(index++, prod.getCategoria().getIdCategoria());
        
        pstmnt.execute();
        
        ResultSet res = pstmnt.getGeneratedKeys();
        if(res.next()){
            int id = res.getInt(1);
            prod.setIdProduto(id);
        }
        
    }

    
    public void alterar (Produto prod) throws ClassNotFoundException, SQLException{

	// Altera no banco os dados do produto
        // O código do produto deve ser um produto já inserido
        // Os demais campos são os novos dados
        // UPDATE nome_tabela SET campos = novos_valores
        //	WHERE campo_codigo = cod
        
        
        String sql = "UPDATE produto SET nome=?, quantidade=?, preco=?, idcategoria=? WHERE idproduto = " + prod.getIdProduto();
        
        PreparedStatement pstmnt = ConexaoPostgres.obterConexsao().prepareStatement(sql,PreparedStatement.RETURN_GENERATED_KEYS);
        int index = 1;
        pstmnt.setString(index++, prod.getNome());
        pstmnt.setInt(index++, prod.getQuatidade());
        pstmnt.setFloat(index++, prod.getPreco());
        pstmnt.setInt(index++, prod.getCategoria().getIdCategoria());
        
        pstmnt.execute();
        
        ResultSet res = pstmnt.getGeneratedKeys();
        if(res.next()){
            int id = res.getInt(1);
            prod.setIdProduto(id);
        }
        
    }

    public Produto pesquisar (int id ) throws ClassNotFoundException, SQLException{

	// Pesquisa no banco pelo ID passado como parâmetro 
        //  e retorna um objeto do tipo Produto.
        //  Antes de retornar deve criar um objeto do tipo Produto.
        // SELECT * FROM nome_tabela WHERE campo_codigo = cod_pesquisa
        Statement stmnt = ConexaoPostgres.obterConexsao().createStatement();
        Produto produto = null;
        
        String sql = "SELECT * FROM produto as prod, categoria as cat WHERE idproduto = "+ id;
        ResultSet res = stmnt.executeQuery(sql);
        
        while(res.next()){
            Categoria cat = new Categoria(res.getInt("idcategoria"),res.getString("descricao"));
            produto = new Produto(res.getInt("idproduto"), res.getString("nome"), res.getInt("quantidade"), res.getFloat("preco"), cat);

        }
        
        return produto;
    }    

    public List<Produto> listar(int limite) throws ClassNotFoundException, SQLException{

	// Pesquisa no banco e retorna, através de um List, 
        // todos os produtos que estão com a quantidade abaixo
        // 	do limite
        // No seu Frame, chame essa função e preencha a tabela com o
        //	resultado do List
        // SELECT * FROM nome_tabela  WHERE qtde < limite
        // return lista;
        
        Statement stmnt;
        stmnt = ConexaoPostgres.obterConexsao().createStatement();
        List<Produto> lista = new ArrayList();
        Produto prod;
        Categoria cat;
        
        String sql = "SELECT * FROM produto as prod, categoria as cat WHERE quantidade < " + limite;
        ResultSet res = stmnt.executeQuery(sql);
        
        while(res.next()){
            cat = new Categoria(res.getInt("idcategoria"),res.getString("descricao"));
            prod = new Produto(res.getInt("idproduto"), res.getString("nome"), res.getInt("quantidade"), res.getFloat("preco"), cat);

            lista.add(prod);
        }
        
        return lista;
    }

    public List<Produto> listar() throws ClassNotFoundException, SQLException{

	// Pesquisa no banco e retorna, através de um List,
        // todos os produtos
        // 	
        // No seu Frame, chame essa função e preencha a tabela com o
        //	resultado do List
        // SELECT * FROM nome_tabela 
        // return lista;
        
        Statement stmnt;
        stmnt = ConexaoPostgres.obterConexsao().createStatement();
        List<Produto> lista = new ArrayList();
        Produto prod;
        Categoria cat;
        
        String sql = "SELECT * FROM produto as prod, categoria as cat";
        ResultSet res = stmnt.executeQuery(sql);
        
        while(res.next()){
            cat = new Categoria(res.getInt("idcategoria"),res.getString("descricao"));
            prod = new Produto(res.getInt("idproduto"), res.getString("nome"), res.getInt("quantidade"), res.getFloat("preco"), cat);

            lista.add(prod);
        }
        
        return lista;
    }
    
    public List<Produto> listar(Categoria cat) throws SQLException, ClassNotFoundException{

	// Pesquisa no banco e retorna, através de um List,
        // todos os produtos de uma determinada categoria
        // 	
        // No seu Frame, chame essa função e preencha a tabela com o
        //	resultado do List
        // SELECT * FROM nome_tabela WHERE idCategoria = id_parametro_pesq
        // return lista;
        
        Statement stmnt;
        stmnt = ConexaoPostgres.obterConexsao().createStatement();
        List<Produto> lista = new ArrayList();
        Produto prod;
        
        String sql = "SELECT * FROM produto as prod, categoria as cat WHERE prod.idcategoria = " + cat.getIdCategoria();
        ResultSet res = stmnt.executeQuery(sql);
        
        while(res.next()){
            cat = new Categoria(res.getInt("idcategoria"),res.getString("descricao"));
            prod = new Produto(res.getInt("idproduto"), res.getString("nome"), res.getInt("quantidade"), res.getFloat("preco"), cat);

            lista.add(prod);
        }
        
        return lista;
    }

    
}
