package cargo;

public class DangerousCargo implements CargoType {
    public String getDescription() {
        return "Dangerous cargo (requires special handling)";
    }
}
