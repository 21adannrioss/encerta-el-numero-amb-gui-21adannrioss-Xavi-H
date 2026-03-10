# 🎯 Encerta el número amb GUI

Projecte desenvolupat per al **Mòdul 0485 – Programació**  
Activitat **A47 – Llibreries de classes fonamentals (RA6-RA5)**

Aplicació desenvolupada amb **Kotlin** i **JavaFX** que implementa el joc clàssic d'endevinar un número aleatori amb una **interfície gràfica d’usuari (GUI)** seguint el patró **MVC (Model - Vista - Controlador)**.

---

# 📌 Descripció del projecte

L'aplicació proposa a l'usuari endevinar un número aleatori generat pel sistema dins d'un rang determinat.

L'usuari disposa d'un **nombre limitat d'intents** per encertar-lo.

Després de cada intent, l'aplicació indicarà si el número introduït és:

- 🔼 **Major** que el número secret
- 🔽 **Menor** que el número secret
- ✅ **Correcte**

Si s'encerta el número o s'esgoten els intents, el joc finalitza i permet **tornar a començar una nova partida**.

L'aplicació només es pot tancar **tancant la finestra del programa**.

---

# 🕹️ Funcionament del joc

### Vista login:
![Vista login Jugador.png](imagenes%20Readme/Vista%20login%20Jugador.png)
## Vista Joc:
![ImatgeJoc.png](imagenes%20Readme/ImatgeJoc.png)

---
## 📦 Model

Conté les estructures de dades de l'aplicació.

Funcionalitats principals:

- ENUM per gestionar el **mode clar / mode fosc**
- Classe Jugador que guarda **la puntuació i el nom**
- Llista de jugadors que guarda els diferents jugadors amb les seves respectives dades
- Classe Partida que guarda els paraemtres com el valor mínimi màxim acceptat, el némero random i l'historial dels números jugats.

## ⚙️ Tecnologies utilitzades

- Kotlin
- JavaFX
- Gradle
- IntelliJ IDEA

## 🚀 Execució del projecte

- **Clonar** el repositori: git clone <repository-url>
- Obrir el projecte amb IntelliJ IDEA
- Executar la funció **main** del projecte.

## 👥 Autors

Projecte desenvolupat en parella per a l'activitat A47 del mòdul Programació (0485).
Alumnes:
- Xavi Hurtado Picón
- Adan Elouadah de Ríos