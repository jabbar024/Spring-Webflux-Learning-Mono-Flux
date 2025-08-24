package PracticeProblem;

import java.util.Arrays;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public class CreateFluxFormArrayAndSumElement 
{
	public static void main(String args[])
	{
		int[] nums = {1,2,3,4,5,6,7,8,9,10} ;
		
		Mono<Integer> ans = Flux.fromStream(Arrays.stream(nums).boxed()).reduce((a,b)->a+b) ;
		
		ans.subscribe(System.out::println) ;
	}

}
