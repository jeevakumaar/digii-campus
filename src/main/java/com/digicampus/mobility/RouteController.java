
package com.digicampus.mobility;

import java.util.List;
import java.util.Optional;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/routes")
@CrossOrigin(origins = "*")
public class RouteController {

    private final RouteRepository routeRepository;

    public RouteController(RouteRepository routeRepository) {
        this.routeRepository = routeRepository;
    }

    // Get all routes
    @GetMapping
    public List<Route> getAllRoutes() {
        return routeRepository.findAll();
    }

    // Get route by ID
    @GetMapping("/{id}")
    public ResponseEntity<Route> getRouteById(@PathVariable Long id) {
        Optional<Route> route = routeRepository.findById(id);

        return route.map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    // Add a new route
    @PostMapping
    public ResponseEntity<Route> createRoute(@RequestBody Route route) {
        route.setId(null);

        Route savedRoute = routeRepository.save(route);

        return ResponseEntity.status(HttpStatus.CREATED).body(savedRoute);
    }

    // Update an existing route
    @PutMapping("/{id}")
    public ResponseEntity<Route> updateRoute(
            @PathVariable Long id,
            @RequestBody Route updatedRoute) {

        Optional<Route> optionalRoute = routeRepository.findById(id);

        if (optionalRoute.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        Route existingRoute = optionalRoute.get();

        existingRoute.setRouteNumber(updatedRoute.getRouteNumber());
        existingRoute.setRouteName(updatedRoute.getRouteName());
        existingRoute.setStartPoint(updatedRoute.getStartPoint());
        existingRoute.setDestination(updatedRoute.getDestination());
        existingRoute.setDistance(updatedRoute.getDistance());
        existingRoute.setDepartureTime(updatedRoute.getDepartureTime());
        existingRoute.setStatus(updatedRoute.getStatus());

        Route savedRoute = routeRepository.save(existingRoute);

        return ResponseEntity.ok(savedRoute);
    }

    // Delete a route
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteRoute(@PathVariable Long id) {

        if (!routeRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }

        routeRepository.deleteById(id);

        return ResponseEntity.noContent().build();
    }
}
