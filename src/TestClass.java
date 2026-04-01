public class TestClass {

}

// Test 1: /** @var User */
private static void test1(TypeResolver resolver) {
    System.out.println("Test 1: Simple type without name");

    DocTag tag = new DocTag("var", "User");
    PhpDocBlock docBlock = new PhpDocBlock(Arrays.asList(tag));
    PhpVariable variable = new PhpVariable("$user", docBlock);

    PhpType result = resolver.inferTypeFromDoc(variable);

    System.out.println("  Input: /** @var User */ for $user");
    System.out.println("  Expected: User");
    System.out.println("  Got: " + result);
    System.out.println("  Status: " + (result.getName().equals("User") ? "✅ PASS" : "❌ FAIL"));
    System.out.println();
}

// Test 2: /** @var Logger $log */
private static void test2(TypeResolver resolver) {
    System.out.println("Test 2: Type with variable name");

    DocTag tag = new DocTag("var", "Logger $log");
    PhpDocBlock docBlock = new PhpDocBlock(Arrays.asList(tag));
    PhpVariable variable = new PhpVariable("$log", docBlock);

    PhpType result = resolver.inferTypeFromDoc(variable);

    System.out.println("  Input: /** @var Logger $log */ for $log");
    System.out.println("  Expected: Logger");
    System.out.println("  Got: " + result);
    System.out.println("  Status: " + (result.getName().equals("Logger") ? "✅ PASS" : "❌ FAIL"));
    System.out.println();
}

// Test 3: /** @var string|int */
private static void test3(TypeResolver resolver) {
    System.out.println("Test 3: Union type");

    DocTag tag = new DocTag("var", "string|int");
    PhpDocBlock docBlock = new PhpDocBlock(Arrays.asList(tag));
    PhpVariable variable = new PhpVariable("$id", docBlock);

    PhpType result = resolver.inferTypeFromDoc(variable);

    System.out.println("  Input: /** @var string|int */ for $id");
    System.out.println("  Expected: string|int (UnionType)");
    System.out.println("  Got: " + result);
    System.out.println("  Status: " + (result instanceof UnionType ? "✅ PASS" : "❌ FAIL"));
    System.out.println();
}

// Test 4: Više @var tagova
private static void test4(TypeResolver resolver) {
    System.out.println("Test 4: Multiple @var tags");

    DocTag tag1 = new DocTag("var", "int $id");
    DocTag tag2 = new DocTag("var", "string $name");
    PhpDocBlock docBlock = new PhpDocBlock(Arrays.asList(tag1, tag2));
    PhpVariable variable = new PhpVariable("$name", docBlock);

    PhpType result = resolver.inferTypeFromDoc(variable);

    System.out.println("  Input: /** @var int $id, @var string $name */ for $name");
    System.out.println("  Expected: string");
    System.out.println("  Got: " + result);
    System.out.println("  Status: " + (result.getName().equals("string") ? "✅ PASS" : "❌ FAIL"));
    System.out.println();
}

// Test 5: Pogrešno ime
private static void test5(TypeResolver resolver) {
    System.out.println("Test 5: Name mismatch");

    DocTag tag = new DocTag("var", "Admin $admin");
    PhpDocBlock docBlock = new PhpDocBlock(Arrays.asList(tag));
    PhpVariable variable = new PhpVariable("$guest", docBlock);

    PhpType result = resolver.inferTypeFromDoc(variable);

    System.out.println("  Input: /** @var Admin $admin */ for $guest");
    System.out.println("  Expected: mixed");
    System.out.println("  Got: " + result);
    System.out.println("  Status: " + (result.getName().equals("mixed") ? "✅ PASS" : "❌ FAIL"));
    System.out.println();
}

// Test 6: Bez DocBlock-a
private static void test6(TypeResolver resolver) {
    System.out.println("Test 6: No DocBlock");

    PhpVariable variable = new PhpVariable("$data", null);

    PhpType result = resolver.inferTypeFromDoc(variable);

    System.out.println("  Input: No DocBlock for $data");
    System.out.println("  Expected: mixed");
    System.out.println("  Got: " + result);
    System.out.println("  Status: " + (result.getName().equals("mixed") ? "✅ PASS" : "❌ FAIL"));
    System.out.println();
}

