# راهنمای GitHub Actions برای بیلد APK

این روش بیلد را روی سرورهای قدرتمند GitHub انجام می‌دهد - شما فقط فایل APK را دانلود می‌کنید.

## پیش‌نیازها
- اکانت GitHub (رایگان)
- Git نصب شده روی ویندوز

---

## مراحل اجرا

### ۱. در PowerShell (در پوشه پروژه):
```powershell
cd D:\8

# اگر git init نشده:
git init
git add .
git commit -m "Initial commit: 8 trading journal app"
git branch -M main

# یک ریپوی جدید در GitHub بسازید (github.com/new) و آدرس آن را کپی کنید
# سپس:
git remote add origin https://github.com/YOUR_USERNAME/8.git
git push -u origin main
```

### ۲. در مرورگر (GitHub):
1. به ریپوی خود بروید
2. تب **Actions** را بزنید
3. workflow **"Build APK"** را می‌بینید - خودکار اجرا می‌شود (یا **Run workflow** بزنید)
4. صبر کنید تا سبز شود (معمولاً ۳-۵ دقیقه)

### ۳. دانلود APK:
1. روی بیلد موفق کلیک کنید
2. پایین صفحه در بخش **Artifacts** → **app-debug-apk** را دانلود کنید
3. فایل zip را استخراج کنید → `app-debug.apk` داخلش است
4. روی گوشی کپی/نصب کنید

---

## نکات مهم

| موضوع | توضیح |
|--------|-------|
| **محدودیت رایگان** | ۲۰۰۰ دقیقه/ماه برای public repo (بیش از کفاف) |
| **حجم APK** | حدود ۱۵-۲۵ مگابایت |
| **حذف خودکار** | Artifact بعد از ۳۰ روز پاک می‌شود |
| **بیلد مجدد** | هر `push` جدید بیلد جدید می‌سازد |

---

## عیب‌یابی رایج

| خطا | راه‌حل |
|------|--------|
| `Permission denied` | `chmod +x gradlew` در workflow هست - نادیده بگیرید |
| `SDK license not accepted` | `setup-android` action خودش قبول می‌کند |
| `KSP not found` | `gradlePluginPortal()` در settings.gradle.kts وجود دارد |
| بیلد طولانی کشید | `timeout-minutes: 30` هست - کافی است |

---

## اجرای دستی بدون Push (فقط برای تست)
در تب Actions → **Build APK** → دکمه **Run workflow** → **Run workflow** بزنید.

---

**آماده است!** فقط push کنید و صبر کنید.