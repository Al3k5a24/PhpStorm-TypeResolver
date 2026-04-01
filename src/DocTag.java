// Predstavlja jedan @var tag
public class DocTag {
    private final String name;
    private final String value;

    public DocTag(String name, String value) {
        this.name = name;
        this.value = value;
    }

    // Vraća vrednost POSLE @var (bez "@var" dela)
    public String getValue() {
        return value;
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return "@" + name + " " + value;
    }
}