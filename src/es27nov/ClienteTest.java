package es27nov;

public class ClienteTest {

	public static void main(String[] args) {
		Cliente mioCliente = new Cliente();
		
		mioCliente.clienteID = 123456789;
		mioCliente.descrizione = "Cliente preesistente nel Database";
		mioCliente.totaleAcquisti = 58.73; 
		
		// inizializzazione campi dell'istanza
		mioCliente.displayInfoCliente();

	}

}
