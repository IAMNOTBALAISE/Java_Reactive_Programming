import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

public class Lec02EmptyErrorTest {



    private static Mono<String> getUsername(int userId) {
        return switch(userId){
            case 1 -> Mono.just("sam");
            case 2 -> Mono.empty(); //null
            default -> Mono.error(new RuntimeException("Invalid user id: " + userId));
        };
    }


    @Test
    public void userTest(){
        StepVerifier.create(getUsername(1))
                .expectNext("sam")
                .expectComplete()
                .verify(); // similar to subscribe() but with assertions
    }

    @Test
    public void emptyTest(){
        StepVerifier.create(getUsername(2))
                .expectComplete()
                .verify(); // similar to subscribe() but with assertions
    }

    @Test
    public void errorTest1(){
        StepVerifier.create(getUsername(3))
                .expectError()
                .verify(); // similar to subscribe() but with assertions
    }
    @Test
    public void errorTest2(){
        StepVerifier.create(getUsername(3))
                .expectError(RuntimeException.class)
                .verify(); // similar to subscribe() but with assertions
    }

    @Test
    public void errorTest3(){
        StepVerifier.create(getUsername(3))
                .expectErrorMessage("Invalid user id: 3")
                .verify(); // similar to subscribe() but with assertions
    }

    @Test
    public void errorTest4(){
        StepVerifier.create(getUsername(3))
                .consumeErrorWith( ex ->{
                    Assertions.assertEquals(ex.getMessage(),"Invalid user id: 3");
                    Assertions.assertEquals(RuntimeException.class,ex. getClass());
                })
                .verify(); // similar to subscribe() but with assertions
    }

}
