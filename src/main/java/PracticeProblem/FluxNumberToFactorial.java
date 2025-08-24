package PracticeProblem;

import reactor.core.publisher.Flux;

public class FluxNumberToFactorial 
{
	public static int toFactorial(int num)
	{
		int fact = 1 ;
		for(int i=1; i<=num; i++)
		{
			fact *= i ;
		}

		return fact ;
	}
	public static void main(String args[])
	{
		Flux<Integer> number = Flux.range(1, 10) ;
		
		number.subscribe((e)->System.out.print(e+" ")) ;
		System.out.println();
		
		Flux<Integer> factorials = number.map(FluxNumberToFactorial::toFactorial) ;
		
		factorials.subscribe((e)->System.out.print(e+" ")) ;
	}
}
