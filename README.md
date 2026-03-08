```mermaid
graph TD
    A["Lab Technician / System"] -->|POST /api/orders| B["Order REST Controller"]
    B -->|createOrder| C["OrderApplicationService"]
    C -->|save + recordEvent| D[(PostgreSQL)]
    D -->|same transaction| E["Outbox Table"]
    
    E -->|poll| F["Outbox Poller / Publisher (Scheduled)"]
    F -->|publish| G["RabbitMQ Exchange (lab.orders)"]
    
    G -->|route| H["Instrument Simulator (Edge Consumer)"]
    H -->|simulate Cobas 2-8s| I["ResultGeneratedEvent"]
    I -->|publish| J["AWS SNS Topic (lab.results)"]
    
    J -->|fanout| K["AWS SQS Queue (results-queue)"]
    K -->|consume| L["Result Processor (Cloud Consumer)"]
    L -->|store| M[(PostgreSQL - Results)]
    L -->|archive| N["AWS S3 Bucket (raw-data-lake)"]

    style D fill:#e3f2fd,stroke:#1976d2
    style E fill:#fff3e0,stroke:#f57c00
    style G fill:#f3e5f5,stroke:#9c27b0
    style J fill:#e8f5e9,stroke:#4caf50
```