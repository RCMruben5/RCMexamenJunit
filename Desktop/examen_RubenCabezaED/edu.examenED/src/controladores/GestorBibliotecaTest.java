package controladores;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class GestorBibliotecaTest {

	GestorBiblioteca biblioteca;
	
	@BeforeEach
	void preparacion() {
		//Preparación, inicia con 10 libros antes de cada Test.
		biblioteca = new GestorBiblioteca(10);
	}
	
	@Test
	void testPrestarLibroConStock() {
		//Comprueba que se puede prestar si hay stock y que el stock se reduce.
		assertTrue(biblioteca.prestarLibro(), "Debería permitir prestar si hay stock");
		assertEquals(9, biblioteca.getStock(), "El stock debe reducirse en 1");
	}

	
	@Test
	void testPrestarLibroSinStock() {
		//Comprueba que no se preste libro sin stock y que el el stock no debe modificarse.
        GestorBiblioteca biblioVacia = new GestorBiblioteca(0);
        assertFalse(biblioVacia.prestarLibro(), "No debería permitir prestar sin stock");
        assertEquals(0, biblioVacia.getStock(), "El stock no debe modificarse si falla el préstamo");
    }
		
	@Test
    void testDevolverLibroSinRetraso() {
        //Comprueba la devolución sin días de retraso
        assertEquals(0.0, biblioteca.devolverLibro(0, false), 0.01, "Sino hay retraso la multa es 0");
        assertEquals(11, biblioteca.getStock(), "El stock debe aumentar al devolver");
    }
	
	@Test
	void testDevolverLibroMultaNormal() {
		//Calcula la multa base: 0.50 euros por día de retraso sin llegar a 10 días.
		assertEquals(5.0, biblioteca.devolverLibro(10, false), 0.01, "10 días a 0.50 sin penalización extra debe ser 5.0");
	}
	
	@Test
	void testDevolverLibroConPenalizacion() {
		//Comprueba el límite, superar los 10 días aplica los 5 euros.
		assertEquals(10.5, biblioteca.devolverLibro(11, false), 0.01, "11 días (5.5) + 5 euros fijos debe ser 10.5");
    }
	
	@Test
    void testDevolverLibroDescuentoSocio() {
		// Verifica que los socios reciben un 10% de descuento en multas normales
        assertEquals(4.5, biblioteca.devolverLibro(10, true), 0.01, "10 días (5.0) con 10% descuento debe ser 4.5");
        // Verifica el descuento sobre multas con penalización
        assertEquals(9.45, biblioteca.devolverLibro(11, true), 0.01, "11 días penalizados (10.5) con descuento debe ser 9.45");
    }
	
	@Test
    void testDevolverLoteVacioNulo() {
        // Casos límites de arrays para evitar excepciones
        assertEquals(0.0, biblioteca.devolverLote(null, false), 0.01, "Un array nulo genera 0 de multa");
        assertEquals(0.0, biblioteca.devolverLote(new int[]{}, false), 0.01, "Un array vacío genera 0 de multa");
    }
	
	
}

