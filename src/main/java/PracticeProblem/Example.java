package PracticeProblem;

import java.time.Duration;
import java.util.Arrays;
import java.util.List;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public class Example 
{
	public static void main(String args[]) throws InterruptedException
	{
		List<Integer> numbers = Arrays.asList(1,2,3,4,5,6,7,8,9,10) ;
		
		Mono<List<Integer>>  mono = Mono.just(numbers) ;
		
		Mono<Mono<List<Integer>>> nestedMono=  mono.map((list)->{
			
			return Mono.just(list) ;
		}) ;
		
		nestedMono.subscribe((e)->{
			e.subscribe((l)->{
				System.out.println(l);
			});
		});
		
		Mono<List<Integer>> flatMono =  mono.flatMap((list)->{
			
			return Mono.just(list) ;
		}) ;
		
		flatMono.subscribe((list)->{
			System.out.println(list);
		});
		
		Flux<Object> flux =  mono.flatMapMany((list)->{
			
			return Flux.just(list) ;
		}) ;
		
		flux.subscribe(System.out::println) ;
	}

}
