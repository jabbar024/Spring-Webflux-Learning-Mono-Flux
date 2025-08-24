package PracticeProblem;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public class MapStringWithLength 
{
	public static void main(String args[])
	{
		Flux<String> flux = Flux.just("ravi","jabbar", "rishabh", "umesh") ;
		
		List<String> str = Arrays.asList("ravi","jabbar", "rishabh", "umesh") ;
				
		Mono<Map<String, Integer>> map =  flux.collect(Collectors.toMap(e->e, i->i.length())) ;
				
		
		map.subscribe(System.out::println) ;
	}

}
