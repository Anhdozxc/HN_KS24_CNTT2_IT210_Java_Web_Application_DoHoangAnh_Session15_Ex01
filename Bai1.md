# Bài tập 1 - Phân tích lỗi Derived Query

## Phần 1 - 2 sai sót trong code cũ
Code cũ trong `ProductRepository`:

```java
List<Product> findByCategoryAndPriceLessThan(String category, Double maxPrice);
```

### Sai sót 1: Dùng `LessThan` nên loại mất sản phẩm có giá đúng bằng `maxPrice`
- `LessThan` nghĩa là `< maxPrice`.
- Nhưng đề bài yêu cầu lấy cả sản phẩm có giá **nhỏ hơn hoặc bằng** (`<=`).

### Sai sót 2: Thiếu điều kiện còn hàng `stockQuantity > 0`
- Method cũ chỉ lọc theo `category` và `price`.
- Vì thiếu điều kiện tồn kho nên sản phẩm hết hàng (`stockQuantity = 0`) vẫn bị trả về.

## Ví dụ dữ liệu chứng minh code cũ sai
Giả sử dữ liệu:

| Tên | Danh mục | Giá | Tồn kho |
|---|---|---:|---:|
| iPhone 11 | Điện thoại | 8.500.000 | 10 |
| Galaxy A54 | Điện thoại | 10.000.000 | 5 |
| Xiaomi Note | Điện thoại | 9.700.000 | 0 |

Lọc với:
- `category = "Điện thoại"`
- `maxPrice = 10.000.000`

Kết quả đúng theo đề bài phải là:
- iPhone 11
- Galaxy A54

Nhưng code cũ trả sai:
- Có thể trả về `Xiaomi Note` (hết hàng nhưng vẫn lọc ra)
- Không trả về `Galaxy A54` vì giá bằng đúng `maxPrice` (bị loại do dùng `<`)
