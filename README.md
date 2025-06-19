# API Sensores - Digital Twin

Projeto backend desenvolvido em **Spring Boot** para o gerenciamento de leituras de sensores de um sistema Digital Twin.

Este backend foi criado para integração com um aplicativo frontend desenvolvido em **React Native com Expo**.

---

## 🚀 Como executar o projeto

### Requisitos:

- Java 22+
- Maven 3+

### Comando para rodar o backend:

```bash
mvn spring-boot:run
```

O backend ficará disponível em:

```
http://localhost:8080
```

---

## 🗃️ Banco de Dados H2

O projeto utiliza o banco de dados **H2** em modo **file**, o que significa que os dados são armazenados localmente em um arquivo.

### Localização do arquivo H2:

```
./data/readings.mv.db
```

### Acesso ao Console Web do H2:

- URL de acesso ao console:

```
http://localhost:8080/h2-console
```

- Configuração padrão de conexão:

| Campo     | Valor                        |
| --------- | ---------------------------- |
| JDBC URL  | jdbc:h2:file:./data/readings |
| User Name | SA                           |
| Password  | (em branco)                  |

---

## 🌐 Endpoints disponíveis

| Método | Endpoint               | Descrição                              |
| ------ | ---------------------- | -------------------------------------- |
| GET    | `/readings`            | Retorna todas as leituras de sensores  |
| GET    | `/readings/{sensorId}` | Retorna uma leitura específica pelo ID |
| POST   | `/readings`            | Cadastra uma nova leitura de sensor    |

---

## 📡 Exemplos de requisição com `curl`

### ➡️ Criar uma nova leitura (POST):

```bash
curl -X POST http://localhost:8080/readings \
-H "Content-Type: application/json" \
-d '{
  "sensorId": "Sensor-01",
  "sensorValue": 25.4,
  "timestamp": "2025-06-17T15:00:00"
}'
```

### ➡️ Buscar todas as leituras (GET):

```bash
curl http://localhost:8080/readings
```

### ➡️ Buscar uma leitura específica (GET):

```bash
curl http://localhost:8080/readings/1
```

---

## ✅ Tecnologias utilizadas

- Java 22
- Spring Boot
- Spring Data JPA
- H2 Database

---

## 📌 Observações finais

- Este projeto backend foi desenvolvido com foco em simplicidade, apenas para disponibilizar os dados de sensores via API REST.
- Ele pode ser facilmente consumido por qualquer frontend, especialmente o **app mobile React Native com Expo** desenvolvido junto com este backend.

---

## Integrantes

- Octhor Festa - 552533 Felipe Henrique de Oliveira Cruz - 552566 Thiago Carrasco de Souza - 99571
