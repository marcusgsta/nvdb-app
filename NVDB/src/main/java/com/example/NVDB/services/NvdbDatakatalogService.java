package com.example.NVDB.services;

import org.openapitools.client.ApiClient;
import org.openapitools.client.api.DatakatalogenApi;
import org.openapitools.client.model.Egenskapstype;
import org.openapitools.client.model.Enhet;
import org.openapitools.client.model.Vegobjekttype;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClientResponseException;

import java.util.List;

@Service
public class NvdbDatakatalogService {
    private final DatakatalogenApi datakatalogApi;

    public NvdbDatakatalogService() {
        ApiClient client = new ApiClient();
        client.setBasePath("https://nvdbapiles.atlas.vegvesen.no/datakatalog");
        client.addDefaultHeader("X-Client", "spring-nvdb-demo-jan2026");
        this.datakatalogApi = new DatakatalogenApi(client);
    }

    public List<Enhet> hentAlleEnheter() {
        return datakatalogApi.getEnheter();
    }

    public List<Vegobjekttype> hentAlleVegobjekttyper() {
        try {
           return datakatalogApi.getVegobjekttyper(null, null);
        } catch (RestClientResponseException e) {
            System.err.println("Fel: " + e.getMessage());
            return List.of();
        }
    }

    public Vegobjekttype hentVegobjekttype(Integer vegobjekttypeid) {
        return datakatalogApi.getVegobjekttype(vegobjekttypeid, null);
    }

    public Egenskapstype hentEgenskapstype(Integer egenskapstypeid) {
        return datakatalogApi.getEgenskapstype(egenskapstypeid);
    }

}
