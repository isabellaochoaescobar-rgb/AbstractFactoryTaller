public class IngredientesChicago implements IngredientesFactory{
    @Override
    public Salsa crearSalsa() {
        return new SalsaBBQ();
    }

    @Override
    public Queso crearQueso() {
        return new QuesoCheddar();
    }

    @Override
    public Masa crearMasa() {
        return new MasaGruesa();
    }
}
