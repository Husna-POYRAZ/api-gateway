# Bilgisel Gateway

Spring Cloud Gateway tabanlı API Gateway projesi. Multi-module Maven yapısı kullanılmaktadır.

## Proje Yapısı

```
bilgisel-gateway/
├── pom.xml                  # Parent POM
├── gateway-common/          # Ortak model, sabit ve yardımcı sınıflar
│   ├── pom.xml
│   └── src/
├── gateway-filters/         # Özel Gateway filtreleri (JWT, Rate Limiting, Correlation ID)
│   ├── pom.xml
│   └── src/
└── gateway-app/             # Ana uygulama modülü
    ├── pom.xml
    └── src/
        ├── main/
        │   ├── java/com/bilgisel/gateway/
        │   │   └── GatewayApplication.java
        │   └── resources/
        │       ├── application.yml
        │       ├── application-dev.yml
        │       └── application-prod.yml
        └── test/
```

## Teknoloji Stack

| Teknoloji | Versiyon |
|-----------|----------|
| Java | 21 |
| Spring Boot | 3.5.0 |
| Spring Cloud | 2025.0.0 |
| Spring Cloud Gateway | (Spring Cloud BOM) |
| Resilience4j | (Spring Cloud BOM) |
| Redis (Reactive) | (Spring Boot BOM) |
| Micrometer / Prometheus | (Spring Boot BOM) |
| Micrometer Tracing (Brave) | (Spring Boot BOM) |
| JJWT | 0.12.3 |
| Lombok | (Spring Boot BOM) |

## Gereksinimler

- Java 21+
- Maven 3.9+
- Redis (opsiyonel, rate limiting için)

## Build

```bash
# Tüm modülleri derle ve test et
mvn clean install

# Testleri atlayarak derle
mvn clean install -DskipTests

# Java versiyonunu doğrula
java -version
```

## Çalıştırma

```bash
# Dev profili ile çalıştır
cd gateway-app
mvn spring-boot:run -Dspring-boot.run.profiles=dev

# Veya jar ile
java -jar gateway-app/target/gateway-app-1.0.0-SNAPSHOT.jar --spring.profiles.active=dev
```

## Sağlık Kontrolü

```bash
curl http://localhost:8080/actuator/health
```

Beklenen çıktı:
```json
{"status":"UP"}
```

## Endpoint'ler

| Endpoint | Açıklama |
|----------|----------|
| `GET /actuator/health` | Uygulama sağlık durumu |
| `GET /actuator/metrics` | Metrikler |
| `GET /actuator/prometheus` | Prometheus metrikleri |
| `GET /actuator/gateway/routes` | Tanımlı rotalar |

## Modüller

### gateway-common
Tüm modüller tarafından paylaşılan ortak kod:
- `ApiResponse<T>` - Standart API yanıt modeli
- `GatewayConstants` - Header isimleri ve sabitler

### gateway-filters
Özel Gateway filtreleri:
- `CorrelationIdFilter` - Her isteğe otomatik correlation ID ekler

### gateway-app
Ana Spring Boot uygulaması. Tüm modülleri bir araya getirir.

## Konfigürasyon

Ortam değişkenleri:

| Değişken | Varsayılan | Açıklama |
|----------|-----------|----------|
| `REDIS_HOST` | `localhost` | Redis sunucu adresi |
| `REDIS_PORT` | `6379` | Redis port |
| `REDIS_PASSWORD` | `` | Redis şifresi |
| `SERVER_PORT` | `8080` | Uygulama portu |
