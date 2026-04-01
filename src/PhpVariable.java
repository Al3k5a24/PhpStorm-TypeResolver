// Predstavlja PHP promenljivu (npr. $user)
public class PhpVariable {
    private final String name;
    private final PhpDocBlock docBlock;

    public PhpVariable(String name, PhpDocBlock docBlock) {
        this.name = name;
        this.docBlock = docBlock;
    }

    // Vraća ime promenljive (npr. "$user")
    public String getName() {
        return name;
    }

    // Vraća DocBlock ili null
    public PhpDocBlock getDocBlock() {
        return docBlock;
    }

    @Override
    public String toString() {
        return "PhpVariable{" + name + "}";
    }
}