package com.example.commondto.event;

import lombok.Data;

import java.util.Date;
import java.util.UUID;

/*
    * This is the base event class which will be extended by all the events
 */
public interface Event {
     UUID getEventId(); // returns the event id
     Date getEventDate(); // returns the event date
}
