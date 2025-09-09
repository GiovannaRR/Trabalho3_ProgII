package cadastroclientes;

import java.io.IOException;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import java.util.ArrayList;
import java.util.List;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.control.cell.PropertyValueFactory;

public class TelaControlador {
    
    @FXML private TextField nome;
    @FXML private TextField cidade;
    @FXML private TextField estado;
    @FXML private TextField telefone;
    @FXML private TextField cep;
    @FXML private TextField rua;
    @FXML private TextField numero;
    
    private Buscador buscador;
    private List<Cliente> listaClientes;

    @FXML 
    private void initialize(){
        buscador = new Buscador();
        listaClientes = new ArrayList();
        colunaCodigo.setCellValueFactory(new PropertyValueFactory<>("codigo"));
        colunaNome.setCellValueFactory(new PropertyValueFactory<>("nome"));
        colunaTelefone.setCellValueFactory(new PropertyValueFactory<>("telefone"));
        
        colunaCidade.setCellValueFactory(cid -> {
            return new SimpleStringProperty(
                cid.getValue().getEndereco().getCidade()
            );
        }
        );
        colunaEstado.setCellValueFactory(est -> {
            return new SimpleStringProperty(
                est.getValue().getEndereco().getEstado()
            );
        }
        );
        
        listaClientes = FXCollections.observableArrayList();
        tabelaClientes.setItems((ObservableList<Cliente>) listaClientes);
    }
    
    @FXML
    public void buscarCep() throws IOException{
        try{
            Endereco e = buscador.buscar(cep.getText());
            rua.setText(e.getRua());
            numero.setText(e.getNumero());
            cidade.setText(e.getCidade());
            estado.setText(e.getEstado());
        }
        catch(IOException e){
            System.out.print(e.getMessage());
        }
    }
    
    @FXML
    public void cadastrarCliente(){
        Endereco endereco = new Endereco(
            cep.getText(),
            rua.getText(),
            numero.getText(),
            cidade.getText(),
            estado.getText()
        );
   
        Cliente c = new Cliente(
            nome.getText(),
            endereco,
            telefone.getText()
        );
        
        listaClientes.add(c);
        limpar();
    }
    
    @FXML
    public void limpar(){
        nome.clear();
        cep.clear();
        rua.clear();
        numero.clear();
        cidade.clear();
        estado.clear();
        telefone.clear();      
    }
    
    @FXML 
    private TableView<Cliente> tabelaClientes;
    @FXML 
    private TableColumn<Cliente, Integer> colunaCodigo;
    @FXML 
    private TableColumn<Cliente, String> colunaNome;
    @FXML 
    private TableColumn<Cliente, String> colunaCidade;
    @FXML 
    private TableColumn<Cliente, String> colunaEstado;
    @FXML 
    private TableColumn<Cliente, String> colunaTelefone;   
}

    