/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import domain.Produto;
import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;

/**
 *
 * @author fsmar
 */
public class TableModelProduto extends AbstractTableModel {
    
    private List listaProdutos = new ArrayList();

    @Override
    public int getRowCount() {
        return listaProdutos.size();
    }

    @Override
    public int getColumnCount() {
        return 5;
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        
        Produto produto = (Produto) listaProdutos.get(rowIndex);
        
        switch(columnIndex){
            case 0: return produto.getIdProduto();
            case 1: return produto.getNome();
            case 2: return produto.getQuatidade();
            case 3: return produto.getPreco();
            case 4: return produto.getCategoria();
            
        }        
        return null;
    }

    @Override
    public String getColumnName(int column) {
        String nomes[] = {"ID", "Nome", "Qtde", "Preço", "Categoria"};
        return nomes[column]; 
    }
    
    public Object getItem (int rowIndex) {
        return listaProdutos.get(rowIndex);        
    }
    
    public void adicionar (Object item) {
        listaProdutos.add(item);
        fireTableRowsInserted( listaProdutos.size() - 1, listaProdutos.size() - 1 );
        
    }
    
    public void remover (int indice) {
        listaProdutos.remove(indice);
        fireTableRowsDeleted( indice, indice );
        
    }
    
    public void setLista(List<Object> novaLista) {
        if ( novaLista == null || novaLista.isEmpty()) {
            if ( !listaProdutos.isEmpty() ) {
                listaProdutos.clear();
                fireTableRowsDeleted(0,0);
            }
        } else {
            listaProdutos = novaLista;
            fireTableRowsInserted( 0, listaProdutos.size() - 1);
        }
           
    }
    
    public List<Object> getLista() {
        return listaProdutos;
    }
    
}
