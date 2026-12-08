package dk.asgerv.minichr;

import org.junit.jupiter.api.Test;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import static org.assertj.core.api.Assertions.assertThat;

class StreamTasksTest {
    record Movement(String from, String to, int count) {}

    List<Movement> movements = List.of(
            new Movement("A", "B", 120),
            new Movement("A", "C", 80),
            new Movement("B", "C", 600),
            new Movement("D", "B", 40));

    /*
     * Task 1: The total number of animals each herd has received.
     *
     * C# equivalent with LINQ:
     *
     *     Dictionary<string, int> received = movements
     *         .GroupBy(m => m.To)
     *         .ToDictionary(g => g.Key, g => g.Sum(m => m.Count));
     *
     * In C# you group first and sum afterwards in two steps.
     * In Java both steps happen inside one collect(...) call.
     */
    @Test
    void totalAnimalsReceivedPerHerd() {
        // stream() turns the list into a Stream, the Java version of IEnumerable
        // that LINQ-style methods work on. A stream can only be used once.

        // collect(...) ends the stream and builds a result from it,
        // like ToList() or ToDictionary() ends a LINQ query.

        // 1st argument: the key to group by, the receiving herd.
        // Movement::to is a method reference, short for m -> m.to().
        // Like m => m.To in C#. Records get a to() method, not getTo().

        // 2nd argument: what to do with the movements in each group.
        // Without it you would get Map<String, List<Movement>>,
        // like GroupBy alone. summingInt adds up count for each group,
        // like g.Sum(m => m.Count) in C#.

        Map<String, Integer> received = movements
                .stream()
                .collect(
                        Collectors.groupingBy(
                                Movement::to,
                                Collectors.summingInt(Movement::count)
                        ));

        // Result: B received 120 from A + 40 from D = 160,
        //         C received 80 from A + 600 from B = 680.
        // A and D never receive animals, so they are not keys in the map.
        //
        // containsExactlyInAnyOrderEntriesOf checks that the map has exactly these
        // key-value pairs and nothing else. The order does not matter, because a
        // HashMap has no fixed order, just like a Dictionary in C#.
        assertThat(received).containsExactlyInAnyOrderEntriesOf(Map.of(
                "B", 160,
                "C", 680));
    }

    @Test
    void twoLargestReceiversSortedByNumber() {
        List<Map.Entry<String, Integer>> twoLargest = movements.stream()
                .collect(
                        Collectors.groupingBy(
                                Movement::to,
                                Collectors.summingInt(Movement::count)))
                .entrySet()
                .stream()
                .sorted(Map.Entry.comparingByValue(Comparator.reverseOrder()))
                .limit(2)
                .toList();

        assertThat(twoLargest).containsExactly(
                Map.entry("C", 680),
                Map.entry("B", 160));
    }

    @Test
    void allHerdsInvolved() {
        List<String> herds = movements.stream()
                .flatMap(m -> Stream.of(m.from(), m.to()))
                .distinct()
                .toList();

        assertThat(herds).containsExactlyInAnyOrder("A", "B", "C", "D");
    }

    @Test
    void movementOver500() {
        boolean anyOver500 = movements.stream()
                .anyMatch(m -> m.count() > 500);

        assertThat(anyOver500).isTrue();
    }

    @Test
    void firstMovementToC() {
        Optional<Movement> firstC = movements.stream()
                .filter(m -> m.to().equals("C"))
                .findFirst();

        assertThat(firstC).contains(new Movement("A", "C", 80));
    }
}
