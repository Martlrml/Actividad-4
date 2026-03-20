package Ejercicio4;

public class Main {

	public static void main(String[] args) {
		
		Cliente Muchachin_1 = new Cliente();
		
		Muchachin_1.setNombre("Leonel");
		Muchachin_1.setApellido("Castro");
		Muchachin_1.setDNI(49090934);
		Muchachin_1.setTelf(549113224);
		Muchachin_1.setEmail("Leonel@fatimarem.edu.ar");
		Muchachin_1.setDireccion("Ana maria janer");
		Muchachin_1.setLocalidad("Villa Soladaty");
		Muchachin_1.setCod_Postal(1437);
		Muchachin_1.setNum_Secreto(23332);
		Muchachin_1.setClase_Cliente('L');
		Muchachin_1.setTipo_Tarjet("Visa");
		Muchachin_1.setNum_Tarjet(234234234);
		Muchachin_1.setTipo_Billetera("Gold");
		Muchachin_1.setSaldo_Cuenta(80000.0);
		Muchachin_1.setDeuda_Cuenta(15000.0);
		Muchachin_1.MostrasDatos();
	}

}
