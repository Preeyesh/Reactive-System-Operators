import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public class ReactiveOperatorsExample {
    public static void main(String[] args) {

        Flux<Integer> numbers = Flux.just(1, 2, 3, 4, 5);

        // map() Operator
        System.out.println("\n=== map() Operator ===");
        numbers
            .map(n -> n * 2)
            .subscribe(System.out::println);

        // filter() Operator
        System.out.println("=== filter() Operator ===");
        numbers
            .filter(n -> n % 2 == 0)
            .subscribe(System.out::println);

        // flatMap() Operator
        System.out.println("=== flatMap() Operator ===");
        numbers
            .flatMap(n -> Flux.just(n, n * 10))
            .subscribe(System.out::println);

        // reduce() Operator
        System.out.println("=== reduce() Operator ===");
        numbers
            .reduce((a, b) -> a + b)
            .subscribe(result -> System.out.println("Sum: " + result));

        // merge() Operator
        System.out.println("=== merge() Operator ===");
        Flux<Integer> even = Flux.just(2, 4, 6);
        Flux<Integer> odd = Flux.just(1, 3, 5);
        Flux.merge(even, odd)
            .subscribe(System.out::println);

        // zip() Operator
        System.out.println("=== zip() Operator ===");
        Flux<String> names = Flux.just("A", "B", "C");
        Flux<Integer> ids = Flux.just(101, 102, 103);
        Flux.zip(names, ids, (n, i) -> n + " - " + i)
            .subscribe(System.out::println);

        // concat() Operator
        System.out.println("=== concat() Operator ===");
        Flux.concat(
            Flux.just("Hello"),
            Flux.just("World")
        ).subscribe(System.out::println);
    }
}
