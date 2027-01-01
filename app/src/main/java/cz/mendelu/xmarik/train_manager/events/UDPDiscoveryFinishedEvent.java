package cz.mendelu.xmarik.train_manager.events;

import java.util.ArrayList;

public class UDPDiscoveryFinishedEvent {
    public boolean success;
    public String error;

    public UDPDiscoveryFinishedEvent() {
        this.success = true;
        this.error = "";
    }

    public UDPDiscoveryFinishedEvent(String error) {
        this.success = false;
        this.error = error;
    }
}
