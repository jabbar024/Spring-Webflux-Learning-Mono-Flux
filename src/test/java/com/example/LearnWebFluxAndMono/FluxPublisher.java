package com.example.LearnWebFluxAndMono;

import java.time.Duration;
import java.util.function.Function;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.example.LearnWebFluxAndMono.services.FluxPublisherService;

import reactor.core.publisher.Flux;

@SpringBootTest
public class FluxPublisher
{
	@Autowired
	private FluxPublisherService fluxPublisherService ;
	
	@Test
	public void fluxTestMethod() throws InterruptedException
	{
//		Flux<Integer> fluxPublisher = Flux.just(1,2,3,4,5,6,7,8,9,10,11,12,13,14,15) ;
//		
//		fluxPublisher.subscribe(e->System.out.println(e+" : "+e*e)) ;
//
//		
//		fluxPublisher.subscribe(new Subscriber<Object>() {
//
//			@Override
//			public void onSubscribe(Subscription s) {
//				System.out.println("Connetion Successfully Establish");
//				s.request(4);
//				
//			}
//
//			@Override
//			public void onNext(Object t) {
//				System.out.println("Data : "+t);
//				
//			}
//
//			@Override
//			public void onError(Throwable t) {
//				System.err.println("Somthing Went Wrong...");
//				
//			}
//			
//
//			@Override
//			public void onComplete() {
//				System.out.println("Data Sending Successfully Completed");
//				
//			}
//		});
		
		
//		Flux Operators
		
		Flux<String> names =  fluxPublisherService.getFlux() ;
//		names.subscribe(System.out::println ) ;
		
		
		//Map Method
		Flux<String> upperCaseName = names.map(String::toUpperCase) ;
//		upperCaseName.subscribe(System.out::println) ;
		
		//Filter
		
		Flux<String> filteredName = names.filter(e->e.length()>=6) ;
//		filteredName.subscribe(System.out::println) ;

		//Testing 
//		StepVerifier.create(filteredName).expectNextCount(3).verifyComplete() ;
		
//		With Map
		Flux<Flux<String>> mapFlux = names.map(e->Flux.just(e)) ;

		//With FlatMap
		Flux<String> flatMapFlux = names.flatMap(e->Flux.just(e)).delayElements(Duration.ofSeconds(1)).log() ;
//		flatMapFlux.subscribe(System.out::println) ;
		
		//Transform Method with our Fuctional implementation 
		
		Function<Flux<String>, Flux<String>> functionImplemetation = (flux) ->{
			return flux.map(String::toUpperCase) ;
		};
		 
		Flux<String> tranformedFlux =  names.transform(functionImplemetation) ;
//		tranformedFlux.subscribe(System.out::println) ;
		
		
		//Empty flux with DefaultEmptyFlux
		Flux<Object> emptyFlux = Flux.empty().defaultIfEmpty("Data Not Present...").log();
//		emptyFlux.subscribe(System.out::println) ;
		
		//Range Method
		Flux<Integer> numbers = Flux.range(1, 10).log() ;
//		numbers.subscribe(System.out::println) ;
		
		//Take Method
//		numbers.take(10).subscribe(System.out::println) ;
		
		//Interval Method
//		Flux.interval(Duration.ofSeconds(1)).take(6).log().subscribe(System.out::println) ;
//		
//		Thread.sleep(10000);
		
		
		//Side Effect Methods
		
		//doOnNext Method
//		names.doOnNext(data->System.out.println("Data Emitted : "+data)).subscribe(System.out::println);
		
		//doOnComplete Method
//		names.doOnComplete(()->{System.out.println("Data Emiting Completed...");}).subscribe(System.out::println);
		
		//doOnSubscribe Method
//		names.doOnSubscribe((d)->{System.out.println("Successfully Subscribe to Publisher...");}).subscribe(System.out::println);

		//doOnError Method
//		Flux<String> errorFlux = Flux.error(new RuntimeException("Somthng Went Wrong")) ;
//		errorFlux.doOnSubscribe((d)->{System.out.println("While Emiting Somthing gone Wrong ...");}).subscribe(System.out::println);		
		
		Flux<Integer> nums = Flux.just(1,2,3,4,4,5,6,6,7,7,8,8,9,9).delayElements(Duration.ofSeconds(1)) ;
		
		System.out.println(Thread.currentThread().getName());

		nums.subscribe((data)->{
			System.out.println(Thread.currentThread().getName());
			System.out.println(data);
		});
		
		System.out.println(Thread.currentThread().getName());

		
	}

}
