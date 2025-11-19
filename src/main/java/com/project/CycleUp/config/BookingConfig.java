package com.project.CycleUp.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Component
@ConfigurationProperties(prefix = "app.booking")

public class BookingConfig {
    private String statusOpen = "OPEN";
    private String statusAccepted = "ACCEPTED";
    private String statusCollected = "COLLECTED";

    public String getStatusOpen() { return statusOpen; }
    public void setStatusOpen(String statusOpen) { this.statusOpen = statusOpen; }

    public String getStatusAccepted() { return statusAccepted; }
    public void setStatusAccepted(String statusAccepted) { this.statusAccepted = statusAccepted; }

    public String getStatusCollected() { return statusCollected; }
    public void setStatusCollected(String statusCollected) { this.statusCollected = statusCollected; }
}
