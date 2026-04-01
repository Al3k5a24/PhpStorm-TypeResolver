import java.util.List;
import java.util.stream.Collectors;

// Predstavlja ceo /** */ komentar
public class PhpDocBlock {
    private final List<DocTag> tags;

    public PhpDocBlock(List<DocTag> tags) {
        this.tags = tags;
    }

    // Vraća sve tagove sa određenim imenom (npr. "var")
    public List<DocTag> getTagsByName(String tagName) {
        return tags.stream()
                .filter(tag -> tag.getName().equals(tagName))
                .collect(Collectors.toList());
    }

    public List<DocTag> getAllTags() {
        return tags;
    }

    @Override
    public String toString() {
        return "DocBlock{" + tags.size() + " tags}";
    }
}