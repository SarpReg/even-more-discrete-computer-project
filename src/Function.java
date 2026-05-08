import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.stream.Collectors;

public final class Function<TDomain, TCodomain> {
    private final Set<TCodomain> coDomain;
    private final Map<TDomain, TCodomain> fn;
    private final String name;

    public Function(Map<TDomain, TCodomain> fn, Set<TCodomain> coDomain, String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Given name cannot be null or blank");
        }

        this.fn = Collections.unmodifiableMap(fn);
        this.coDomain = Collections.unmodifiableSet(coDomain);
        this.name = name;
    }

    public static <T1, T2> Function<T1, T2> fromRandom(Set<T1> domain, Set<T2> codomain, String name) {
        var map = new HashMap<>();
        var rng = new Random();
        for (var key: domain) {
            map.put(key, getRandomElementFromSet(codomain, rng));
        }

        return new Function(map, codomain, name);
    }

    private static <T> T getRandomElementFromSet(Set<T> set, Random sharedRng) {
        int target = sharedRng.nextInt(set.size());
        int i = 0;
        for (var member: set) {
            if (target == i) {
                return member;
            }

            i++;
        }

        return null;
    }

    public Set<TCodomain> getCoDomain() {
        return coDomain;
    }

    public Map<TDomain, TCodomain> getFn() {
        return fn;
    }

    public String getName() {
        return name;
    }

    public Set<TDomain> getDomain() {
        return fn.keySet();
    }

    public Collection<TCodomain> getRange() {
        return fn.values();
    }

    public boolean isOneToOne() {
        return getDomain().size() == getRange().stream()
                .distinct()
                .count();
    }

    @Override
    public String toString() {
        var sb = new StringBuilder();
        sb.append("Range: {")
            .append(getRange()
                    .stream()
                    .map(s -> s.toString())
                    .collect(Collectors.joining(", ")))
            .append('}')
            .append('\n')
            .append("Codomain: {")
            .append(coDomain
                    .stream()
                    .map(s -> s.toString())
                    .collect(Collectors.joining(", ")))
            .append('}')
            .append('\n');

        fn.forEach((k, v) -> {
            sb.append(name)
                .append('(')
                .append(k)
                .append(')')
                .append(" = ")
                .append(v)
                .append('\n');
        });

        sb.append("Is one to one: ")
            .append(isOneToOne())
            .append('\n');

        return sb.toString();
    }
}
