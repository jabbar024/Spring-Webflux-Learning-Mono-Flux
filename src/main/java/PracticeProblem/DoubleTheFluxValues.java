package PracticeProblem;

import reactor.core.publisher.Flux;

public class DoubleTheFluxValues 
{
	public static void main(String[] args) 
	{
		Flux<Integer> flux = Flux.range(1, 10).doOnNext(e->System.out.print(" ")) ;
		flux.subscribe(System.out::print) ;
		System.out.println();
		flux.map((e)->e*2).subscribe(System.out::print);
		
		
	}

}
