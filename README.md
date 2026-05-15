# 🪚 Kashta-Kala: Digital Design Catalog for Carpenters

**Empowering local artisans with modern digital tools to sell furniture designs professionally.**

## 📋 Project Overview

Kashta-Kala is a mobile app designed for carpenters and furniture makers in small towns. It enables them to:
- **Showcase modern furniture designs** through a professional digital catalog
- **Estimate material requirements** accurately for any custom project
- **Generate instant price quotes** for customers
- **Build a portfolio** of finished work
- **Track and save quotes** for future reference

### Impact Goals
- 🏢 **Micro-Business Tech**: Give local artisans tools to compete with large furniture brands
- ♻️ **Resource Efficiency**: Accurate estimation reduces wood wastage
- 🤝 **Customer Trust**: Professional quotes & design options build better business relationships

---

## ✨ Key Features

### 1. **Design Catalog** 🛋️
- Browse high-quality images of modern furniture (sofas, beds, cabinets, shelves)
- Large, visually appealing RecyclerView gallery
- **Favorite/Unfavorite** designs for quick reference
- Designs persist in Room database

### 2. **Material Estimator** 📐
- Input dimensions (length, width, height)
- Select furniture type and wood type
- Automatic calculation of:
  - Square feet (for tables, shelves)
  - Cubic feet (for cabinets, boxes)
  - Wood type multipliers (different densities)
- Accurate material requirement prediction

### 3. **Price Quote Generator** 💰
- Integrates with Material Estimator
- Input material cost per unit
- Add labor cost
- Generate "Rough Cost" instantly
- Save quotes with customer name and date
- Access saved quotes anytime

### 4. **My Portfolio** 📸
- Upload photos of finished carpentry work
- Display finished work in gallery format
- Build credibility with customers

### 5. **Database Persistence** 💾
- Room DB integration for:
  - Saved quotes
  - Favorite designs
  - Portfolio images metadata

---

## 🏗️ Project Structure

```
kashta-kalaa/
├── app/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/kashtakala/
│   │   │   │   ├── MainActivity.kt
│   │   │   │   ├── ui/
│   │   │   │   │   ├── activities/
│   │   │   │   │   ├── fragments/
│   │   │   │   │   └── adapters/
│   │   │   │   ├── model/
│   │   │   │   │   ├── Design.kt
│   │   │   │   │   ├── Quote.kt
│   │   │   │   │   └── Portfolio.kt
│   │   │   │   ├── db/
│   │   │   │   │   ├── AppDatabase.kt
│   │   │   │   │   ├── DesignDao.kt
│   │   │   │   │   ├── QuoteDao.kt
│   │   │   │   │   └── PortfolioDao.kt
│   │   │   │   ├── repository/
│   │   │   │   ├── viewmodel/
│   │   │   │   └── utils/
│   │   │   │       ├── MaterialCalculator.kt
│   │   │   │       └── PriceCalculator.kt
│   │   │   ├── res/
│   │   │   │   ├── drawable/ (furniture images, icons)
│   │   │   │   ├── layout/
│   │   │   │   ├── values/
│   │   │   │   └── mipmap/
│   │   │   └── AndroidManifest.xml
│   │   └── test/
│   ├── build.gradle.kts
│   └── proguard-rules.pro
├── build.gradle.kts
├── settings.gradle.kts
├── .gitignore
├── LICENSE
└── README.md
```

---

## 🛠️ Tech Stack

- **Language**: Kotlin
- **Architecture**: MVVM (Model-View-ViewModel)
- **UI Framework**: Android Jetpack Compose / Material Components
- **Database**: Room (SQLite)
- **Image Loading**: Glide / Coil
- **Dependency Injection**: Hilt (optional)
- **Minimum SDK**: Android 7.0 (API 24)
- **Target SDK**: Android 14+

---

## ✅ Success Criteria

✅ Material Estimator is **accurate** and handles **different wood types**

✅ Design gallery allows **Favoriting** designs

✅ UI is **visual-heavy** with **clean, large images**

✅ Quote functionality **saves** to persistent database

✅ Portfolio allows **photo uploads** from device

---

## 🚀 Development Phases

### Phase 1: Core Features
- [ ] Project setup & dependencies
- [ ] Design Catalog UI & RecyclerView
- [ ] Favorite feature with Room DB persistence
- [ ] Material Estimator logic & UI
- [ ] Price Quote Generator
- [ ] Database schema & DAOs
- [ ] Portfolio section

### Phase 2: Polish & Release
- [ ] Visual refinement
- [ ] Performance optimization
- [ ] Testing (Unit & UI)
- [ ] Documentation
- [ ] Release v1.0

---

## 🎯 Getting Started

### Prerequisites
- Android Studio (latest)
- SDK API 24+
- Kotlin 1.9+
- Gradle 8.0+

### Installation

1. **Clone the repository**
   ```bash
   git clone https://github.com/Devika584/kashta-kalaa.git
   cd kashta-kalaa
   ```

2. **Open in Android Studio**
   - File → Open → Select kashta-kalaa directory

3. **Build & Run**
   ```bash
   ./gradlew build
   ./gradlew installDebug
   ```

---

## 📚 Documentation

- [Material Calculator Logic](docs/MATERIAL_CALCULATOR.md) (Coming soon)
- [Database Schema](docs/DATABASE_SCHEMA.md) (Coming soon)
- [UI Guidelines](docs/UI_GUIDELINES.md) (Coming soon)
- [Contributing Guide](CONTRIBUTING.md) (Coming soon)

---

## 🤝 Contributing

Contributions are welcome! Please follow the guidelines in [CONTRIBUTING.md](CONTRIBUTING.md) (to be added).

---

## 📄 License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.

---

## 💡 Future Enhancements

- 📊 Advanced analytics (wood cost trends, quote success rate)
- 🔗 Integration with e-commerce platforms
- 📱 Cloud sync for quotes & portfolio
- 🌐 Multi-language support (local language support)
- 🎨 Design customization tool
- 📦 Email quote generation
- ⭐ Customer reviews & ratings

---

## 📧 Support

For issues, feature requests, or suggestions, please open an [Issue](https://github.com/Devika584/kashta-kalaa/issues).

---

**Made with ❤️ for carpenters and furniture makers worldwide.**
