package PracticeProblem;

import java.time.Duration;

import reactor.core.publisher.Flux;
import reactor.util.function.Tuple2;

public class CombiningPublisher 
{
	public static void main(String args[]) throws InterruptedException
	{
		Flux<Integer> flux1 = Flux.range(1, 50).delayElements(Duration.ofMillis(100)) ;
		
		Flux<Integer> flux2 = Flux.range(50, 50).delayElements(Duration.ofMillis(200)) ;
		
		
		Flux<Tuple2<Integer, Integer>> zipFlux = Flux.zip(flux1, flux2) ;
	
//		zipFlux.subscribe(e->System.out.println(e.getT1()));
//		zipFlux.subscribe(e->System.out.println(e.getT2()));
		
		Flux<Tuple2<Integer, Integer>> zipWithFlux = flux1.zipWith(flux2) ;
		
//		zipWithFlux.subscribe(e->System.out.println(e.getT1()));
//		zipWithFlux.subscribe(e->System.out.println(e.getT2()));
		
		Flux<Integer> mergeFlux = Flux.merge(flux1, flux2) ;
		
//		mergeFlux.subscribe((e)->System.out.print(e+" ")) ;
		
		Flux<Integer> mergeWithFlux = flux1.mergeWith(flux2) ;
		
//		mergeWithFlux.subscribe((e)->System.out.print(e+" ")) ;
		
		Flux<Integer> concatFlux = Flux.concat(flux1, flux2) ;
		
//		concatFlux.subscribe((e)->System.out.print(e+" ")) ;
		

		Flux<Integer> concatWithFlux = flux1.concatWith(flux2) ;
		
		concatWithFlux.subscribe((e)->System.out.print(e+" ")) ;
		
		
		Thread.sleep(30000);
 
	}

}
