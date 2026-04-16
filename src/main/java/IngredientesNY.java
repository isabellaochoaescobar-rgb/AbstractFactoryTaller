public class IngredientesNY implements IngredientesFactory {

    @Override
    public Salsa crearSalsa() {
        return new SalsaTomate();
    }

    @Override
    public Queso crearQueso() {
        return new QuesoMozzarella();
    }

    @Override
    public Masa crearMasa() {
        return new MasaFina();
    }
}
