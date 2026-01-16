package api;

public class principal {

	public static void main(String[] args) {
		bancodedados banc = new bancodedados();
		banc.conectar();
		if(banc.estaConectado()) {
			//banc.inserirContato("Jerônimo Júnio Araújo Silva", "(21)96962-4869");
			banc.editarContato("1", "Rayza", "(85)986729024");
			banc.apagarContato("2");
			banc.listarContato();
		}else {
			System.out.println("Não foi possivel conectar ao banco de dados");
		}

	}

}
