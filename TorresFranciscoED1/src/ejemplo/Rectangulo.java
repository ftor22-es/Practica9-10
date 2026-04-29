package ejemplo;

public class Rectangulo {
	private int ancho;
	private int alto;
	
	public Rectangulo(int ancho, int alto) {
		this.ancho = ancho;
		this.alto = alto;
	}
	
	public int area() {
		if (this.ancho < 0 || this.alto < 0)
			return -1;
		
		if (this.ancho == 0 || this.alto == 0)
			return 0;
		
		return this.ancho * this.alto;
	}
	
	public int perimetro() {
		if (this.ancho < 0 || this.alto < 0)
			return -1;
		
		if (this.ancho == 0 || this.alto == 0)
			return 0;
		
		return 2 * this.ancho + 2 * this.alto;
	}
}
