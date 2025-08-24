package PracticeProblem;

import reactor.core.publisher.Flux;

public class RemoveDuplicateFromFluxOfString 
{
	public static void main(String args[])
	{
		Flux<String> words = Flux.just("ravi", "jabbar", "umesh", "jabbar", "ravi") ;
		
		Flux<String> uniqueWords =  words.distinct() ;
		
		uniqueWords.subscribe(System.out::println) ;
	}
	
	

}
