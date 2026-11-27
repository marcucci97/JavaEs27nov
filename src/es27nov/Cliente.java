package es27nov;

public class Cliente {

	public int clienteID;
	public String descrizione = "cliente -";
	public double totaleAcquisti;
	
	public void displayInfoCliente() {
		System.out.println("ID del cliente: " + clienteID);
		System.out.println("Indicatore: " + descrizione);
		System.out.println("Totale speso: " + totaleAcquisti + " euro");	
		
	}
}
