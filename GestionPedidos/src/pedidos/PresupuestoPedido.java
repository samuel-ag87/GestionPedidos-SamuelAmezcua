package pedidos;

public class PresupuestoPedido {
	public double calcularSubtotal(double precioUnitario, int unidades) {
	    return precioUnitario * unidades;
	}

	public double calcularDescuento(double subtotal, double porcentaje) {
	    return subtotal * porcentaje / 100.0;
	}
	
	public double calcularTotal(double subtotal, double descuento) {
	    return subtotal - descuento;
	}

}
