package iuh.fit.se.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import iuh.fit.se.dto.BillRequestDto;
import lombok.extern.slf4j.Slf4j;
import reactor.core.publisher.Mono;

@RestController
@Slf4j
@RequestMapping("/paymentNotification")
public class WebHookController {
	@PostMapping
	public Mono<Void> billResponse(@RequestBody BillRequestDto dto) {
//		log.debug(dto.toString());
		return Mono.just(dto)
				.doOnNext(bill -> log.debug(bill.toString()))
				.doOnError(error -> log.error("Error processing webhook: {}", error.getMessage()))
                .then();
	}
}
