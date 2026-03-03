# 📱 Struktur Project PAM - Dinosaurus & Tanaman Purba

**Nama Project:** PAM4 IFS23027 Frontend  
**Platform:** Android  
**Bahasa:** Kotlin (Jetpack Compose)

---

## 📂 Struktur Folder Utama

```
pam4-ifs23027-fe/
├── app/                          # Folder aplikasi utama
│   ├── src/
│   │   └── main/
│   │       ├── java/            # Kode sumber Java/Kotlin
│   │       ├── res/             # Resources (gambar, layout, warna)
│   │       └── AndroidManifest.xml
│   ├── build.gradle.kts         # Konfigurasi build Gradle
│   └── proguard-rules.pro        # Aturan ProGuard (obfuscation)
│
├── gradle/                       # Gradle wrapper
├── build.gradle.kts              # File build gradle root
├── settings.gradle.kts           # Pengaturan project gradle
├── BACKEND_ENTITIES.md           # Dokumentasi entity backend
├── PANDUAN_GAMBAR.md            # Panduan gambar/assets
└── local.properties              # Pengaturan lokal

```

---

## 🎯 Struktur Kode Java/Kotlin

### Root Package: `org.delcom.pam_p4_ifs23027`

```
org/delcom/pam_p4_ifs23027/
│
├── App.kt                        # Hilt Application setup
├── MainActivity.kt               # Activity utama
│
├── ui/                           # UI Layer (User Interface)
│   ├── UIApp.kt                  # Compose Navigation setup
│   ├── screens/                  # Layar/Screen aplikasi
│   │   ├── HomeScreen.kt
│   │   ├── ProfileScreen.kt
│   │   ├── PlantsScreen.kt       # Daftar tanaman
│   │   ├── PlantsDetailScreen.kt
│   │   ├── PlantsAddScreen.kt
│   │   ├── PlantsEditScreen.kt
│   │   ├── DinosaurusListScreen.kt       # Daftar dinosaurus
│   │   ├── DinosaurusDetailScreen.kt
│   │   ├── EditDinosaurusScreen.kt
│   │   ├── TumbuhanPurbaListScreen.kt    # Daftar tumbuhan purba
│   │   ├── TumbuhanPurbaDetailScreen.kt
│   │   ├── EditTumbuhanPurbaScreen.kt
│   │   ├── BuahPurbaListScreen.kt        # Daftar buah purba
│   │   ├── BuahPurbaDetailScreen.kt
│   │   ├── EditBuahPurbaScreen.kt
│   │   ├── ZamanPurbaScreen.kt           # Screen zaman purba
│   │   └── AddNewDataScreen.kt           # Screen tambah data
│   │
│   ├── components/               # Reusable UI Components
│   │   ├── BottomNavComponent.kt         # Bottom navigation bar
│   │   ├── TopAppBarComponent.kt         # Top app bar
│   │   ├── BottomDialog.kt               # Dialog modal
│   │   ├── CustomSnackbar.kt             # Custom snackbar
│   │   └── LoadingUI.kt                  # Loading indicator
│   │
│   ├── viewmodels/               # ViewModel (State Management)
│   │   └── PlantViewModel.kt             # ViewModel untuk plants & dinosaurus
│   │
│   └── theme/                    # Theme & Styling
│       └── (Komposisi warna, typography, shapes)
│
├── network/                      # Network Layer (API Communication)
│   ├── data/
│   │   └── ResponseMessage.kt    # General response model
│   │
│   ├── plants/                   # API untuk Tanaman
│   │   ├── data/
│   │   │   ├── ResponsePlants.kt         # Response model tanaman
│   │   │   └── ResponseProfile.kt        # Response model profil
│   │   └── service/
│   │       ├── PlantApiService.kt        # Retrofit API interface
│   │       ├── PlantRepository.kt        # Data repository
│   │       ├── IPlantRepository.kt       # Interface repository
│   │       ├── IPlantAppContainer.kt     # Interface dependency injection
│   │       └── PlantAppContainer.kt      # Dependency injection container
│   │
│   └── zaman_purba/              # API untuk Zaman Purba (Dinosaurus, Tumbuhan, Buah)
│       ├── data/
│       │   └── Dinosaurus.kt             # Data model dinosaurus
│       ├── service/
│       │   ├── ZamanPurbaApiService.kt   # Retrofit API interface
│       │   └── ZamanPurbaRepository.kt   # Data repository
│       └── container/
│           └── ZamanPurbaAppContainer.kt # Dependency injection container
│
├── module/                       # Dependency Injection Modules
│   └── PlantModule.kt            # Hilt module configuration
│
└── helper/                       # Utility Functions
    ├── AlertHelper.kt            # Dialog alert helper
    ├── ConstHelper.kt            # Konstanta aplikasi
    ├── RouteHelper.kt            # Konstanta route navigasi
    ├── SuspendHelper.kt           # Suspend function utilities
    └── ToolsHelper.kt             # General tools & utilities

```

