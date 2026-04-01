import java.util.ArrayList;
import java.util.List;

public class TypeResolver {

    public PhpType inferTypeFromDoc(PhpVariable variable) {

        PhpDocBlock docBlock = variable.getDocBlock();
        String variableName=variable.getName();

        if(docBlock == null){
            return TypeFactory.createType("mixed");
        }

        List<DocTag> listOfDocTags = docBlock.getTagsByName("var");

        if(!listOfDocTags.isEmpty()){
        for(DocTag tag : listOfDocTags) {
            String tagValue = tag.getValue();
            String[] typeNameParts = tagValue.trim().split(" ");
            String typePart = typeNameParts[0];
            String variablePart = typeNameParts.length > 1 ? typeNameParts[1] : null;

            //name mismatch, multiple tags, named tag and standard tag
            if (variablePart != null && !variablePart.equals(variableName)) {
                continue;
            }

            //union type
            if (typePart.contains("|")) {
                String[] unionTypes = typePart.split("\\|");
                List<PhpType> unionTypeList = new ArrayList<>();
                for (String unionType : unionTypes) {
                    unionTypeList.add(TypeFactory.createType(unionType));
                }
                return TypeFactory.createUnionType(unionTypeList);
            }

            return TypeFactory.createType(typePart);
        }

        }

        //no tags were matched
        return TypeFactory.createType("mixed");
    }
}
