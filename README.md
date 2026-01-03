# java-springboot-ml-service — Spring Boot REST service (ML-ready inference pattern)

This repository demonstrates **clean backend engineering** and **ML deployment readiness** using Java + Spring Boot.

High-signal features:
- controller/service separation
- input validation + consistent responses
- model abstraction (`ModelRunner`) so you can swap in TorchServe/TF Serving/ONNX later
- observability with **Actuator + Prometheus metrics**

---

## Endpoints
- `GET /api/v1/health`
- `POST /api/v1/predict`
- `GET /actuator/health`
- `GET /actuator/prometheus`

---

## Quickstart
**Requirements:** Java 17+, Maven 3.9+

```bash
mvn spring-boot:run
```

### Example request
```bash
curl -s -X POST http://localhost:8080/api/v1/predict   -H "Content-Type: application/json"   -d '{"features":[0.1, 1.2, -0.3, 4.0], "requestId":"demo-001"}'
```

---

## License
MIT
