package ma.ens.tp16monitoring.config;

import jakarta.annotation.PostConstruct;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Configuration;

@Configuration
public class LoggingConfig {

    private static final Logger logger = LoggerFactory.getLogger(LoggingConfig.class);

    @PostConstruct
    public void init() {
        logger.info("========================================");
        logger.info("  TP16 Monitoring - Application demarree");
        logger.info("  Actuator   : http://localhost:8080/actuator");
        logger.info("  Prometheus : http://localhost:8080/actuator/prometheus");
        logger.info("========================================");
    }
}
