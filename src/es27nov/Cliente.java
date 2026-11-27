package es27nov;

public class Cliente {

	public int clienteID;
	
	public char a = 'C';
	public char b = 'l';
	public char c = 'i';
	public char d = 'e';
	public char e = 'n';
	public char f = 't';
	public char g = 'e';
	public char h = ' ';
	public char i = 'P';
	public char l = 'r';
	public char m = 'e';
	public char n = 'e';
	public char o = 's';
	public char p = 'i';
	public char q = 's';
	public char r = 't';
	public char s = 'e';
	public char t = 'n';
	public char u = 't';
	public char v = 'e';
	
	public double totaleAcquisti;
	
	public void displayInfoCliente() {
		System.out.println("ID del cliente: " + clienteID);
		System.out.println("Indicatore: " + a + b + c + d + e + f + g + h + i + l+ m + n + o + p + q + r + s + t + u + v);
		System.out.println("Totale speso: " + totaleAcquisti + " euro");	
		
	}
}
