package com.example.demo;

import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/dinosaurs")
public class DinosaurController {

    @GetMapping
    public List<Dinosaur> getDinosaurs() {
        return List.of(
            new Dinosaur("trex", "Tyrannosaurus Rex", "trex.glb",
                "Carnivore - Meat", "Forests and floodplains", "Late Cretaceous",
                "Approximately 12 metres", "Large skull, powerful jaws and sharp teeth"),
            new Dinosaur("triceratops", "Triceratops", "triceratops.glb",
                "Herbivore - Plants", "Woodlands and open areas", "Late Cretaceous",
                "Approximately 9 metres", "Three facial horns and a large neck frill"),
            new Dinosaur("stegosaurus", "Stegosaurus", "stegosaurus.glb",
                "Herbivore - Plants", "Forests and open woodlands", "Late Jurassic",
                "Approximately 9 metres", "Large plates along its back and a spiked tail"),
            new Dinosaur("parasaurolophus", "Parasaurolophus", "parasaurolophus.glb",
                "Herbivore - Plants", "Woodlands and floodplains", "Late Cretaceous",
                "Approximately 10 metres", "Long curved crest on its head"),
            new Dinosaur("velociraptor", "Velociraptor", "velociraptor.glb",
                "Carnivore - Meat", "Dry and semi-arid environments", "Late Cretaceous",
                "Approximately 2 metres", "Sharp curved claw on each hind foot"),
            new Dinosaur("ankylosaurus", "Ankylosaurus", "ankylosaurus.glb",
                "Herbivore - Plants", "Forests and floodplains", "Late Cretaceous",
                "Approximately 6 to 8 metres", "Armoured body and a heavy tail club")
        );
    }
}
