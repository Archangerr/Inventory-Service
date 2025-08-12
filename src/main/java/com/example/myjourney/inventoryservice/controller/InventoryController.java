package com.example.myjourney.inventoryservice.controller;


import com.example.myjourney.inventoryservice.response.EventInventoryResponse;
import com.example.myjourney.inventoryservice.response.VenueInventoryResponse;
import com.example.myjourney.inventoryservice.service.InventoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1")
public class InventoryController {

    private InventoryService inventoryService;

    @Autowired
    public InventoryController(InventoryService inventoryService) {
        this.inventoryService = inventoryService;
    }

    @GetMapping("/inventory/events")
    public @ResponseBody List<EventInventoryResponse> InventoryGetAllEvents(){
        return inventoryService.getAllEvents();
    }

    @GetMapping("/inventory/venue/{venueId}")
    public @ResponseBody VenueInventoryResponse InventoryByVenueId(@PathVariable("venueId") String venueId){
        return inventoryService.getVenue(venueId);
    }

}
