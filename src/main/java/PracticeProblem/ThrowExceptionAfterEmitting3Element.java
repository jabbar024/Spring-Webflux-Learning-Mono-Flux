package PracticeProblem;

import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public class ThrowExceptionAfterEmitting3Element 
{
	public static void main(String args[])
	{
		Flux<Integer> numbers = Flux.just(1,2,3)
				.concatWith(Mono.error(new RuntimeException()));
		
		numbers.subscribe(System.out::println);
		
//		numbers.subscribe(new Subscriber() {
//
//			@Override
//			public void onSubscribe(Subscription s) 
//			{
//				System.out.println("Connection Establish With Publisher");
//				s.request(3);
//			}
//
//			@Override
//			public void onNext(Object t) 
//			{
//				System.out.println(t);
//			}
//
//			@Override
//			public void onError(Throwable t)
//			{
//				
//			}
//
//			@Override
//			public void onComplete() 
//			{
//				throw new RuntimeException() ;
//			}
//		});
		
	}
}
