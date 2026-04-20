/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package domain;

/**
 *
 * @author fsmar
 */
public class Produto {
    private int idProduto;
    private String nome;
    private int quatidade;
    private float preco;
    private Categoria categoria;

    public Produto(int idProduto, String nome, int quatidade, float preco, Categoria categoria) {
        this.idProduto = idProduto;
        this.nome = nome;
        this.quatidade = quatidade;
        this.preco = preco;
        this.categoria = categoria;
    }

    public Produto(String nome, int quatidade, float preco, Categoria categoria) {
        this.nome = nome;
        this.quatidade = quatidade;
        this.preco = preco;
        this.categoria = categoria;
    }
    
    

    public int getIdProduto() {
        return idProduto;
    }

    public void setIdProduto(int idProduto) {
        this.idProduto = idProduto;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getQuatidade() {
        return quatidade;
    }

    public void setQuatidade(int quatidade) {
        this.quatidade = quatidade;
    }

    public float getPreco() {
        return preco;
    }

    public void setPreco(float preco) {
        this.preco = preco;
    }

    public Categoria getCategoria() {
        return categoria;
    }

    public void setCategoria(Categoria categoria) {
        this.categoria = categoria;
    }
    
    
}
