## Overview

This is an **Android (Kotlin) app** with three main parts:

- **POS / Cashier module** (refactored from a “Casher-System”): cashier login + cash page (scan/add items, totals, payment/change, and bill/receipt printing).
- **Database module** (basic student CRUD demo): a simple screen to insert/search/view/delete products in SQLite.
- **Calculator module**: a basic calculator screen.

Navigation flow:

- `MainActivity` (launcher) → **Guest** button → `ButtonPageActivity`
- `ButtonPageActivity` → open **Calculator**, **POS**, or **Database**

## How the database works

The app uses **SQLite** and seeds the database from the SQL file:

- `app/src/main/assets/billingsystem_sqlite.sql`

On first run, `DBHelper` executes that SQL script and creates:

- `db_casher`, `db_productinfo`, `db_saleinfo`, `db_saledetailinfo`, etc.

The database file name is:

- `billing_system.db` (created by `app/src/main/java/com/example/pos/Casher/utils/DBHelper.kt`)

## POS login (default users)

The POS cashier login checks `db_casher`:

- SQL query: `SELECT * FROM db_casher WHERE Casher_Code = ? AND Casher_PWD = ?`

Default seeded users (from `app/src/main/assets/billingsystem_sqlite.sql`):

- **Username**: `100001` / **Password**: `12345`
- **Username**: `100002` / **Password**: `123`

To change them, edit the `INSERT INTO db_casher ...` values in:

- `app/src/main/assets/billingsystem_sqlite.sql`

## Building & running

### Android Studio (recommended)

- Open the project folder in Android Studio.
- Let Gradle sync.
- Run the `app` configuration on an emulator or a connected device.

### Command line

From the repo root:

```bash
./gradlew assembleDebug
```

On Windows PowerShell:

```powershell
.\gradlew.bat assembleDebug
```

## Notes / permissions

- The app requests storage-related permissions for saving/printing output from the POS flow (see `MainActivity` and `CashPageActivity`).