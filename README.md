# Spring Boot app for Nasjonal Vegdatabank API (NVDB)

This repo consists of a client generated with OpenApi and a Spring boot app to consume the client.

NVDB: https://www.nvdb.no/hent-og-se-data/nvdb-api-les/nvdb-api-les-v4/

Test by cloning to local, do maven install on both projects, then:

### Run app from terminal:
```
cd NVDB
npm spring-boot:run
```

### Test API using curl, for example:
```
curl http://localhost:8080/api/nvdb/vegobjekttyper
```