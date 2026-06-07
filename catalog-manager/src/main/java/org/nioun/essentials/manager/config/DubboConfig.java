package org.nioun.essentials.manager.config;
import org.apache.dubbo.config.ApplicationConfig;
import org.apache.dubbo.config.ConsumerConfig;
import org.apache.dubbo.config.ProtocolConfig;
import org.apache.dubbo.config.ProviderConfig;
import org.apache.dubbo.config.RegistryConfig;
import org.apache.dubbo.config.spring.context.annotation.EnableDubbo;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
@Configuration
@EnableDubbo(scanBasePackages = "org.nioun.essentials.manager.dubbo")
public class DubboConfig {
    @Bean
    public ApplicationConfig applicationConfig() {
        final ApplicationConfig applicationConfig = new ApplicationConfig();
        applicationConfig.setName("echo-annotation");
        return applicationConfig;
    }
    @Bean
    public RegistryConfig registryConfig() {
        final RegistryConfig registryConfig = new RegistryConfig();
        registryConfig.setProtocol("zookeeper");
        registryConfig.setAddress("127.0.0.1:2181");
        return registryConfig;
    }
    @Bean
    public ProviderConfig providerConfig() {
        return new ProviderConfig();
    }
    @Bean
    public ProtocolConfig protocolConfig() {
        final ProtocolConfig protocolConfig = new ProtocolConfig();
        protocolConfig.setName("dubbo");
        protocolConfig.setPort(20880);
        protocolConfig.setAccesslog("dubbo-access.log");
        return protocolConfig;
    }
    @Bean
    public ConsumerConfig consumerConfig() {
        return new ConsumerConfig();
    }
}
