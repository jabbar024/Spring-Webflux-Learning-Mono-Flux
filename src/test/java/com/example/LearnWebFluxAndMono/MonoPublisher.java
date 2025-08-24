package com.example.LearnWebFluxAndMono;

import java.util.Arrays;
import java.util.List;

import org.assertj.core.groups.Tuple;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.util.function.Tuple2;

public class MonoPublisher 
{
	public void monoTestMethod()
	{
		Mono<List<String>> monoPublisher = Mono.just(Arrays.asList("Jabbar", "Yusuf", "Shaikh")).log() ;
		
//		monoPublisher.subscribe(l->l.stream().map(String::toUpperCase).forEach(System.out::println)) ;
		
		
		
//		monoPublisher.subscribe(new Subscriber() {
//
//			@Override
//			public void onSubscribe(Subscription s) {
//				System.out.println("Subscription Done Successfully / Connection get Establish Between Publisher and Subscriber.... ");
//				s.request(1) ;
//			}
//
//			@Override
//			public void onNext(Object t) {
//				System.out.println("Data : "+t);
//			}
//
//			@Override
//			public void onError(Throwable t) {
//				System.out.println("Something Went Wrong......");
//				
//			}
//
//			@Override
//			public void onComplete() {
//				System.out.println("Data Recived Successfully....");
//			}
//		});
		
		
		//Error Method To create Error Mono
		
		Mono<List<String>> monoPublisher2 = Mono.error(new Throwable()) ;
//		monoPublisher2.subscribe() ;
		
		//then() Method 
		
		Mono<List<String>> monoPublisher3 = Mono.just(Arrays.asList("Jabbar", "Yusuf", "Shaikh")).log().then(monoPublisher) ;
//		monoPublisher3.subscribe(l->l.stream().map(String::toUpperCase).forEach(System.out::println)) ;
		
		//thenReturn() Method
		Mono<String> monoPublisher4 = Mono.just(Arrays.asList("Jabbar", "Yusuf", "Shaikh")).log().thenReturn("ABCD") ;
//		monoPublisher4.subscribe(System.out::println) ;
  
		Mono<String> monoPublisher5 = Mono.just("Jabbar") ;
		
		Mono<Tuple2<String, String>> zipMono = Mono.zip(monoPublisher4, monoPublisher5) ;
		
//		zipMono.subscribe((data)->{System.out.println(data.getT1()); System.out.println(data.getT2());}) ;
		
		Mono<Tuple2<String, String>> zipWithMono =  monoPublisher4.zipWith(monoPublisher5) ;
		
//		zipWithMono.subscribe(System.out::println) ;
		
		Mono<String> monoPublisher6 = Mono.just("Hi My Name is Jabbar") ;
		
		
//		System.out.println("__________________________Map Method___________________________");
		//Using Map
		Mono<Mono<String[]>> mapMono =  monoPublisher6.map(e->Mono.just(e.split(" ")).log()) ;
//		mapMono.subscribe(innerMono -> innerMono.subscribe(e->System.out.println(Arrays.toString(e)))) ;
		
//		System.out.println("__________________________flatMap Method___________________________");

		//Using Flat Map 
		Mono<String[]> flatMapMono = monoPublisher6.flatMap(e->Mono.just(e.split(" ")).log()) ;
//		flatMapMono.subscribe(e->System.out.println(Arrays.toString(e))) ;
		
//		mapMono.subscribe(e->Arrays.stream(e).forEach(t->System.out.println(t))) ; 
		
//		System.out.println("__________________________flatMapMany Method___________________________");

		//Using flatMapMany
		Flux<String> flux = monoPublisher6.flatMapMany(str->Flux.just(str.split(" ")).log()) ;
//		flux.subscribe(System.out::println);
		
		Mono<String[]> monoPublisher7 = Mono.just(new String[]{"Jabbar", "Yusuf", "Shaikh"}) ;
		
		//Map 
		 Mono<Mono<List<String>>> mapMono2 =  monoPublisher7.map((e)->{ return Mono.just(Arrays.stream(e).map(t->t.toUpperCase()).toList());}) ;
//		 mapMono2.subscribe(m->m.subscribe(l->l.forEach(System.out::println)));
		 
		 //FlatMap 
		 
		 Mono<List<String>> flatMapMono2 = monoPublisher7.flatMap((arr)->{return Mono.just(Arrays.stream(arr).map(t->t.toUpperCase()).toList());}) ;
//		 flatMapMono2.subscribe(l->l.forEach(System.out::println));
		 
		 //FlatMapMany
		  
		 Flux<String> flux2 =  monoPublisher7.flatMapMany((arr)->{return Flux.fromStream(Arrays.stream(arr).map(el-> el.toUpperCase())).log();}) ;
		 
//		 flux2.subscribe(System.out::println) ;
		 
		 //concatWith Method
		 
		 Mono<Integer> publisher1 = Mono.just(1000) ;
		 Flux<Integer> publisher2 = Flux.just(1,2,3,4,5,6) ;
		 Flux<Integer> concatPublisher = publisher1.concatWith(publisher2).log() ;
		 
		 concatPublisher.subscribe(System.out::println) ;
		 
		
	}

}