---

## 📋 Penjelasan Struktur Berdasarkan Layer Architecture

### 1️⃣ **UI Layer** (`ui/`)
Menangani tampilan dan interaksi pengguna:
- **Screens**: Halaman-halaman aplikasi (list, detail, edit, tambah data)
- **Components**: Widget reusable (navigation, dialog, snackbar)
- **ViewModels**: Mengelola state dan logic UI
- **Theme**: Styling dan custom tema

### 2️⃣ **Network Layer** (`network/`)
Menangani komunikasi API dengan backend:
- **API Service**: Interface Retrofit untuk HTTP requests
- **Repository**: Abstraksi akses data (API + cache)
- **Data Models**: Response models dari backend
- **Dependency Injection**: Container untuk service & repository

### 3️⃣ **Module Layer** (`module/`)
Konfigurasi Hilt untuk dependency injection

### 4️⃣ **Helper Layer** (`helper/`)
Utility functions dan konstanta

---

## 🎯 Feature/Fitur Utama Aplikasi

### ✅ Plant Management (Manajemen Tanaman)
- **PlantsScreen**: List semua tanaman
- **PlantsDetailScreen**: Detail tanaman
- **PlantsAddScreen**: Tambah tanaman baru
- **PlantsEditScreen**: Edit data tanaman

### ✅ Dinosaurus Management
- **DinosaurusListScreen**: List semua dinosaurus
- **DinosaurusDetailScreen**: Detail dinosaurus
- **EditDinosaurusScreen**: Edit dinosaurus

### ✅ Zaman Purba (Era Purba)
- **ZamanPurbaScreen**: Screen utama zaman purba
- **TumbuhanPurbaListScreen**: List tumbuhan purba
- **TumbuhanPurbaDetailScreen**: Detail tumbuhan purba
- **EditTumbuhanPurbaScreen**: Edit tumbuhan purba
- **BuahPurbaListScreen**: List buah purba
- **BuahPurbaDetailScreen**: Detail buah purba
- **EditBuahPurbaScreen**: Edit buah purba

### ✅ Additional
- **HomeScreen**: Halaman beranda
- **ProfileScreen**: Halaman profil pengguna
- **AddNewDataScreen**: Screen untuk menambah data baru

---

## 🔌 API Integration

### 📡 API untuk Tanaman (`network/plants/`)
- **PlantApiService**: Retrofit interface untuk endpoints tanaman
- **PlantRepository**: Mengelola data tanaman dari API
- **ResponsePlants**: Model respons data tanaman
- **ResponseProfile**: Model respons data profil

### 📡 API untuk Zaman Purba (`network/zaman_purba/`)
- **ZamanPurbaApiService**: Retrofit interface untuk endpoints zaman purba
- **ZamanPurbaRepository**: Mengelola data dinosaurus, tumbuhan, buah purba
- **Dinosaurus**: Data model dinosaurus

---

## 📦 Resources (`res/`)

```
res/
├── drawable/           # Gambar vektor dan bitmap
├── mipmap-*/           # App icon untuk berbagai ukuran layar
│   ├── hdpi, mdpi, xhdpi, xxhdpi, xxxhdpi
├── values/             # String, color, dimension, style
└── xml/                # XML configuration (network security, etc)
```

---

## 🛠️ Build Configuration

- **build.gradle.kts**: Konfigurasi Gradle modern (Kotlin DSL)
- **gradle.properties**: Properties gradle (versi SDK, etc)
- **settings.gradle.kts**: Pengaturan subprojects

---

## 📝 Dokumentasi Tambahan

- **BACKEND_ENTITIES.md**: Penjelasan struktur data dari backend
- **PANDUAN_GAMBAR.md**: Panduan untuk gambar/assets
- **local.properties**: Konfigurasi lokal (SDK path, API key, dll)

---

## 🏗️ Technology Stack

| Kategori | Teknologi |
|----------|-----------|
| **Language** | Kotlin |
| **UI Framework** | Jetpack Compose |
| **Navigation** | Jetpack Navigation Compose |
| **Network** | Retrofit + OkHttp |
| **State Management** | ViewModel + LiveData/StateFlow |
| **Dependency Injection** | Hilt (Dagger 2) |
| **Build System** | Gradle (Kotlin DSL) |
| **Minimum SDK** | Android 6.0+ (API 21) |

---

## 🔄 Alur Aplikasi

```
MainActivity (Entry Point)
    ↓
UIApp.kt (Navigation Setup)
    ↓
HomeScreen / Screens lainnya
    ↓
PlantViewModel / State Management
    ↓
PlantRepository / ZamanPurbaRepository
    ↓
PlantApiService / ZamanPurbaApiService
    ↓
Backend API
```

---

### Made for Presentation 🎤
*Dokumentasi ini dapat digunakan untuk presentasi dan menjelaskan struktur project kepada tim atau dosen.*
