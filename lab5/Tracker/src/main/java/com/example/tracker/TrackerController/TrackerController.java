package com.example.tracker.TrackerController;

import com.example.tracker.Api.ApiResponse;
import com.example.tracker.Tracker.Tracker;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/tracker")
public class TrackerController {

    ArrayList<Tracker> trackers = new ArrayList();


    @GetMapping("/get")
    public ArrayList<Tracker> getTracker(){
        return trackers;
    }


    @PostMapping("/add")
    public ApiResponse addTracker(@RequestBody Tracker tracker){
        trackers.add(tracker);
        return new ApiResponse("The track added successfully.");
    }

    @PutMapping("/update/{index}")
    public ApiResponse updateTracker(@PathVariable int index , @RequestBody Tracker tracker){
        trackers.set(index , tracker);
        return new ApiResponse("The tracker updated successfully.");
    }

    @DeleteMapping("/delete/{index}")
    public ApiResponse deleteTracker(@PathVariable int index){
        trackers.remove(index);
        return new ApiResponse("The trucker deleted successfully.");
    }

    @GetMapping("/get/{title}")
    public Tracker serechTracker(@PathVariable String title){
        for(Tracker tracker:trackers){
            if(tracker.getTitle().equalsIgnoreCase(title)){
                return tracker;
            }
        }
        return null;
    }

    @PutMapping("/change/{index}")
    public ApiResponse changeStatus(@PathVariable int index){
        if(trackers.get(index).isStatus()==false) {
            trackers.get(index).setStatus(true);
        }
        else{
            trackers.get(index).setStatus(false);
        }
        return new ApiResponse("Task changed successfully.");
    }

    @GetMapping("/search/{companyName}")
    public ArrayList<Tracker> searchCompanyName(
            @PathVariable String companyName) {
        ArrayList<Tracker> result = new ArrayList<>();

        for (Tracker tracker : trackers) {

            if (tracker.getCompanyName().equalsIgnoreCase(companyName)) {
                result.add(tracker);
            }
        }

        return result;
    }

}
