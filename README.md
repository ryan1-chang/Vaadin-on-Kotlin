# Vaadin-on-Kotlin Hello World 專案

這是一個使用 Vaadin 框架和 Kotlin 語言建立的簡單 Hello World 專案。

## 🚀 功能特色

- **現代化 UI**: 使用 Vaadin 24.3.0 建構響應式網頁介面
- **Kotlin 支援**: 完全使用 Kotlin 語言開發
- **Spring Boot 整合**: 基於 Spring Boot 3.2.0 框架
- **互動式介面**: 包含文字輸入框、按鈕和通知功能

## 📋 系統需求

- Java 17 或更高版本
- Gradle 8.0 或更高版本
- IntelliJ IDEA 或其他 Kotlin IDE（推薦）

## 🛠️ 安裝與執行

1. **複製專案**
   ```bash
   cd Vaadin-on-Kotlin
   ```

2. **執行應用程式**
   ```bash
   ./gradlew bootRun
   ```
   或在 Windows 上：
   ```bash
   gradlew.bat bootRun
   ```

3. **開啟瀏覽器**
   
   應用程式啟動後，開啟瀏覽器並前往：
   ```
   http://localhost:8080
   ```

## 📁 專案結構

```
Vaadin-on-Kotlin/
├── build.gradle.kts                    # Gradle 建構配置
├── src/
│   └── main/
│       ├── kotlin/
│       │   └── com/example/vaadinapp/
│       │       ├── VaadinKotlinApplication.kt    # 主應用程式類別
│       │       └── views/
│       │           └── HelloWorldView.kt         # Hello World 視圖
│       └── resources/
│           └── application.properties             # 應用程式配置
└── README.md                           # 專案說明文件
```

## 🎯 應用程式功能

- **歡迎頁面**: 顯示 Vaadin-on-Kotlin Hello World 標題
- **姓名輸入**: 使用者可以輸入自己的姓名
- **互動按鈕**: 點擊「打招呼」按鈕顯示個人化問候語
- **鍵盤支援**: 支援 Enter 鍵快速觸發按鈕
- **通知系統**: 顯示操作成功或錯誤訊息

## 🔧 開發說明

### 主要元件

1. **VaadinKotlinApplication.kt**: Spring Boot 應用程式進入點
2. **HelloWorldView.kt**: 主要的 Vaadin 視圖，包含所有 UI 邏輯

### 技術棧

- **前端**: Vaadin Flow (Java/Kotlin)
- **後端**: Spring Boot 3.2.0
- **語言**: Kotlin 1.9.20
- **建構工具**: Gradle with Kotlin DSL

## 📚 學習資源

- [Vaadin 官方文檔](https://vaadin.com/docs)
- [Kotlin 官方指南](https://kotlinlang.org/docs/)
- [Spring Boot 文檔](https://spring.io/projects/spring-boot)

## 🤝 貢獻

歡迎提交 Issue 和 Pull Request 來改善這個專案！

## 📄 授權

此專案採用 MIT 授權條款。
