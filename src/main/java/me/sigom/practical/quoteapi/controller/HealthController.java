package me.sigom.practical.quoteapi.controller;

import org.springframework.beans.factory.annotation.Value;
import lombok.extern.slf4j.Slf4j;
import me.sigom.practical.quoteapi.service.QuoteService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping(value = "/q")
@Slf4j
public class HealthController {

    @Value("${health.max.records}")
    private Integer maxRecords;

    @Value("${health.min.records}")
    private Integer minRecords;

    @Value("${health.manifest}")
    private String manifest;

    private final QuoteService apiFacade;

    public HealthController(QuoteService apiFacade) {
        this.apiFacade = apiFacade;
    }

    @GetMapping("/alive")
    public ResponseEntity<String> checkAlive() {
        log.info("Checking if quote is alive");
        if (apiFacade.findAll().size() < minRecords) {
            log.warn("Quote is not alive, less than " + minRecords + " quotes found");
            return new ResponseEntity<>("Not alive!", HttpStatus.INTERNAL_SERVER_ERROR);
        }
        return new ResponseEntity<>("Alive!", HttpStatus.OK);
    }
    @GetMapping("/ready")
    public ResponseEntity<String> checkReady() {
        log.info("Checking if quote is ready");
        if (apiFacade.findAll().size() >= maxRecords) {
            return new ResponseEntity<>("Ready!", HttpStatus.OK);
        }else {
            log.warn("Quote is not ready, need minimun " + maxRecords + " quotes");
            return new ResponseEntity<>("Not ready !", HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/start")
    public ResponseEntity<String> checkStart() {
        log.info("Checking quote start up " + manifest);
        return new ResponseEntity<>("Started! " + manifest, HttpStatus.OK);
    }

}    