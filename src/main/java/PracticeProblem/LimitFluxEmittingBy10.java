package PracticeProblem;

import java.time.Duration;

import reactor.core.publisher.Flux;

public class LimitFluxEmittingBy10 
{
	public static void main(String args[]) throws InterruptedException
	{
		Flux<Integer> numbers = Flux.range(1, 100).limitRate(10).delayElements(Duration.ofMillis(500)) ;
		numbers.subscribe(System.out::println) ;
		
		Thread.sleep(100000);
		
	}

}
