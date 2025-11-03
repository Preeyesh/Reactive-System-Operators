import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public class ReactiveOperatorsDemo {
    public static void main(String[] args) {
        // 1️⃣ map() operator
        System.out.println("=== MAP Operator ===");
        Flux.just(1, 2, 3, 4, 5)
                .map(i -> i * 2)
                .subscribe(System.out::println);
    }
}