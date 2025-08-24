package PracticeProblem;

import java.util.Collection;
import java.util.List;
import java.util.Map;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public class FluxOfWordToMapByStartingWord 
{
	public static void main(String args[])
	{
		Flux<String> words = Flux.just("apple", "apricot", "banana", "blueberry", "cherry", "cranberry") ;
		
		Mono<Map<Character, Collection<String>>> map = words.collectMultimap((word)-> word.charAt(0)) ;
		
//		Mono<Map<Character, String>> map2 = words.collectMap((word)-> word.charAt(0)) ;
		
		map.subscribe(System.out::println) ;
		
//		map2.subscribe(System.out::println) ;
	}

}
