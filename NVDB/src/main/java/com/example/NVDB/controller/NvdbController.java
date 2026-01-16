package com.example.NVDB.controller;

import org.openapitools.client.model.Enhet;
import org.openapitools.client.model.Vegobjekttype;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.example.NVDB.services.NvdbDatakatalogService;

import java.util.List;

@RestController
@RequestMapping("/api/nvdb")
public class NvdbController {
    private final NvdbDatakatalogService service;

    public NvdbController(NvdbDatakatalogService service) {
        this.service = service;
    }

    @GetMapping("/vegobjekttyper")
    public List<Vegobjekttype> getVegobjekttyper(){
        return service.hentAlleVegobjekttyper();
    }

    @GetMapping("/enheter")
    public List<Enhet> getEnheter() {
        return service.hentAlleEnheter();
    }

    @GetMapping("/vegobjekttype/{id}")
    public Vegobjekttype getVegobjekttype(@PathVariable Integer id) {
        return service.hentVegobjekttype(id);
    }
}
