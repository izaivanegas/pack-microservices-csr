package com.minutes.microservices.limits_service.configuration;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.stereotype.Component;

@Component
@RefreshScope
@ConfigurationProperties(prefix = "limits-service")
public class Configuration {
     private int minimum;
     private int maximum;



      public int getMinimum() {
         return minimum;
     }
     public void setMinimum(int minimum) {
         this.minimum = minimum;
     }
     public int getMaximum() {
         return maximum;
     }
     public void setMaximum(int maximum) {
         this.maximum = maximum;
     }

     
}
