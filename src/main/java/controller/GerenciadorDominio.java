/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import dao.CategoriaDAO;
import dao.ConexaoPostgres;
import dao.ProdutoDAO;
import domain.Categoria;
import domain.Produto;
import java.sql.SQLException;
import java.util.List;

/**
 *
 * @author fsmar
 */
public class GerenciadorDominio {
    
    private CategoriaDAO catDAO;
    private ProdutoDAO prodDAO;
    
    protected GerenciadorDominio() throws ClassNotFoundException, SQLException {
        //TESTE
        ConexaoPostgres.obterConexsao();
        catDAO = new CategoriaDAO(); 
        prodDAO = new ProdutoDAO();
    }
    
    public int inserirCategoria(String descricao) throws ClassNotFoundException, SQLException{
        
        Categoria cat = new Categoria(descricao);
        catDAO.inserir(cat);
        
        return cat.getIdCategoria();
    }
    
    public List<Categoria> listarCategoria() throws ClassNotFoundException, SQLException{
        return catDAO.listar();
    }
    
    public int inserirProduto(String nome, int quantidade, float preco, Categoria idcategoria) throws ClassNotFoundException, SQLException{
        
        Produto prod = new Produto(nome, quantidade, preco, idcategoria);
        prodDAO.inserir(prod);
        
        return prod.getIdProduto();
    }
    
    public Produto pesquisarProduto(int id) throws ClassNotFoundException, SQLException{
        return prodDAO.pesquisar(id);
        
    }
    
    public void alterarProduto(Produto prod, String nome, int quatidade, float preco, Categoria categoria) throws ClassNotFoundException, SQLException{
       
        prod.setNome(nome);
        prod.setQuatidade(quatidade);
        prod.setPreco(preco);
        prod.setCategoria(categoria);
        
        prodDAO.alterar(prod);
    }
    
    public List<Produto> listarProdutosLimite(int limite) throws ClassNotFoundException, SQLException{
        return prodDAO.listar(limite);
    }
    
    public List<Produto> listarProdutos() throws ClassNotFoundException, SQLException{
        return prodDAO.listar();
    }
    
    public List<Produto> listarProdutosCategoria(Categoria cat) throws ClassNotFoundException, SQLException{
        return prodDAO.listar(cat);
    }
    
}
