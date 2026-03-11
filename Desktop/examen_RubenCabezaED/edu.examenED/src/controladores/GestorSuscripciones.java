package controladores;

public class GestorSuscripciones {

    /**
     * Calcula el costo total de una suscripción.
     * REGLAS:
     * 1. Plan "basico": 10 euros al mes. Plan "premium": 15 euros al mes.
     * 2. Descuento anual: Si se contratan 12 o más meses, se aplica un 10% de descuento al total.
     * 3. Código promocional: Si tienePromo es true, se restan 20 euros al total final.
     * 4. El costo final a cobrar NUNCA puede ser negativo (el mínimo es 0.0).
     * @param plan tipo de plan a contratar, básico o premium.
     * @param meses cantidad de meses a contratar.
     * @param tienePromo indica si el usuario dispone de un código de descuento.
     * @return El costo total calculado de la suscripción, con un mínimo de 0.0.
     * @author Ruben Cabeza
     */
    public double calcularCosto(String plan, int meses, boolean tienePromo) {
        double costoMes = 10.0;
        //No se compara con ==.
        if (plan.equals("premium")) {
            costoMes = 15.0;
        }

        double total = costoMes * meses;

        if (meses >= 12) {
            total = total - (total * 0.10);
        }

        if (tienePromo) {
            total -= 20.0;
        }
        //Se omite la regla 4
        if (total < 0) {
        	total = 0.0;
        }
        return total;
    }

    /**
     * Determina si un usuario tiene acceso a un estreno exclusivo.
     * REGLAS:
     * 1. Los usuarios con plan "premium" siempre pueden ver los estrenos.
     * 2. Los usuarios con plan "basico" solo pueden verlo si llevan 30 o más días suscritos.
     * @param plan el plan actual del usuario.
     * @param diasSuscrito cantidad de días de suscripción.
     * @return true si tiene permitido ver el estreno, false sino.
     * @author Ruben Cabeza
     */
    public boolean puedeVerEstreno(String plan, int diasSuscrito) {
        if (plan=="premium") {
            return true;
        }

        if (plan=="basico" && diasSuscrito > 30) {
            return true;
        }

        return false;
    }

    /**
     * Gestiona la solicitud de cambio de plan del usuario.
     * REGLAS:
     * 1. Si el usuario tiene deudas (saldoPendiente > 0), NO puede hacer ningún cambio (retorna false).
     * 2. Se permite mejorar el plan (Upgrade): de "basico" a "premium" (retorna true).
     * 3. NO se permite rebajar el plan (Downgrade): de "premium" a "basico" (retorna false).
     * 4. Si el plan actual y el nuevo son el mismo, no hay cambio (retorna false).
     * @param planActual el plan que posee el usuario antes del cambio.
     * @param nuevoPlan el plan al que desea migrar el usuario.
     * @param saldoPendiente el importe económico que debe el usuario.
     * @return true si la operación es válida, false sino es válida.
     */
    public boolean cambiarPlan(String planActual, String nuevoPlan, double saldoPendiente) {
        //Es lo primero que debe validarse
    	if (saldoPendiente > 0) {
             return false;
         }
    	//La corrección es que se pone equals en vez de ==.
        if (planActual.equals("basico") && nuevoPlan.equals("premium")) {
            return true;
        }

       
        if (planActual=="premium" && nuevoPlan=="basico") {
            return true;
        }

        return false;
    }
}
