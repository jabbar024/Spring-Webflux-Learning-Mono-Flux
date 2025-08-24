package PracticeProblem;

import java.util.List;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public class CollectSortedListMethod 
{
	public static void main(String args[])
	{
		Flux<Integer> randomNumber = Flux.just(4,6,4,3,6,8,7,5,4,2,5,7,6,4,1,2,4,8,9) ;
		
		Mono<List<Integer>> sortedList =  randomNumber.collectSortedList() ;
		
		sortedList.subscribe((list)->System.out.println(list)) ;
	}

}
