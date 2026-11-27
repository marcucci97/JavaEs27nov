package es27nov;

public class Cliente {

	public int clienteID;
	
	boolean Preesistente;
	
	public double totaleAcquisti;
	
	public void displayInfoCliente() {
		System.out.println("ID del cliente: " + clienteID);
		
		System.out.println("Cliente Preesistente: " + Preesistente);
		Preesistente =! Preesistente;
		
		System.out.println("Totale speso: " + totaleAcquisti + " euro");	
		
	}
}
