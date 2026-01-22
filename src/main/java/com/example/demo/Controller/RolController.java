package com.example.demo.Controller;

import com.example.demo.Entity.Rol;
import com.example.demo.Repository.RolRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/roles")
public class RolController {

    @Autowired
    private RolRepository repo;

    @GetMapping
    public List<Rol> listar() {
        return repo.findAll();
    }

    @PostMapping
    public Rol crear(@RequestBody Rol rol) {
        return repo.save(rol);
    }
}
