package com.example.LearnWebFluxAndMono.services;

import org.springframework.stereotype.Service;

import reactor.core.publisher.Flux;

@Service
public class FluxPublisherService 
{
	public void fluxTestingService()
	{
		System.out.println("Flux Testing service");
	}
	
	public Flux<String> getFlux()
	{
		return Flux.just("Jabbar", "Naresh", "Aditya", "Ketan", "Bhausaheb", "Wasim") ;
	}
	
	

}
