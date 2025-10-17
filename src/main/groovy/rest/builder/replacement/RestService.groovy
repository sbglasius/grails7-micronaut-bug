package rest.builder.replacement

import io.micronaut.http.HttpRequest
import io.micronaut.http.client.HttpClient
import io.micronaut.http.client.annotation.Client
import io.micronaut.http.uri.UriBuilder
import jakarta.inject.Inject
import jakarta.inject.Singleton

@Singleton
class RestService {

    @Inject
    @Client('${client.base-url}')
    HttpClient httpClient

    def serviceMethod() {
        def get = HttpRequest.GET(UriBuilder.of("/echo/get").build())
        def httpResponse = httpClient.toBlocking().exchange(get, String)
        return httpResponse.body()
    }
    
}
