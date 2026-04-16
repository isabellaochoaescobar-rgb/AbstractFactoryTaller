public class Pizza {
    private Queso queso;
    private Salsa salsa;
    private Masa masa;

    public Pizza (IngredientesFactory ingredientes){
        salsa = ingredientes.crearSalsa();
        queso = ingredientes.crearQueso();
        masa = ingredientes.crearMasa();
    }

    public double calcularPrecioTotal() {
        return salsa.precio() + queso.precio() + masa.precio();
    }

    public void mostrarIngredientes() {
        System.out.println("Ingredientes de la pizza:");
        System.out.println("- " + masa.descripcion() + " $" + masa.precio());
        System.out.println("- " + salsa.descripcion() + " $" + salsa.precio());
        System.out.println("- " + queso.descripcion() + " $" + queso.precio());
        System.out.println("Precio total: $" + calcularPrecioTotal());
    }
}
