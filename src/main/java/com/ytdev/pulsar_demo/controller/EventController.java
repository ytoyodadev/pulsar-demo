package com.ytdev.pulsar_demo.controller;

import com.ytdev.pulsar_demo.producer.EventPublisher;
import org.apache.pulsar.client.api.PulsarClientException;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/producer")
public class EventController {

    private EventPublisher publisher;

    public EventController(EventPublisher publisher) {
        this.publisher = publisher;
    }
    @GetMapping("/text/{msg}")
    public String sendTextEvent(@PathVariable String msg) throws PulsarClientException {
        publisher.publishPlainMessage((msg));
        return "Message published!";
    }
}
