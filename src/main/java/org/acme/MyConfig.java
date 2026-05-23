package org.acme;

import jakarta.inject.Singleton;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.apache.camel.language.bean.Bean;
import org.eclipse.microprofile.config.inject.ConfigProperty;

@Getter
@Setter
@NoArgsConstructor
@Singleton
public class MyConfig {

    @ConfigProperty(name="vault.token")
    String token;

    @ConfigProperty(name="vault.url")
    String url;
}
