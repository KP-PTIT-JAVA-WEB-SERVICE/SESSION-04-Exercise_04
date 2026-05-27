# [Vận dụng chuyên sâu] Cập nhật & Xóa Sản Phẩm – PUT và DELETE Đúng Cách

## Phần 1 – Phân tích lỗi

Junior dev viết:

```java
@PostMapping("/products/{productId}")
public Product updateProduct(
        @PathVariable String productId,
        @RequestBody Product p) {
}
```

Có 2 lỗi chính.

### 1. Dùng sai HTTP Method

Đang cập nhật sản phẩm nhưng lại dùng `@PostMapping`.

`POST` dùng để tạo mới tài nguyên.

Trong bài này yêu cầu cập nhật sản phẩm theo ID nên phải dùng `PUT`.

Ví dụ đúng:

```java
@PutMapping("/{productId}")
```

### 2. Sai endpoint

Controller đã có:

```java
@RequestMapping("/api/v1/products")
```

nếu viết tiếp:

```java
@PostMapping("/products/{productId}")
```

endpoint sẽ thành:

```http
/api/v1/products/products/{productId}
```

bị lặp `products`.

Cách đúng:

```java
@PutMapping("/{productId}")
@DeleteMapping("/{productId}")
```

Kết luận:

- Cập nhật dùng `PUT`
- Xóa dùng `DELETE`

Endpoint RESTful chuẩn:

```http
PUT /api/v1/products/{productId}
DELETE /api/v1/products/{productId}
```