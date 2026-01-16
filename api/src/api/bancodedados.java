package api;

import java.sql.Connection; //gerencia a conexão
import java.sql.DriverManager; //gerencia o drive 
import java.sql.ResultSet; //Armazena as consultas no banco com o select
import java.sql.Statement; //gerenciar as consultas 

public class bancodedados {
	private Connection connection = null; // Cria uma variável como vazia
	private Statement statement = null; // Cria uma variável como vazia
	private ResultSet resultset = null; // Cria uma variável como vazia

	public void conectar() {
		String servidor = "jdbc:mysql://localhost:3306/cadastro";
		String usuario = "root";
		String senha = "Aluno";
		String driver = "com.mysql.cj.jdbc.Driver";
		try {
			Class.forName(driver);
			this.connection = DriverManager.getConnection(servidor,usuario,senha);
			this.statement = this.connection.createStatement();
		}catch(Exception e) {
			System.out.println("Error"+e.getMessage());
		}
				
	}public boolean estaConectado() {
		if(this.connection!=null) {
			return true;
		}else {
			return false;
		}
	}
	public void inserirContato(String nome, String telefone) {
		try {
			String query="insert into contato(nome,telefone) values ('"+nome+"','"+telefone+"')";
			this.statement.executeUpdate(query);
		 		}catch(Exception e) {
		 System.out.println("Error: "+e.getMessage());
	}
	}
		public void listarContato() {
			try {
			String query = "select * from contato order by nome";
			this.resultset = this.statement.executeQuery(query);
			while(this.resultset.next()) {
				System.out.println("ID: "+ this.resultset.getString("id")+" Nome: "+this.resultset.getString("nome")+" telefone: "+ this.resultset.getString("telefone"));
		}
			}catch(Exception e) {
    		System.out.println("Erro"+e.getMessage());
		}
		}
		public void editarContato(String id,String nome, String telefone) {
			try {
			String query= "update contato set nome= '"+nome+"',telefone= '"+telefone+"' where id ="+id+"";
					this.statement.executeUpdate(query);
			}catch(Exception e) {
        		System.out.println("Erro"+e.getMessage());
        		
        	}
		}
		public void apagarContato(String id) {
			try {
				String query = "delete from contato where id = '"+id+"'";
						this.statement.executeUpdate(query);
			}catch(Exception e) {
        		System.out.println("Erro"+e.getMessage());
		}
		}
        public void desconectar() {
        	try {
                this.connection.close();
        	}catch(Exception e) {
        		System.out.println("Erro"+e.getMessage());
        		
        	}
        }
		
			
		
	
	
}