// Test 7: DocBlock bez @var tagova
private static void test7(TypeResolver resolver) {
    System.out.println("Test 7: DocBlock without @var tags");

    DocTag tag1 = new DocTag("param", "int $age");
    DocTag tag2 = new DocTag("return", "bool");
    PhpDocBlock docBlock = new PhpDocBlock(Arrays.asList(tag1, tag2));
    PhpVariable variable = new PhpVariable("$user", docBlock);

    PhpType result = resolver.inferTypeFromDoc(variable);

    System.out.println("  Input: /** @param int $age, @return bool */ for $user");
    System.out.println("  Expected: mixed (no @var tags)");
    System.out.println("  Got: " + result);
    System.out.println("  Status: " + (result.getName().equals("mixed") ? "✅ PASS" : "❌ FAIL"));
    System.out.println();
}

// Test 8: Union tip sa više od 2 tipa
private static void test8(TypeResolver resolver) {
    System.out.println("Test 8: Union type with 3 types");

    DocTag tag = new DocTag("var", "string|int|null");
    PhpDocBlock docBlock = new PhpDocBlock(Arrays.asList(tag));
    PhpVariable variable = new PhpVariable("$value", docBlock);

    PhpType result = resolver.inferTypeFromDoc(variable);

    System.out.println("  Input: /** @var string|int|null */ for $value");
    System.out.println("  Expected: string|int|null (UnionType with 3 types)");
    System.out.println("  Got: " + result);

    boolean isCorrect = false;
    if (result instanceof UnionType) {
        UnionType union = (UnionType) result;
        isCorrect = union.getTypes().size() == 3;
    }

    System.out.println("  Status: " + (isCorrect ? "✅ PASS" : "❌ FAIL"));
    System.out.println();
}

// Test 9: Union tip sa imenom promenljive
private static void test9(TypeResolver resolver) {
    System.out.println("Test 9: Union type with variable name");

    DocTag tag = new DocTag("var", "string|int $id");
    PhpDocBlock docBlock = new PhpDocBlock(Arrays.asList(tag));
    PhpVariable variable = new PhpVariable("$id", docBlock);

    PhpType result = resolver.inferTypeFromDoc(variable);

    System.out.println("  Input: /** @var string|int $id */ for $id");
    System.out.println("  Expected: string|int (UnionType)");
    System.out.println("  Got: " + result);
    System.out.println("  Status: " + (result instanceof UnionType ? "✅ PASS" : "❌ FAIL"));
    System.out.println();
}

// Test 10: Union tip sa imenom koje se NE podudara
private static void test10(TypeResolver resolver) {
    System.out.println("Test 10: Union type with mismatched name");

    DocTag tag = new DocTag("var", "string|int $id");
    PhpDocBlock docBlock = new PhpDocBlock(Arrays.asList(tag));
    PhpVariable variable = new PhpVariable("$name", docBlock);

    PhpType result = resolver.inferTypeFromDoc(variable);

    System.out.println("  Input: /** @var string|int $id */ for $name");
    System.out.println("  Expected: mixed");
    System.out.println("  Got: " + result);
    System.out.println("  Status: " + (result.getName().equals("mixed") ? "✅ PASS" : "❌ FAIL"));
    System.out.println();
}

// Test 11: Više tagova, prvi je relevantan
private static void test11(TypeResolver resolver) {
    System.out.println("Test 11: Multiple tags, first match");

    DocTag tag1 = new DocTag("var", "Logger $log");
    DocTag tag2 = new DocTag("var", "User $user");
    DocTag tag3 = new DocTag("var", "Admin $admin");
    PhpDocBlock docBlock = new PhpDocBlock(Arrays.asList(tag1, tag2, tag3));
    PhpVariable variable = new PhpVariable("$log", docBlock);

    PhpType result = resolver.inferTypeFromDoc(variable);

    System.out.println("  Input: /** @var Logger $log, @var User $user, @var Admin $admin */ for $log");
    System.out.println("  Expected: Logger");
    System.out.println("  Got: " + result);
    System.out.println("  Status: " + (result.getName().equals("Logger") ? "✅ PASS" : "❌ FAIL"));
    System.out.println();
}

// Test 12: Više tagova, poslednji je relevantan
private static void test12(TypeResolver resolver) {
    System.out.println("Test 12: Multiple tags, last match");

    DocTag tag1 = new DocTag("var", "Logger $log");
    DocTag tag2 = new DocTag("var", "User $user");
    DocTag tag3 = new DocTag("var", "Admin $admin");
    PhpDocBlock docBlock = new PhpDocBlock(Arrays.asList(tag1, tag2, tag3));
    PhpVariable variable = new PhpVariable("$admin", docBlock);

    PhpType result = resolver.inferTypeFromDoc(variable);

    System.out.println("  Input: /** @var Logger $log, @var User $user, @var Admin $admin */ for $admin");
    System.out.println("  Expected: Admin");
    System.out.println("  Got: " + result);
    System.out.println("  Status: " + (result.getName().equals("Admin") ? "✅ PASS" : "❌ FAIL"));
    System.out.println();
}

