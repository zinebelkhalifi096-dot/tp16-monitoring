package ma.ens.tp16monitoring.controller;

import ma.ens.tp16monitoring.service.DemoService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DemoController {

    private final DemoService service;

    public DemoController(DemoService service) {
        this.service = service;
    }

    @GetMapping("/process")
    public String process() {
        return service.processData();
    }

    @GetMapping("/health-custom")
    public String healthCustom() {
        return "Application operationnelle";
    }

    @GetMapping("/slow")
    public String slowEndpoint() throws InterruptedException {
        Thread.sleep(2000);
        return "Reponse lente recue";
    }
}
