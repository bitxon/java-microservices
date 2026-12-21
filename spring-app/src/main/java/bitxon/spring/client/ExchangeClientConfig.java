package bitxon.spring.client;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.http.client.ClientHttpRequestFactoryBuilder;
import org.springframework.boot.http.client.HttpComponentsClientHttpRequestFactoryBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.support.RestClientAdapter;
import org.springframework.web.service.invoker.HttpServiceProxyFactory;

@Configuration
public class ExchangeClientConfig {

    // Spring Boot has no property for the pool size, timeouts are configured via 'spring.http.clients'
    @Bean
    public HttpComponentsClientHttpRequestFactoryBuilder requestFactoryBuilder(@Value("${http.exchange-client.max-connections}") int maxConnections) {
        return ClientHttpRequestFactoryBuilder.httpComponents()
            .withConnectionManagerCustomizer(connectionManager -> connectionManager
                .setMaxConnTotal(maxConnections)
                .setMaxConnPerRoute(maxConnections));
    }

    @Bean
    public ExchangeClient exchangeClient(@Value("${http.exchange-client.url}") String url,
                                         RestClient.Builder restClientBuilder) {
        var restClient = restClientBuilder.baseUrl(url).build();
        var factory = HttpServiceProxyFactory.builderFor(RestClientAdapter.create(restClient)).build();
        return factory.createClient(ExchangeClient.class);
    }
}
