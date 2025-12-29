# Hospital Management System 🏥

**Course:** Data Structures Term Project  
**Student ID:** 230316070  
**Language:** Java (JavaFX for GUI)

## 📖 Project Description
This project is a comprehensive **Hospital Management System** designed to handle patient intake, appointment scheduling, and emergency room (ER) triage. It utilizes various advanced data structures to ensure efficient data retrieval and prioritized processing of critical patients.

The system features a graphical user interface (GUI) built with **JavaFX**.

## 🏗️ Data Structures Used
Efficiency was the main priority. The following custom data structures were implemented:

* **Priority Queue (Binary Heap):** Used in the **Emergency Room (ER)**. Patients with higher severity scores (e.g., 10) are automatically prioritized over others, regardless of arrival time.
* **Stack:** Used for the **Undo** feature. Allows administrators to revert the last registration or appointment action instantly.
* **Linked List:** Implemented within the `Patient` class to store **Medical History**. Each visit is chained dynamically.
* **Queues (FIFO):** Used for standard **Doctor Waiting Lines**. Patients are treated in the order they arrive.
* **Hash Table / HashMap:** Used for **Registration & Search**. Provides O(1) instant access when searching for patients by ID.

## 🚀 Key Features
1.  **Patient Registration:** Captures patient details and assigns a Unique ID.
2.  **Smart Routing:** Automatically routes patients to **ER** (if critical) or specific **Department Queues** (if standard).
3.  **Visual Directory:** Real-time display of all departments, doctors, and their current waiting line lengths.
4.  **Search & History:** Instantly find patient records and view their full visit history list.
5.  **Undo Mechanism:** Mistaken entries can be reverted with a single click.

## 📷 Screenshots
*(Buraya ekran görüntülerini eklersen süper olur - Opsiyonel)*

## 🛠️ How to Run
1.  **Clone the repository:**
    ```bash
    git clone [https://github.com/USERNAME/REPO-NAME.git](https://github.com/USERNAME/REPO-NAME.git)
    ```
2.  **Open in IntelliJ IDEA.**
3.  **Setup JavaFX:** Ensure JavaFX library is added to the project structure / VM Options if necessary.
4.  **Run:** Execute `Launcher.java` located in `src/main/`.

---
