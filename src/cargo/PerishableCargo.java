package cargo;

public class PerishableCargo implements CargoType {
    public String getDescription() {
        return "Perishable (requires fast delivery)";
    }
}
