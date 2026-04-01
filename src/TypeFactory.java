import java.util.List;

// Factory za kreiranje tipova
public class TypeFactory {

    // Kreira jednostavan tip (npr. "User", "int", "string")
    public static PhpType createType(String typeName) {
        return new PhpType(typeName);
    }

    // Kreira union tip (npr. string|int|null)
    public static UnionType createUnionType(List<PhpType> types) {
        return new UnionType(types);
    }
}