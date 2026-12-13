@Configuration
public class ClientConfig {

    @Bean
    public RestClient seriesClient(RestClient.Builder builder,
                                   @Value("${servicios.series.url}") String url) {
        return builder.baseUrl(url).build();
    }
}