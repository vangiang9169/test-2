# Kiểm tra số nguyên tố bằng Java

## Đề bài

Nhập một số nguyên `n` trên một dòng. Hãy xác định `n` có phải là số nguyên tố hay không. Số nguyên tố là số nguyên lớn hơn 1 có đúng hai ước dương là 1 và chính nó.

Chương trình nhận số nguyên trong phạm vi `int` của Java, từ −2.147.483.648 đến 2.147.483.647. Kết quả gồm một dòng.

| Đầu vào | Kết quả | Giải thích |
| --- | --- | --- |
| `17` | `PRIME` | 17 chỉ có hai ước dương là 1 và 17. |
| `49` | `NOT PRIME` | 49 chia hết cho 7. |
| `1` | `NOT PRIME` | 1 chỉ có một ước dương. |
| `-5` | `NOT PRIME` | Số âm nhỏ hơn 2. |
| `3.5` | `INVALID INPUT` | Dữ liệu trống, sai định dạng hoặc ngoài phạm vi đều bị từ chối. |

## Chạy chương trình

Dùng JDK 8 trở lên. Mở terminal trong thư mục chứa `Main.java`, chạy hai lệnh sau rồi nhập một số và nhấn Enter.

```sh
javac -encoding UTF-8 Main.java MainTest.java
java Main
```

Chạy bộ kiểm thử bằng lệnh `java MainTest`.

## Thuật toán

Loại các số nhỏ hơn 2, xử lý riêng số 2 và loại các số chẵn còn lại. Với số lẻ, thử các ước lẻ từ 3 đến căn bậc hai của `n`. Nếu `n = a × b` với `1 < a ≤ b` thì `a² ≤ n`, nên luôn tìm được một ước trong khoảng này nếu `n` là hợp số.

Điều kiện `d <= n / d` tránh tràn số khi nhân hai số nguyên lớn. Hàm kiểm tra dùng thời gian O(√n) và bộ nhớ phụ O(1).
