package PracticeProblem;

import reactor.core.publisher.Flux;

public class FluxOfNameToUppercase 
{
	public static void main(String args[])
	{
		Flux<String> flux = Flux.just("ravi","jabbar", "rishabh", "umesh") ;
		flux.map(String::toUpperCase).subscribe(System.out::println) ;
	}

}
