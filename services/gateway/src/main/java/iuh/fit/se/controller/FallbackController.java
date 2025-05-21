package iuh.fit.se.controller;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/fallback")
public class FallbackController {
    
    @GetMapping("/product")
    @ResponseStatus(HttpStatus.TOO_MANY_REQUESTS)
    public String productFallback() {
        return "Product service rate limit exceeded. Please try again later.";
    }
    
    // Add other fallback methods as needed
}