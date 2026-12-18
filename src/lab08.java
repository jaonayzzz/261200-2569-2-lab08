import java.util.*;

public class lab08 {

    /*
     * input: two Strings a and b
     * output: a negative integer, zero, or a positive integer as a is shorter than,
     *         equal to, or longer than b; if lengths are equal, compares lexicographically
     *         ignoring case
     * side effect: none
     */
    static final Comparator<String>  SHORTLEX = (a, b)->{
        if(a.length() != b.length()) return Integer.compare(a.length(), b.length());
        return String.CASE_INSENSITIVE_ORDER.compare(a, b);
    };

    /*
     * input: a Comparator cmp for elements of type E
     * output: a Comparator for Set<E> that compares two sets lexicographically
     *         by their sorted elements (using cmp), and by size if one is a prefix of the other
     * side effect: none (creates temporary lists to sort without modifying the original sets)
     */
    static <E> Comparator<Set<E>> setComparator(Comparator<E> cmp){
        return (s1, s2) -> {
            List<E> l1 = new ArrayList<>(s1);
            List<E> l2 = new ArrayList<>(s2);
            l1.sort(cmp);
            l2.sort(cmp);

            int n = Math.min(l1.size(), l2.size());
            for(int i = 0; i < n; i++){


                int c = cmp.compare(l1.get(i),l2.get(i));
                if(c != 0)return c;
            }
            return Integer.compare(l1.size(), l2.size());
        };
    }

    public static void main(String[] args){
        MaSet<String> mine = new MaSet<>();
        mine.add("hello");
        mine.add("world");
        Set<String> tree = new TreeSet<>(List.of("hello", "world"));
        Set<String> hash = new HashSet<>(List.of("world", "hello"));
        IO.println(mine.equals(hash) && hash.equals(mine));
        IO.println(mine.hashCode() == hash.hashCode());
        List<String> words = new ArrayList<>(List.of("OOP", "course", "so", "EZ"));
        words.sort(SHORTLEX);
        IO.println(words);
        List<Set<String>> sets = new ArrayList<>();
        sets.add(mine);
        sets.add(tree);
        sets.add(hash);
        sets.add(new TreeSet<>(List.of("a", "zz", "b")));
        Collections.sort(sets, setComparator(SHORTLEX));
        IO.println(sets);
        Collections.sort(sets, setComparator(String.CASE_INSENSITIVE_ORDER));
        IO.println(sets);
    }
}