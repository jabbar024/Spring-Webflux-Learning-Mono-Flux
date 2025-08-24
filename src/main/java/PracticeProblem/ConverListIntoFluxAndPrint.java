package PracticeProblem;

import java.util.Arrays;
import java.util.List;

import reactor.core.publisher.Flux;

public class ConverListIntoFluxAndPrint 
{
	public static void main(String args[])
	{
		List<Integer> list = Arrays.asList(1,2,3,4,5,6,7,8,9,10) ;
		
		Flux<Integer> flux = Flux.fromIterable(list) ;
		
		flux.subscribe(System.out::println) ;
	}

}
