# Cashier-app

This Kotlin Android demo combines a cashier screen, a product database exercise and a calculator.

The cashier screen lets a user add products, calculate a total and determine change from the amount tendered. The database exercise inserts, searches, lists and deletes products in SQLite.

## Local sign-in

The app initializes demo records from `app/src/main/assets/billingsystem_sqlite.sql`. Use a disposable emulator with fictional data. The seeded login is intended for demonstration only.

## How the database works

The app uses **SQLite** and seeds the database from the SQL file:

- `app/src/main/assets/billingsystem_sqlite.sql`

On first run, `DBHelper` executes that SQL script and creates:

- `db_casher`, `db_productinfo`, `db_saleinfo`, `db_saledetailinfo`, etc.

The database file name is:

- `billing_system.db` (created by `app/src/main/java/com/example/pos/Casher/utils/DBHelper.kt`)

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

## Device requirements

The project compiles against Android SDK 34 and supports devices from API 24. The manifest declares broad storage access for the receipt workflow. Review permissions before testing on a personal device.

## Trying the three screens

**Checkout.** Use a product code from the local demo catalog. Look up the item, add a quantity and compare the total with the listed unit price. Enter an amount tendered and check the change before printing. For example, two items at 4.50 paid with 10.00 should leave 1.00 in change.

**Product database.** Insert a fictional product with a distinctive code. Search for that code, use the full list to check the stored record and then delete the test product. Repeat the search to check that the row is gone. Keep this exercise separate from any catalog you want to retain.

**Calculator.** Open the standalone calculator to check simple arithmetic independently of a sale. The checkout screen calculates its own totals.

## Code map

| File | Role |
| --- | --- |
| `CasherLoginActivity.kt` and `LoginBLL.kt` | Cashier sign-in screen and lookup logic |
| `CashPageActivity.kt` | Product entry, running totals, change and bill output |
| `CashPageBLL.kt` | Product lookup for the cash page |
| `DatabaseActivity.kt` and `ProductAdapter.kt` | Product operations and list display |
| `DBHelper.kt` | SQLite initialization and database access |
| `CalculatorActivity.kt` | Calculator screen |

## Receipt output and troubleshooting

Printing writes a bill to the device’s Documents area. The implementation uses MediaStore on newer Android versions and a public Documents path on older versions. A physical receipt printer is unnecessary for this check.

If the product lookup fails, first check whether the database screen can display seeded products. Editing the SQL asset does not automatically rebuild an existing database. To repeat first-run initialization, start a fresh emulator instance. Clearing application storage removes locally entered data.

The seeded users are suitable for a local exercise. Avoid using real cashier credentials or customer information.
