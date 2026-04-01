public class PhpType {
    private final String name;

    public PhpType(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return name;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        PhpType phpType = (PhpType) obj;
        return name.equals(phpType.name);
    }

    @Override
    public int hashCode() {
        return name.hashCode();
    }
}
