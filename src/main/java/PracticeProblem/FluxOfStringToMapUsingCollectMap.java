package PracticeProblem;

import java.util.Map;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public class FluxOfStringToMapUsingCollectMap 
{
	public static void main(String args[])
	{
		Flux<String> words = Flux.just("Ravi", "Jabbar", "Umesh", "Sagar") ;
		
		Mono<Map<String, Integer>> map =  words.collectMap(e->e, e->e.length()) ;
		
		map.subscribe(System.out::print) ;
	}

}
