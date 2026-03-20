package Ejercicio4;

public class Cliente {

	String Nombre;
	String Apellido;
	int DNI;
	int Telf;
	String Email;
	String Direccion;
	String Localidad;
	int Cod_Postal;
	int Num_Secreto;
	char clase_Cliente;
	String Tipo_Tarjet;
	int Num_Tarjet;
	String Tipo_Billetera;
	double Saldo_Cuenta;
	double Deuda_Cuenta;

	public Cliente() {
	}

	public String getNombre() {
		return Nombre;
	}

	public void setNombre(String nombre) {
		Nombre = nombre;
	}

	public String getApellido() {
		return Apellido;
	}

	public void setApellido(String apellido) {
		Apellido = apellido;
	}

	public int getDNI() {
		return DNI;
	}

	public void setDNI(int dNI) {
		DNI = dNI;
	}

	public int getTelf() {
		return Telf;
	}

	public void setTelf(int telf) {
		Telf = telf;
	}

	public String getEmail() {
		return Email;
	}

	public void setEmail(String email) {
		Email = email;
	}

	public String getDireccion() {
		return Direccion;
	}

	public void setDireccion(String direccion) {
		Direccion = direccion;
	}

	public String getLocalidad() {
		return Localidad;
	}

	public void setLocalidad(String localidad) {
		Localidad = localidad;
	}

	public int getCod_Postal() {
		return Cod_Postal;
	}

	public void setCod_Postal(int cod_Postal) {
		Cod_Postal = cod_Postal;
	}

	public int getNum_Secreto() {
		return Num_Secreto;
	}

	public void setNum_Secreto(int num_Secreto) {
		Num_Secreto = num_Secreto;
	}

	public char getClase_Cliente() {
		return clase_Cliente;
	}

	public void setClase_Cliente(char clase_Cliente) {
		this.clase_Cliente = clase_Cliente;
	}

	public String getTipo_Tarjet() {
		return Tipo_Tarjet;
	}

	public void setTipo_Tarjet(String tipo_Tarjet) {
		Tipo_Tarjet = tipo_Tarjet;
	}

	public int getNum_Tarjet() {
		return Num_Tarjet;
	}

	public void setNum_Tarjet(int num_Tarjet) {
		Num_Tarjet = num_Tarjet;
	}

	public String getTipo_Billetera() {
		return Tipo_Billetera;
	}

	public void setTipo_Billetera(String tipo_Billetera) {
		Tipo_Billetera = tipo_Billetera;
	}

	public double Ahorros() {
		Saldo_Cuenta *= 1.10;
		return Saldo_Cuenta;
	}
	
	public double Liquidacion() {
		Saldo_Cuenta -= Deuda_Cuenta;
		return Saldo_Cuenta;
	}

	public void setSaldo_Cuenta(double saldo_Cuenta) {
		Saldo_Cuenta = saldo_Cuenta;
	}

	public double Cobranza() {
		Deuda_Cuenta += 5000;
		return Deuda_Cuenta;
	}

	public void setDeuda_Cuenta(double deuda_Cuenta) {
		Deuda_Cuenta = deuda_Cuenta;
	}

	public String Datos() {
		return "Nombre: " + Nombre + "\nApellido: " + Apellido + "\nDNI: " + DNI + "\nTelf: " + Telf + "\nEmail: "
				+ Email + "\nDireccion: " + Direccion + "\nLocalidad: " + Localidad + "\nCod_Postal: " + Cod_Postal
				+ "\nNum_Secreto: " + Num_Secreto + "\nclase_Cliente: " + clase_Cliente + "\nTipo_Tarjet: " + Tipo_Tarjet
				+ "\nNum_Tarjet: " + Num_Tarjet + "\nTipo_Billetera: " + Tipo_Billetera + "\nSaldo_Cuenta: " + Ahorros()
				+ "\nDeuda_Cuenta: " + Cobranza() + "\nLiquidacion: " + Liquidacion();
	}
	
	public void MostrasDatos() {
		System.out.println("Se inicio sesion correctamente");
		System.out.println(Datos());
	}

}
