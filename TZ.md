# Kutubxona boshqaruv tizimi — texnik topshiriq (TZ)

## 1. Loyiha haqida

Kutubxona fondini, kitob berish va qaytarish jarayonlarini hamda foydalanuvchilarni boshqaruvchi Java konsol dasturi ishlab chiqiladi. Ma'lumotlar PostgreSQL bazasida saqlanadi. Tizim administrator, kutubxona xodimi va talaba rollarini qo'llab-quvvatlaydi.

## 2. Maqsad va vazifalar

- Kitoblar va kategoriyalar haqidagi ma'lumotlarni yuritish.
- Talabalarni ro'yxatdan o'tkazish va tizimga kiritish.
- Kitob berish, qaytarish va muddatni kuzatish.
- Xodimlarga kitob fondi va talaba ma'lumotlarini boshqarish imkonini berish.
- Administratorga xodimlar va tizim foydalanuvchilarini boshqarish imkonini berish.
- Kitoblar hamda berishlar bo'yicha hisobotlarni shakllantirish.

## 3. Foydalanuvchi rollari va huquqlari

### Mehmon

- Kitoblar ro'yxatini ko'rish.
- Kitobni nomi yoki muallifi bo'yicha qidirish.
- Kategoriyalar bo'yicha kitoblarni ko'rish.
- Talaba sifatida ro'yxatdan o'tish.
- Tizimga kirish.

### Talaba (STUDENT)

- Tizimga login va parol bilan kirish.
- Kitoblarni ko'rish va qidirish.
- Mavjud kitobni olish uchun so'rov berish yoki uni olish (kutubxona jarayoniga muvofiq).
- O'zida turgan kitoblar ro'yxatini va qaytarish muddatlarini ko'rish.
- Kitobni qaytarish.
- O'zining oldingi kitob olish tarixini ko'rish.
- Bloklangan hisob bilan tizim xizmatlaridan foydalana olmaslik.

### Xodim (STAFF)

- Kitoblar va kategoriyalarni ko'rish hamda qidirish.
- Kitob qo'shish, ma'lumotlarini tahrirlash va foydalanishdan chiqarish.
- Talabalar ro'yxatini ko'rish.
- Talabani bloklash va blokdan chiqarish.
- Kitob berish va qaytarishni qayd etish (agar jarayon xodim orqali amalga oshirilsa).
- Kitoblar va berishlar bo'yicha hisobotlarni ko'rish.

### Administrator (ADMIN)

- Xodim hisoblarini yaratish.
- Talabalar va xodimlar profillarini ko'rish va holatini boshqarish.
- Kitoblar va kategoriyalarni boshqarish.
- Tizim bo'yicha mavjud statistika va hisobotlarni ko'rish.

## 4. Asosiy funksional talablar

### 4.1. Kirish va ro'yxatdan o'tish

- Tizim login va parol orqali foydalanuvchini tekshiradi.
- Ochiq ro'yxatdan o'tish faqat `STUDENT` rolida yangi profil yaratadi.
- `STAFF` hisobini faqat administrator yaratadi.
- Login yagona bo'lishi kerak.
- Faqat `ACTIVE` holatidagi foydalanuvchi tizimga kira oladi; `BLOCK` holatidagi foydalanuvchiga kirish rad etiladi.
- Profil maydonlari: ism, familiya, login, parol, telefon, holat, rol va yaratilgan sana.
- Telefon raqami `998` bilan boshlanadigan, 12 xonali raqam bo'lishi kerak.

### 4.2. Kitob va kategoriya katalogi

- Kitoblar ro'yxatida ID, nom, muallif va kategoriya ko'rsatiladi.
- Qidiruv nom va muallif bo'yicha, katta-kichik harfga bog'liq bo'lmagan holda ishlaydi.
- Kategoriya bo'yicha filtrlash imkoniyati bo'ladi.
- Kitob quyidagi maydonlarga ega: ID, nom, muallif, kategoriya, nashr sanasi, berish mumkin bo'lgan kunlar soni, ko'rinish holati va yaratilgan sana.
- Kategoriya quyidagi maydonlarga ega: ID, nom, yaratilgan sana va ko'rinish holati. Kategoriya nomi takrorlanmas bo'lishi kerak.
- Kitob yoki kategoriyani o'chirish tarixiy yozuvlarni saqlash uchun mantiqiy o'chirish (`visible = false`) orqali bajariladi.
- Kitob qo'shishda nom, muallif, mavjud kategoriya va musbat berish muddati tekshiriladi.

### 4.3. Kitob berish va qaytarish

- Har bir berish yozuvi qaysi talaba qaysi kitobni qachon olganini saqlaydi.
- Berish holati kamida `TOOK` va `RETURNED` qiymatlarini qo'llaydi.
- Kitob berilganda qaytarish muddati berilgan sana va kitobning `availableDay` qiymati asosida aniqlanadi.
- Talaba faqat o'zining faol berishlarini, qaytarish muddatlarini va tarixini ko'radi.
- Qaytarilganda berish yozuvi `RETURNED` holatiga o'tadi va qaytarilgan sana qayd etiladi.
- Bir vaqtda berilishi mumkin bo'lgan nusxalar soni yoki mavjudlik qoidasi loyiha doirasida belgilanadi; joriy modelda nusxalar soni alohida ko'rsatilmagan.
- Talaba tizimga kirganda qaytarish muddati kelgan yoki o'tgan kitoblar ro'yxati ko'rsatiladi.

