# Phan 1 - Phan tich logic

## Vai tro cua HTTP Status Codes trong robust API

HTTP Status Code la cach API thong bao ket qua xu ly request theo mot chuan chung ma moi client deu hieu duoc. Khi API tra ve dung ma trang thai, client co the tach bach ro cac tinh huong:

- `200 OK`: request thanh cong va co du lieu tra ve.
- `201 Created`: tao moi tai nguyen thanh cong.
- `204 No Content`: xu ly thanh cong nhung khong co body tra ve, phu hop cho DELETE.
- `404 Not Found`: tai nguyen theo ID khong ton tai.
- `400 Bad Request`, `500 Internal Server Error`: cac loi request hoac loi he thong khac.

Voi he thong quan ly kho hang, status code dung giup ung dung quet ma, he thong dat hang online va cac client khac xu ly loi on dinh hon. Vi du, khi mat hang khong ton tai, client chi can bat `404` de hien thi thong bao "khong tim thay mat hang" hoac dung quy trinh dat hang, thay vi phai doan nghia tu body tra ve.

## Anh huong cua viec tra ve null thay vi ResponseEntity voi HttpStatus.NOT_FOUND

Neu API GET theo ID tra ve `null`, chuoi rong hoac `{}` khi Item khong ton tai, client se gap cac van de sau:

- Khong biet request that bai hay thanh cong nhung du lieu rong, dac biet neu server van tra `200 OK`.
- Phai viet logic doan loi dua tren body, lam code client phuc tap va de sai.
- Khong tan dung duoc co che chuan cua HTTP, proxy, gateway, log, monitoring va Postman.
- Kho thong nhat giua cac ung dung client vi moi client co the hieu `{}` hoac `null` theo mot cach khac nhau.

Dung `ResponseEntity` cho phep controller kiem soat ca body va status code. Vi du, khi khong tim thay Item, API nen tra:

```java
return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
```

Luc nay client nhan duoc `404 Not Found` ro rang, khong can phu thuoc vao noi dung body de xac dinh loi.

## Tai sao can Jackson Dataformat XML cho Content Negotiation voi XML

Spring Boot mac dinh ho tro JSON rat tot thong qua Jackson JSON. Tuy nhien, de serialize va deserialize object Java sang XML, ung dung can them module:

```gradle
implementation 'com.fasterxml.jackson.dataformat:jackson-dataformat-xml'
```

Dependency nay cung cap XML message converter cho Spring MVC. Khi client gui header:

```http
Accept: application/xml
```

Spring co the chon converter XML de tra object `Item` o dinh dang XML. Khi client gui:

```http
Accept: application/json
```

Spring tra ve JSON. Day chinh la Content Negotiation: cung mot endpoint nhung dinh dang response duoc quyet dinh dua tren header `Accept`.

Annotation `@JacksonXmlRootElement` tren model Item giup dat ten root element cua XML, vi du:

```xml
<item>
  <id>1</id>
  <name>Milk</name>
  <quantity>20</quantity>
  <price>2.5</price>
</item>
```

Nho do API co the tich hop linh hoat voi ca he thong moi dung JSON va he thong cu yeu cau XML.
