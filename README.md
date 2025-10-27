# Genie Web Automation (Java + Cucumber BDD)

End-to-end web UI automation project.  
The framework is built using Selenium, Cucumber (BDD), JUnit 5, Maven, and the **Page Object Model (POM)** design pattern.

> **Scope:**  
> - Homepage loading and key UI validations  
> - Navigation to the **Explore** page and verification of its content  
> - Validation of the **Grok** assistant card and opening its detail page

---

## 🔧 Tech Stack
- Java 17  
- Selenium 4  
- Cucumber BDD (JUnit Platform)  
- Maven  
- Page Object Model (POM)

---

## ✅ Test Scenarios

### 1) Home Page Smoke Test
- Open the website (`https://chatbotai.com/`)
- Perform **Home Page Element Control**:
  - Check if the **New Chat** button is clickable
  - Verify that the title text **“What can I help with?”** is displayed

---

### 2) Explore & Grok Flow
- Click on the **Explore** navigation button
- Verify that the **Explore** page is loaded (URL starts with `/ai-chat` and the page header is **“Explore Assistants”**)  
- Perform **Explore Page Element Control**:
  - Validate the intro text: _“Discover smart assistants designed to simplify every part of your life.”_
  - Verify that the **Grok** assistant card is visible
- Click the **Grok** assistant card → confirm that the Grok details page is opened  
  - Validate using URL (`/ai-chat/grok`) or page content containing **Grok** information

