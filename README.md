# Genie Web Automation (Java + Cucumber BDD)

End-to-end web otomasyon projesi.  
Selenium + Cucumber (BDD) + JUnit 5 + Maven ve **Page Object Model (POM)** kullanır.

> **Kapsam**  
> - Anasayfa açılış & temel UI kontrolleri  
> - **Explore** sayfasına geçiş & içerik doğrulamaları  
> - **Grok** asistan kartını doğrulama & detay sayfasını açma

---

## 🔧 Tech Stack
- Java 17  
- Selenium 4  
- Cucumber BDD (JUnit Platform)  
- Maven  
- Page Object Model (POM)


## ✅ Senaryolar
### 1) Home page smoke
- Site açılır (`https://chatbotai.com/`)
- “Home page element control”  
  - **New Chat** butonu tıklanabilir mi? (id: `chat-sidebar-new-chat-button`)  
  - **“What can I help with?”** başlığı görünüyor mu?

### 2) Explore & Grok akışı
- Explore butonuna tıkla (id: `chat-sidebar-nav-item-button-Explore`)
- **Explore** sayfasında mıyız? (URL `/ai-chat` + başlık **“Explore Assistants”**)  
- Explore element control  
  - Intro metni: _“Discover smart assistants designed to simplify every part of your life.”_  
  - **Grok** kartı görünüyor mu? (id: `assistant-card-link-grok`)
- **Grok** kartına tıkla → **Grok** detay sayfası yüklendi mi? (URL `/ai-chat/grok` veya başlıkta “Grok”)
