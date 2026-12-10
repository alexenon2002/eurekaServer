package ru.shim.eurekaServer;

import com.netflix.appinfo.InstanceInfo;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cloud.netflix.eureka.server.event.EurekaInstanceRegisteredEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class InstanceRegistrationListener {

    @EventListener
    public void onInstanceRegistered(EurekaInstanceRegisteredEvent event) {
        InstanceInfo info = event.getInstanceInfo();
        log.info("Зарегистрирован инстанс: {} ({}:{}), репликация: {}",
                info.getAppName(),
                info.getHostName(),
                info.getPort(),
                event.isReplication());
    }
}
