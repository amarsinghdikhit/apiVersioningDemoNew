//import org.springframework.context.annotation.Configuration;
//import org.springframework.context.annotation.Bean;
//import org.springframework.web.accept.ApiVersionStrategy;
//import org.springframework.web.servlet.mvc.method.annotation.RequestMappingHandlerMapping;
//import org.springframework.web.accept.HeaderApiVersionStrategy;
//import org.springframework.web.accept.QueryParamApiVersionStrategy;
//import org.springframework.web.accept.PathApiVersionStrategy;
//
//import java.util.List;
//
//@Configuration
//public class ApiVersioningConfig {
//
//    @Bean
//    public RequestMappingHandlerMapping requestMappingHandlerMapping() {
//        RequestMappingHandlerMapping mapping = new RequestMappingHandlerMapping();
//        mapping.setApiVersionStrategy(apiVersionStrategy());
//        return mapping;
//    }
//
//    @Bean
//    public ApiVersionStrategy apiVersionStrategy() {
//
//        return ApiVersionStrategy.of(
//                List.of(
//                        new HeaderApiVersionStrategy("X-API-VERSION"),
//                        new QueryParamApiVersionStrategy("version"),
//                        new PathApiVersionStrategy("v")
//                )
//        );
//    }
//}