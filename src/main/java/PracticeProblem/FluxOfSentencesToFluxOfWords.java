package PracticeProblem;

import reactor.core.publisher.Flux;

public class FluxOfSentencesToFluxOfWords 
{
	public static void main(String args[])
	{
		Flux<String> flux = Flux.just("Implementations of Collector that implement various useful reduction operations",
									"accumulating elements into collections",
									"summarizing elements according to various criteria"
				);
		
//		Using FlatMap
//		Flux<String> words =  flux.flatMap((sentences)-> Flux.just(sentences.split(" "))).doOnNext((e)->System.out.print(" ")) ;
//		
//		words.subscribe(System.out::print);
		
		
//		Using concatMap
		
		Flux<String> words = flux.concatMap((e)-> Flux.just(e.split(" "))).doOnNext((e)->System.out.print(" ")) ;
		
		words.subscribe(System.out::print);
	}

}
