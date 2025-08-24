package PracticeProblem;

import java.time.Duration;

import reactor.core.publisher.Flux;

public class CreateFluxOfNumberAndPrint 
{
	public static void main(String[] args) throws InterruptedException {
		
		System.out.println(Thread.currentThread().getName());
		Flux<Integer> numbers = Flux.range(1, 20).delayElements(Duration.ofMillis(200)) ;
		numbers.subscribe((e)->{
			System.out.println(Thread.currentThread().getName()+" Print this Value = "+e);
		}) ;
		
		System.out.println(Thread.currentThread().getName());

		Thread.sleep(20000);
	}
}
