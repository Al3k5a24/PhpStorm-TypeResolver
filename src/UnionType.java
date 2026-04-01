import java.util.List;
import java.util.stream.Collectors;

// Union tip (npr. string|int|null)
public class UnionType extends PhpType {
    private final List<PhpType> types;

    public UnionType(List<PhpType> types) {
        super("union");
        this.types = types;
    }

    public List<PhpType> getTypes() {
        return types;
    }

    @Override
    public String toString() {
        return types.stream()
                .map(PhpType::toString)
                .collect(Collectors.joining("|"));
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        UnionType that = (UnionType) obj;
        return types.equals(that.types);
    }

    @Override
    public int hashCode() {
        return types.hashCode();
    }
}