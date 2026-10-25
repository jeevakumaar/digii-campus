package com.digicampus.mobility;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/transports")
@CrossOrigin(origins = "*")
public class TransportController {

private final TransportRepository transportRepository;

public TransportController(TransportRepository transportRepository) {
    this.transportRepository = transportRepository;
}

@GetMapping
public List<Transport> getAllTransports() {
    return transportRepository.findAll();
}

@PostMapping
@ResponseStatus(HttpStatus.CREATED)
public Transport addTransport(@RequestBody Transport transport) {
    return transportRepository.save(transport);
}

@DeleteMapping("/{id}")
public void deleteTransport(@PathVariable Long id) {
    transportRepository.deleteById(id);
}
@PutMapping("/{id}")
public Transport updateTransport(
        @PathVariable Long id,
        @RequestBody Transport updatedTransport) {

    Transport transport = transportRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Vehicle not found"));

    transport.setVehicleNumber(updatedTransport.getVehicleNumber());
    transport.setVehicleType(updatedTransport.getVehicleType());
    transport.setCapacity(updatedTransport.getCapacity());
    transport.setDriverName(updatedTransport.getDriverName());
    transport.setStatus(updatedTransport.getStatus());

    return transportRepository.save(transport);
}
}
