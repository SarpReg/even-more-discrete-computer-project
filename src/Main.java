import java.util.Set;

// Let's ignore the new compact main file for now :)
public final class Main {
    public static void main(String[] args) {
        function();
        lucas();
        graphTheory();
    }

    public static void function() {
        var domain = Set.of(1, 2, 3, 4, 5);
        var coDomain = Set.of('t', 'u', 'v', 'w', 'x', 'y', 'z');

        System.out.println("Generating 5 random functions");
        for (int i = 0; i < 5; i++) {
            var function = Function.fromRandom(domain, coDomain, "msb");

            System.out.println(function);
        }
    }

    public static void lucas() {
        for (int i = 0; i < 8; i++) {
            System.out.printf("L%d : %d\n", i, Lucas.L(i));
        }
    }

    public static void graphTheory() {
        // TODO: graph theory portion goes here...
    }
}