### 4.4. Hisobot va statistika

- Talaba kesimida olingan kitoblar soni va nomlari.
- Hozirda talabalar qo'lida turgan kitoblar.
- Muayyan kitobni olgan talabalar.
- Faol va qaytarilgan berishlar tarixi.
- Qaytarish muddati o'tgan kitoblar.

## 5. Ma'lumotlar modeli

### `profile`

`id`, `name`, `surname`, `login` (unikal), `password`, `phone`, `status` (`ACTIVE`, `BLOCK`), `role` (`STUDENT`, `STAFF`, `ADMIN`), `created_data`.

### `category`

`id`, `title` (unikal), `created_data`, `visible`.

### `book`

`id`, `title`, `author`, `category_id` (tashqi kalit), `publish_data`, `available_day`, `created_data`, `visible`.

### `taken_book`

Tavsiya etiladigan maydonlar: `id`, `student_id` (profile tashqi kaliti), `book_id` (book tashqi kaliti), `created_date` (olingan sana), `due_date` (qaytarish muddati), `returned_date` (qaytarilgan sana, bo'sh bo'lishi mumkin), `status` (`TOOK`, `RETURNED`), `note`.

## 6. Ishlash va texnik talablar

- Dastur Java konsol interfeysida ishlaydi.
- PostgreSQL ma'lumotlar bazasidan JDBC orqali foydalaniladi.
- Jadvallar dastur ishga tushganda yaratilishi yoki mavjudligi tekshirilishi kerak.
- SQL so'rovlari parametrli `PreparedStatement` orqali bajariladi.
- Kiruvchi ma'lumotlar tekshiriladi, xatolar foydalanuvchiga tushunarli xabar bilan ko'rsatiladi.
- Ma'lumotlar bazasiga ulanish sozlamalari kod ichiga qattiq yozilmasdan konfiguratsiyadan olinishi tavsiya etiladi.
- Parollarni saqlashda xavfsiz, tuzli parol xeshi ishlatilishi kerak. Mavjud dastlabki topshiriqda MD5 ko'rsatilgan bo'lsa-da, MD5 parol saqlash uchun xavfsiz emas; uni ishlab chiqarish yechimida BCrypt yoki Argon2 bilan almashtirish lozim.

## 7. Menyuning asosiy bo'limlari

- Bosh menyu: kitoblar ro'yxati, qidirish, kategoriya bo'yicha ko'rish, kirish, ro'yxatdan o'tish.
- Talaba menyusi: katalog, qidirish, kitob olish, qaytarish, qo'lidagi kitoblar, tarix.
- Xodim menyusi: kitoblar, kategoriyalar, talabalar, berish-qaytarish, hisobotlar.
- Administrator menyusi: kitoblar, kategoriyalar, talabalar/profillar, xodim qo'shish, hisobotlar.

## 8. Qabul qilish mezonlari

- Mehmon katalogni ko'ra, kitob qidira va talaba sifatida ro'yxatdan o'ta oladi.
- Takroriy login bilan ro'yxatdan o'tish rad etiladi.
- To'g'ri faol hisob tizimga kira oladi; noto'g'ri parol yoki bloklangan hisob kira olmaydi.
- Talaba o'z kitoblarini va qaytarish muddatlarini ko'radi; boshqa talabaning ma'lumotlari unga ko'rinmaydi.
- Kitob berish va qaytarish bazada holat hamda tegishli sanalar bilan qayd etiladi.
- Xodim kitob va talaba ma'lumotlarini boshqarish uchun belgilangan amallarni bajaradi.
- Administrator xodim yaratadi va foydalanuvchilarni boshqaradi.
- Hisobotlar faol berishlar va tarixiy yozuvlarga mos natija beradi.
- Noto'g'ri kiritilgan ma'lumotlar dastur ishdan chiqishiga olib kelmaydi va foydalanuvchiga sabab ko'rsatiladi.

## 9. Joriy loyiha holati bo'yicha eslatma

Repositorydagi kodda Java konsol menyulari, PostgreSQL ulanishi, profil/kategoriya/kitob jadvallari, talaba ro'yxatdan o'tkazish va kirish, kategoriya qo'shish/o'chirish hamda kitob qo'shish/ro'yxatlash/qidirish uchun boshlang'ich qismlar mavjud. Talaba kitob olish-qaytarish, `taken_book` jadvali, profil va xodimlarni boshqarish, bloklash, kategoriya bo'yicha qidirish, tahrirlash va statistika funksiyalari hali to'liq amalga oshirilmagan. Shu sababli ushbu TZ yakuniy talablarni belgilaydi; mavjud kodын төлөвийг бүрэн хэрэгжсэн гэж үзэхгүй.

