package com.ragini.fleetmanagement.controller;

import com.ragini.fleetmanagement.entity.Dispatch;
import com.ragini.fleetmanagement.service.DispatchService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;



@RestController
@RequestMapping("/dispatch")
public class DispatchController {

    @Autowired
    private DispatchService service;

    @PostMapping
    public Dispatch createDispatch(@RequestBody Dispatch dispatch) {
        return service.createDispatch(dispatch);
    }

    @GetMapping
    public List<Dispatch> getAll() {
        return service.getAllDispatches();
    }

    // 🔥 NEW AUTO DISPATCH
    @PostMapping("/auto/{vehicleId}")
    public Dispatch autoDispatch(@PathVariable Long vehicleId) {
        return service.autoDispatch(vehicleId);
    }
}