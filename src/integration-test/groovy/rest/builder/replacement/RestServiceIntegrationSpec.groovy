package rest.builder.replacement

import grails.testing.mixin.integration.Integration
import jakarta.inject.Inject
import org.springframework.beans.factory.annotation.Autowired
import spock.lang.Specification

@Integration
class RestServiceIntegrationSpec extends Specification {

    RestService restService

    void "service has an injected httpClient"() {
        expect:
        restService.httpClient
    }
}
