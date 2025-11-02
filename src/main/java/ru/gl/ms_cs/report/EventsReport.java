package ru.gl.ms_cs.report;

import org.springframework.stereotype.Component;
import ru.gl.ms_cs.repository.ConfigRep;
import ru.gl.ms_cs.repository.EventRep;

@Component
public class EventsReport {

    private final EventRep eventRep;
    private final ConfigRep configRep;

    public EventsReport(EventRep eventRep, ConfigRep configRep) {
        this.eventRep = eventRep;
        this.configRep = configRep;
    }
}
