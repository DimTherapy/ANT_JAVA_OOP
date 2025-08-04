# Java OOP Project – Ant Simulation

Dieses Projekt wurde im Rahmen mehrerer Praktika (Lab 1–4) an der HAW Hamburg entwickelt. Es demonstriert ein vollständiges, objektorientiertes Softwaresystem mit grafischer Benutzeroberfläche, Szenendarstellung und strukturiertem Klassendesign.

## 🔧 Projektbeschreibung

Das zentrale Ziel des Projekts war es, ein komplexes **Tiermodell** (hier: Ameise) grafisch zu modellieren und dabei fortgeschrittene OOP-Prinzipien sowie GUI-Techniken umzusetzen.

Die Software besteht aus vier Entwicklungsphasen (Labs):

---

## 📚 Inhalte der vier Laboraufgaben

### ✅ Lab 1: Grundlagen & Modellierung
- Erstellung eines Grafikprogramms mit `JFrame` und `paintComponent`
- Modularisierung des Tiers in einzelne Klassen (z. B. Kopf, Bein, Antenne usw.)
- Implementierung eines **UML-Klassendiagramms**
- Verwendung von `drawAt(int left, int bottom)`-Methoden zur positionsunabhängigen Darstellung
- Anwendung von **Komposition** (z. B. Körper besitzt Beine)

### ✅ Lab 2: Szenenaufbau & Vererbung
- Aufbau einer Szene mit mehreren Tieren (z. B. ArrayList von `Ant`-Objekten)
- Einführung von **Vererbung** (z. B. `Leg` als Oberklasse für `FrontLeg`, `BackLeg`)
- Anwendung von **Interfaces** (z. B. `LocatedRectangle` zur Kollisionsprüfung)
- **Zufallsvariationen** durch `RandomNumber.between(min, max)`

### ✅ Lab 3: GUI-Interaktion
- Aufbau einer **grafischen Benutzeroberfläche** mit Buttons, Slidern, Labels etc.
- Benutzerinteraktionen verändern Darstellung in Echtzeit
- GUI-Kommunikation über `actionPerformed()` → `Scene` → `Ant`-Objekte
- Dynamisches Zeichnen durch `repaint()`- und `revalidate()`-Mechanismen

### ✅ Lab 4: Design Patterns – Decorator
- Anwendung des **Decorator Pattern**, um visuelle Erweiterungen modular umzusetzen:
  - z. B. verschiedene Augenfarben, Accessoires, Gesichtsfarben
- Darstellung aller möglichen Kombinationen nebeneinander in der Szene
- Diskussion der Schwierigkeiten bei einer hypothetischen C-Implementierung

---

## 🧠 OOP-Konzepte im Projekt

- **Vererbung**: Gemeinsame Eigenschaften über Oberklassen ausgelagert  
- **Komposition & Aggregation**: Tierobjekte bestehen aus modularen Bauteilen  
- **Polymorphie & Interfaces**: Einheitliche Schnittstellen für Interaktionen  
- **Zustandsänderung** über GUI mit **Ereignisgesteuerter Programmierung**

