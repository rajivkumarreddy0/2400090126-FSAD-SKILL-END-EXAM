# SupplierOrder Spring Boot Application

## Package Structure
```
com.klef.fsad.exam
├── ExamApplication.java
├── SupplierOrder.java
├── SupplierOrderRepository.java
├── SupplierOrderService.java
└── SupplierOrderController.java
```

## Database
- Name: `fsadendexam`
- Create it manually: `CREATE DATABASE fsadendexam;`

## How to Run
```bash
mvn spring-boot:run
```

## API Endpoints

### Add Supplier Order
- Method: `POST`
- URL: `http://localhost:8080/supplierorder/add`
- Body (JSON):
```json
{
  "supplierOrderId": 101,
  "name": "Office Supplies Order",
  "date": "2025-05-20",
  "status": "PENDING",
  "supplierName": "ABC Traders",
  "totalAmount": 5000.00
}
```

### View All Supplier Orders
- Method: `GET`
- URL: `http://localhost:8080/supplierorder/viewall`

## Notes
- `supplierOrderId` must be provided manually and must not be null.
- Update `application.properties` with your MySQL credentials before running.
