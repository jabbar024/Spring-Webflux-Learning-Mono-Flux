package PracticeProblem;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public class SumFluxOfNumber 
{
	public static void main(String args[])
	{
		Flux<Integer> number = Flux.range(1, 10) ;
		
		Mono<Integer> sum = number.reduce((a,b)->a+b) ;
		
		sum.subscribe(System.out::print) ;
	}
	

}
