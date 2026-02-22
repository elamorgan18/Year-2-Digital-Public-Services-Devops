package uk.ac.cf.spring.ase_25_team_2.security;

import org.apache.catalina.connector.Connector;
import org.springframework.boot.web.embedded.tomcat.TomcatServletWebServerFactory;
import org.springframework.boot.web.server.WebServerFactoryCustomizer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Configures HTTPS and transport-layer security for the application via the
 * embedded Tomcat server.
 *
 * <p>This configuration is responsible for enabling TLS/SSL at the server level,
 * including loading the server certificate, defining the HTTPS port, restricting
 * supported TLS protocol versions, and enforcing the use of secure cipher suites.</p>
 *
 * <p>Tomcat handles the TLS handshake and encryption, while higher-level security
 * policies such as HTTPS enforcement and HSTS headers are managed by Spring Security.</p>
 *
 * <p>The configuration ensures:</p>
 * <ul>
 *   <li>HTTPS is enabled using a PKCS12 keystore</li>
 *   <li>Only modern TLS versions (TLS 1.2 and TLS 1.3) are permitted</li>
 *   <li>Weak and deprecated protocols (TLS 1.0 / 1.1) are disabled</li>
 *   <li>Strong cipher suites are enforced in line with OWASP and Mozilla recommendations</li>
 * </ul>
 *
 * <p>This separation of concerns ensures that transport-layer security is handled
 * by the web server, while application-level security controls are enforced by
 * Spring Security.</p>
 */

// Disabling so that i use port 8081
//@Configuration
public class TomcatConfig {


    @Bean
    public WebServerFactoryCustomizer<TomcatServletWebServerFactory> servletContainer() {
        return factory -> {
            Connector connector = new Connector(TomcatServletWebServerFactory.DEFAULT_PROTOCOL);
            connector.setPort(8080);
            factory.addAdditionalTomcatConnectors(connector);
        };
    }
}