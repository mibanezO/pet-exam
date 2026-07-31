package com.example.petexam.client;

import lombok.extern.slf4j.Slf4j;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import retrofit2.Retrofit;
import retrofit2.converter.jackson.JacksonConverterFactory;

@Slf4j
@Configuration
public class PetStoreConfig {

    @Bean("headerInterceptor")
    public Interceptor headerInterceptor(@Value("${pet-store.secret-key}") String secretKey) {
        return chain -> {
            Request original = chain.request();
            Request request = original.newBuilder()
                    .headers(original.headers())
                    .header("api_key", secretKey)
                    .method(original.method(), original.body())
                    .build();
            return chain.proceed(request);
        };
    }

    @Bean(name = "petStoreClient")
    public PetStoreClient petStoreClient(
            Interceptor headerInterceptor,
            @Value("${pet-store.base-url}") String baseUrl
    ) {
        log.info("Pet base url {}", baseUrl);
        OkHttpClient client = new OkHttpClient.Builder()
                .addInterceptor(headerInterceptor)
                .build();
        Retrofit retrofit = new Retrofit.Builder()
                .baseUrl(baseUrl)
                .client(client)
                .addConverterFactory(JacksonConverterFactory.create())
                .build();
        return retrofit.create(PetStoreClient.class);
    }

}
