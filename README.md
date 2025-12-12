# ⭐ Star Rating Demo

Sternchenbewertung mit **Spring Boot**, **Thymeleaf** und **purem CSS** – keine externen Libraries!

## 🚀 Quick Start

```bash
# 1. Projekt starten
./mvnw spring-boot:run

# 2. Browser öffnen
open http://localhost:8080
```

## 📁 Projektstruktur

```
star-rating-demo/
├── src/main/java/de/javafleet/rating/
│   ├── StarRatingApplication.java      # Main-Klasse
│   └── controller/
│       └── RatingController.java       # Form-Handling
├── src/main/resources/
│   ├── application.properties
│   ├── static/css/
│   │   └── star-rating.css            # Der CSS-Magic ✨
│   └── templates/
│       ├── rating.html                 # Hauptseite
│       └── fragments/
│           └── rating.html             # Wiederverwendbares Fragment
└── pom.xml
```

## 🎯 Features

- ✅ **Pure CSS** – Keine Icon-Libraries, keine JS-Dependencies
- ✅ **Interaktive Hover-Effekte** – Rein mit CSS Selektoren
- ✅ **Thymeleaf Fragment** – Einmal definieren, überall nutzen
- ✅ **Zwei Modi** – Editierbar + Readonly (für Durchschnittswerte)
- ✅ **Accessibility** – ARIA-Labels, Keyboard-Navigation
- ✅ **Responsive** – Funktioniert auf Mobile

## 🔧 Fragment verwenden

```html
<!-- Editierbar (User kann klicken) -->
<div th:replace="~{fragments/rating :: stars('fieldName', ${value}, false)}"></div>

<!-- Readonly (nur Anzeige) -->
<div th:replace="~{fragments/rating :: stars('average', 4, true)}"></div>
```

**Parameter:**
| Parameter | Typ | Beschreibung |
|-----------|-----|--------------|
| `fieldName` | String | Name für das Formularfeld |
| `value` | Integer | Aktueller Wert (0-5) |
| `readonly` | Boolean | `true` = nur Anzeige |

## 🎨 CSS anpassen

Die Sternfarben sind in `star-rating.css` definiert:

```css
/* Inaktiv (grau) */
.star-rating label { color: #ddd; }

/* Hover (helles Gold) */
.star-rating label:hover { color: #ffdb4d; }

/* Ausgewählt (Gold) */
.star-rating input:checked ~ label { color: #ffc107; }
```

## 📚 Mehr erfahren

Ausführlicher Blogpost mit allen Erklärungen:  
👉 [java-developer.online](https://java-developer.online)

---

*Erstellt von Elyndra Valen @ Java Fleet Systems Consulting*