// Test 13: Standard type sa union-like imenom tipa (false positive)
private static void test13(TypeResolver resolver) {
    System.out.println("Test 13: Type name contains pipe character");

    DocTag tag = new DocTag("var", "ArrayOr|Collection");
    PhpDocBlock docBlock = new PhpDocBlock(Arrays.asList(tag));
    PhpVariable variable = new PhpVariable("$data", docBlock);

    PhpType result = resolver.inferTypeFromDoc(variable);

    System.out.println("  Input: /** @var ArrayOr|Collection */ for $data");
    System.out.println("  Expected: UnionType (splits on |)");
    System.out.println("  Got: " + result);
    System.out.println("  Status: " + (result instanceof UnionType ? "✅ PASS" : "❌ FAIL"));
    System.out.println();
}

// Test 14: Whitespace u union tipu
private static void test14(TypeResolver resolver) {
    System.out.println("Test 14: Union type with spaces");

    DocTag tag = new DocTag("var", "string | int | null");
    PhpDocBlock docBlock = new PhpDocBlock(Arrays.asList(tag));
    PhpVariable variable = new PhpVariable("$value", docBlock);

    PhpType result = resolver.inferTypeFromDoc(variable);

    System.out.println("  Input: /** @var string | int | null */ for $value");
    System.out.println("  Expected: string|int|null (UnionType, trimmed)");
    System.out.println("  Got: " + result);

    boolean isCorrect = false;
    if (result instanceof UnionType) {
        UnionType union = (UnionType) result;
        // Proveri da li su tipovi pravilno trimovani
        boolean allTrimmed = union.getTypes().stream()
                .allMatch(t -> !t.getName().startsWith(" ") && !t.getName().endsWith(" "));
        isCorrect = union.getTypes().size() == 3 && allTrimmed;
    }

    System.out.println("  Status: " + (isCorrect ? "✅ PASS" : "❌ FAIL"));
    System.out.println();
}

// Test 15: Kombinacija standard type i named type tagova
private static void test15(TypeResolver resolver) {
    System.out.println("Test 15: Mix of standard and named tags");

    DocTag tag1 = new DocTag("var", "User");  // Standard type (bez imena)
    DocTag tag2 = new DocTag("var", "Logger $log");
    PhpDocBlock docBlock = new PhpDocBlock(Arrays.asList(tag1, tag2));
    PhpVariable variable = new PhpVariable("$user", docBlock);

    PhpType result = resolver.inferTypeFromDoc(variable);

    System.out.println("  Input: /** @var User, @var Logger $log */ for $user");
    System.out.println("  Expected: User (first tag without name applies)");
    System.out.println("  Got: " + result);
    System.out.println("  Status: " + (result.getName().equals("User") ? "✅ PASS" : "❌ FAIL"));
    System.out.println();
}

// Test 16: Svi tagovi imaju imena koja se ne poklapaju
private static void test16(TypeResolver resolver) {
    System.out.println("Test 16: All tags have mismatched names");

    DocTag tag1 = new DocTag("var", "Logger $log");
    DocTag tag2 = new DocTag("var", "User $user");
    DocTag tag3 = new DocTag("var", "Admin $admin");
    PhpDocBlock docBlock = new PhpDocBlock(Arrays.asList(tag1, tag2, tag3));
    PhpVariable variable = new PhpVariable("$database", docBlock);

    PhpType result = resolver.inferTypeFromDoc(variable);

    System.out.println("  Input: /** @var Logger $log, @var User $user, @var Admin $admin */ for $database");
    System.out.println("  Expected: mixed (no matching tags)");
    System.out.println("  Got: " + result);
    System.out.println("  Status: " + (result.getName().equals("mixed") ? "✅ PASS" : "❌ FAIL"));
    System.out.println();
}

void main() {
    TypeResolver resolver = new TypeResolver();

    System.out.println("🧪 Running tests...\n");

    // Test 1: Jednostavan tip
    test1(resolver);

        // Test 2: Tip sa imenom
        test2(resolver);
        // Test 3: Union tip
        test3(resolver);
        // Test 4: Više tagova
        test4(resolver);
        // Test 5: Pogrešno ime
        test5(resolver);

    test6(resolver);
    test7(resolver);
    test8(resolver);
    test9(resolver);
    test10(resolver);
    test11(resolver);
    test12(resolver);
    test13(resolver);
    test14(resolver);
    test15(resolver);
    test16(resolver);

    System.out.println("\n✅ All tests completed!");
}
