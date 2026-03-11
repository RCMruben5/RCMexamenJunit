package controladores;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class GestorSuscripcionesTest {

	GestorSuscripciones gestor;
	
	@BeforeEach
	void preparacion() {
		//Preparacion, para iniciar un gestor nuevo antes de cada Test
        gestor = new GestorSuscripciones();
    }
	
	@Test
    void testCalcularCostoPlanesBasicos() {
        //Comprueba la regla 1, la asignación del precio sin descuentos.
        assertEquals(30.0, gestor.calcularCosto("basico", 3, false), 0.01, "Plan básico por 3 meses debería ser 30 euros");
        assertEquals(45.0, gestor.calcularCosto("premium", 3, false), 0.01, "Plan premium por 3 meses debería ser 45 euros");
	}
	
	@Test
    void testCalcularCostoDescuentoAnual() {
        //Comprueba la regla 2, descuento del 10% aplicado al llegar a los 12 meses.
        assertEquals(110.0, gestor.calcularCosto("basico", 11, false), 0.01, "11 meses sin descuento son 110 euros");
        assertEquals(108.0, gestor.calcularCosto("basico", 12, false), 0.01, "12 meses con 10% de descuento son 108 euros");
    }
	
	@Test
    void testCalcularCostoNoNegativo() {
        //Comprueba la regla 4, el precio nunca debe ser menor a 0.0 si la promo supera el costo.
        assertEquals(0.0, gestor.calcularCosto("basico", 1, true), 0.01, "El costo total con promoción no debe bajar de 0.0");
    }
	
	@Test
    void testPuedeVerEstrenoPremium() {
        //Comprueba la regla 1 de estrenos, los premium siempre pueden ver los estrenos, da igual la antiguedad.
        assertTrue(gestor.puedeVerEstreno("premium", 1), "El usuario premium siempre puede ver estrenos");
    }
	
	@Test
    void testPuedeVerEstrenoBasicoLimites() {
        //Comprueba la regla 2 de estrenos en sus casos límite, los 30 días
        assertFalse(gestor.puedeVerEstreno("basico", 29), "El usuario básico con 29 días NO puede ver estrenos");
        assertTrue(gestor.puedeVerEstreno("basico", 30), "El usuario básico con exactamente 30 días SÍ puede ver estrenos");
    }
	
	@Test
    void testCambiarPlanConDeudas() {
        //Comprueba la regla 1 de cambio, si tiene deudas se bloquea.
        assertFalse(gestor.cambiarPlan("basico", "premium", 10.5), "No se permite ningún cambio si hay deuda pendiente");
    }
}
