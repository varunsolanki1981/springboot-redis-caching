https://docs.spring.io/spring-data/redis/reference/redis/redis-repositories/usage.html

It provides the abstractions of the Spring Data platform to Redis — the popular in-memory data structure store.

Redis is driven by a keystore-based data structure to persist data and can be used as a database, cache, message broker, etc.

1) Enable Redis cache and create connection factory of LettuceConnectionFactory- RedisConfiguration.java

	@Configuration
	@EnableRedisRepositories(value = "com.redis.cache.repositories")
	
2) Create RedisCache

	@RedisHash("cacheData") on entity class
	public class Person {
	
	  	@Id
	    private String key; // can be product, can be category etc etc..In our case it is allProducts in product controller
	
	    @Indexed
	    private String value; // Objects stored in JSON
	}
	
Note that it has a @RedisHash annotation on its type and a property named id that is annotated with org.springframework.data.annotation.Id. Those two items are responsible for creating the actual key used to persist the hash.

To create new cache (allProducts)

		List<Product> productList = productService.findAll();
        String productsAsJsonString = objectMapper.writeValueAsString(productList);
        CacheData cacheData = new CacheData("allProducts", productsAsJsonString);

        cacheDataRepository.save(cacheData);
        
Generates a new id if the current value is null or reuses an already set id value and stores properties of type CacheData 
inside the Redis Hash with a key that has a pattern of keyspace:id — in this case, 
it might be cacheData:allProducts.

The @Accessors(chain = true) annotation, part of Lombok. The primary benefit of @Accessors(chain = true) is to allow you to chain multiple setter calls together.
// Example usage:
    Person person = new Person()
            .setName("Alice")
            .setAge(30);
			
The @Accessors(fluent = true) annotation, part of Lombok. The primary benefit of @Accessors(fluent = true) gives us accessors that don’t have a get or set prefix.
// Example usage:
	Account account = new Account()
	account.name("Fluent Account");
    account.balance(BigDecimal.TEN);


