package art.liminis.web

import java.net.URI
import org.springframework.context.annotation.Configuration
import org.springframework.http.HttpRequest
import org.springframework.http.ProblemDetail
import org.springframework.web.ErrorResponse
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer

/**
 * Sets each Problem Details' `instance` to the request's path, as the API contracts in api/ describe it, in every app that
 * uses core. Spring Framework filled it in itself until 7.1.
 */
@Configuration(proxyBeanMethods = false)
class ProblemInstance : WebMvcConfigurer {

    override fun addErrorResponseInterceptors(interceptors: MutableList<ErrorResponse.Interceptor>) {
        interceptors.add(object : ErrorResponse.Interceptor {
            override fun handleError(detail: ProblemDetail, errorResponse: ErrorResponse?) {}

            override fun handleError(detail: ProblemDetail, errorResponse: ErrorResponse?, request: HttpRequest) {
                if (detail.instance == null) detail.instance = URI.create(request.uri.rawPath)
            }
        })
    }
}
