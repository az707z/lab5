package com.example.event.EventController;

import com.example.event.Api.ApiResponse;
import com.example.event.Event.Event;
import org.springframework.web.bind.annotation.*;

import java.util.AbstractList;
import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/event")
public class EventController {

    ArrayList<Event> events = new ArrayList<>();

    @GetMapping("/get")
    public AbstractList<Event> getEvent() {
        return events;
    }

    @PostMapping("/add")
    public ApiResponse addEvent(@RequestBody Event event) {
        events.add(event);
        return new ApiResponse ("The event added successfully.");
    }

    @PutMapping("/update/{index}")
    public ApiResponse updateEvent(@PathVariable int index, @RequestBody Event event) {
        events.set(index, event);
        return new ApiResponse("The event updated successfully.");
    }


    @DeleteMapping("/delete/{index}")
    public ApiResponse deleteEvent(@PathVariable int index) {
        events.remove(index);
        return new ApiResponse("The event deleted successfully.");
    }

    @PutMapping("/change/{index}/{capacity}")
    public ApiResponse updateCapacity(@PathVariable int index, @PathVariable int capacity) {

        events.get(index).setCapacity(capacity);

        return new ApiResponse("The capacity changed successfully.");
    }

    @GetMapping("/search/{id}")
    public Event searchEvent(@PathVariable String id) {

        for (Event event : events) {
            if (event.getId().equals(id)) {
                return event;
            }
        }

        return null;
    }
}
