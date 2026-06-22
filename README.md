# BT2 - CRUD sản phẩm trà sữa với phân quyền

Project này giải bài 2: quản lý sản phẩm trà sữa bằng REST API và phân quyền với Spring Security + JWT.

## Cách chạy

```bat
gradlew.bat bootRun
```

Ứng dụng chạy tại `http://localhost:8082`.

## Phân quyền

- `GET /api/products`: mọi người đều xem được.
- `POST /api/products`: chỉ `ADMIN` hoặc `STAFF`.
- `PUT /api/products/{id}`: chỉ `ADMIN` hoặc `STAFF`.
- `DELETE /api/products/{id}`: chỉ `ADMIN` hoặc `STAFF`.

## API nền đi kèm

- `POST /api/auth/register`
- `POST /api/auth/login`
- `GET /api/secure/ping`

## Tài khoản mẫu

- `admin@trasua.com / 123456`
- `staff@trasua.com / 123456`
- `customer@trasua.com / 123456`

## Ghi chú

- Header xác thực: `Authorization: Bearer <accessToken>`
- H2 Console: `http://localhost:8082/h2-console`
- JDBC URL: `jdbc:h2:mem:bt2db`
