package PracticeProblem;

import reactor.core.publisher.Flux;

public class FluxOfNumberIntoList 
{
	public static void main(String args[])
	{
		Flux<Integer> number = Flux.range(1, 20) ;
		
		number.collectList().subscribe((list)->System.out.println(list)) ;
	}

}
