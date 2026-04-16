public class Main {
    public static void main(String[] args) {

        IngredientesFactory localNY = new IngredientesNY();
        Pizza pizzaNY = new Pizza(localNY);
        pizzaNY.mostrarIngredientes();
        pizzaNY.calcularPrecioTotal();

        IngredientesFactory localChicago = new IngredientesChicago();
        Pizza pizzaChicago = new Pizza(localChicago);
        pizzaChicago.mostrarIngredientes();
        pizzaChicago.calcularPrecioTotal();
    }
}
