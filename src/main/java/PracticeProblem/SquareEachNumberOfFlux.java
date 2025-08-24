package PracticeProblem;

import reactor.core.publisher.Flux;

public class SquareEachNumberOfFlux 
{
	public static void main(String[] args) 
	{
		Flux<Integer> flux = Flux.range(1, 10).doOnNext(e->System.out.print(" ") ).doOnComplete(()->System.out.println()) ;
		
		flux.subscribe(System.out::print);
		
		flux.map(e->e*e).subscribe(System.out::print) ;
		
	}

}
