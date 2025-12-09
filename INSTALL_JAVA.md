# Установка Java 17 на Windows

## Найшвидший спосіб: Використати Scoop або Chocolatey

### Варіант 1: Scoop (Рекомендовано)
```powershell
# Встановіть Scoop (якщо ще немає)
iwr -useb get.scoop.sh | iex

# Встановіть Java 17
scoop install openjdk17

# Перевірте
java -version
```

### Варіант 2: Chocolatey
```powershell
# Встановіть Chocolatey (якщо ще немає) — потрібна адміністраторська дозвіл
# Перейдіть на https://chocolatey.org/install

# Встановіть Java 17
choco install openjdk17

# Перевірте
java -version
```

### Варіант 3: Завантажити вручну з Adoptium

1. Перейдіть на: https://adoptium.net/
2. Виберіть **Java 17** → **Windows** → **x64** → **JDK**
3. Скачайте `.msi` файл
4. Запустіть установник — він автоматично додасть Java до PATH
5. Перезавантажте PowerShell і перевірте:
   ```powershell
   java -version
   ```

---

## Після встановлення Java

Запустіть проект:
```powershell
cd c:\Users\Артем\Documents\GitHub\military-template

# Збудуйте
mvn clean package -DskipTests

# Запустіть
mvn spring-boot:run
```

Додаток буде доступний на: **http://localhost:8080/swagger-ui.html**

---

## Якщо Java не додалася до PATH

Встановіть PATH вручну:

1. Натисніть `Win+X` → **System Settings**
2. Перейдіть на **System** → **About** → **Advanced system settings**
3. Натисніть **Environment Variables**
4. Додайте нову змінну:
   - **Variable name:** `JAVA_HOME`
   - **Variable value:** `C:\Program Files\Eclipse Adoptium\jdk-17.x.x.x` (замініть на вашу версію)
5. У **Path** додайте: `%JAVA_HOME%\bin`
6. Натисніть OK і перезавантажте PowerShell

Перевірте:
```powershell
java -version
```

---

Готово! Після цього все працюватиме. 🚀
