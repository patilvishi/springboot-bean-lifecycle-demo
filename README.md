
## Bean Lifecycle
	**Repo:** `springboot-bean-lifecycle`


# Spring Bean Lifecycle

## Overview
	Understand how Spring manages bean creation, initialization, and destruction.

## Project Structure

	src/main/java/com/example/lifecycle
├── LifecycleApplication.java
└── service/LifecycleService.java


## Key Concepts
	
	- `@PostConstruct` & `@PreDestroy`
	- `InitializingBean` & `DisposableBean`
	- Custom init/destroy methods in `@Bean`

## Run Locally
	
	mvn spring-boot:run

## Test
	
	GET http://localhost:8080/lifecycle