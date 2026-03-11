package controladores;

public class GestorBiblioteca {

    private int stockLibros;

    public GestorBiblioteca(int stockInicial) {
        this.stockLibros = stockInicial;
    }

    public int getStock() {
        return stockLibros;
    }

    /**
     * Intenta prestar un libro.
     * REGLAS:
     * 1. Solo se presta si hay al menos 1 libro disponible (stock > 0).
     * 2. Reduce el stock en 1 y devuelve true.
     * 3. Si no hay stock, devuelve false y no modifica el stock.
     * @return true si se prestó el libro correctamente, false si no hay stock
     * @author Ruben Cabeza
     */
    public boolean prestarLibro() {
    	//Ponía >= 0, se cambia a >0 para que se cumpla la primera regla.
        if (stockLibros > 0) {
            stockLibros--;
            return true;
        }
        return false;
    }

    /**
     * Gestiona la devolución y cálculo de multas.
     * REGLAS:
     * 1. Incrementa el stock de libros en 1 (el libro vuelve al estante).
     * 2. Calcula la multa base: 0.50 euros por día de retraso.
     * 3. Penalización extra: Si el retraso es mayor a 10 días, suma 5 euros fijos.
     * 4. Descuento Socio: Si esSocio es true, se aplica un 10% de descuento sobre el total calculado.
     * @param diasRetraso días en los que se ha retrasado en devolver un libro.
     * @param esSocio indica si el usuario tiene carnet de socio.
     * @return el importe total de la multa.
     * @author Ruben Cabeza
     */
    
    public double devolverLibro(int diasRetraso, boolean esSocio) {
    	//La corrección es el stockLibros, antes el libro no se sumaba al estante.
    	stockLibros++;
        double multa = 0.0;

        if (diasRetraso > 0) {
            multa = diasRetraso * 0.50;
            //La corrección es que la regla 3 es > a 10 días para la multa.
            if (diasRetraso > 10) {
                multa += 5.0;
            }
            
            if (esSocio) {
                multa = multa * 1.10;
            }
        }
        //La corrección es que el int no devuelve decimales
        return multa;
    }
    
    /**
     * Gestiona la devolución de un lote de libros a la vez.
     * REGLAS:
     * 1. Procesa cada libro sumando sus multas individuales.
     * 2. Si el array es nulo o está vacío, la multa total es 0.0.
     * 3. Bonificación masiva: Si se devuelven 5 o más libros en el mismo lote, se restan 2.0 euros a la multa total.
     * Se le indica los días de retraso de cada uno en un array
     * @param retrasos, un array donde se indica los días de retraso de un libro.
     * @param esSocio, indica si el usuario tiene carnet de socio para aplicarlo a las devoluciones.
     * @return el importe total a pagar por todo el lote.
     * @author Ruben Cabeza
     */
    public double devolverLote(int[] retrasos, boolean esSocio) {
        if (retrasos == null || retrasos.length == 0) {
            return 0.0;
        }

        double totalMulta = 0.0;
        //La corrección es que antes ponía i = 1 y entonces se saltaba el primer libro.
        for (int i = 0; i < retrasos.length; i++) {
            totalMulta += devolverLibro(retrasos[i], esSocio);
        }
        //La corrección es que ponía > 5 y la regla 3 es 5 o más, también se restan 2 euros no se suman como ponía.
        if (retrasos.length >= 5) {
            totalMulta -= 2.0; 
        }

        return totalMulta;
    }
}



