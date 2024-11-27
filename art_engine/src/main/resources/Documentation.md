# Dokumentacja Silnika Gier 2D

## Wprowadzenie

**ArtEngine** to wszechstronne narzędzie stworzone dla zaawansowanych programistów, oferujące dużą elastyczność w projektowaniu i implementacji gier 2D. Napisany w Kotlinie, łączy nowoczesne techniki programistyczne z klasycznymi rozwiązaniami z dziedziny tworzenia gier.

### Główne cechy silnika

- **System obiektów gry (GameObject)**: Wsparcie dla fizyki, kolizji, animacji i logiki gry.
- **Zarządzanie scenami (SceneManager)**: Obsługa wieloscenowej struktury gier, z automatycznym ładowaniem scen.
- **Silnik animacji**: Płynne animacje działające w stałym tempie (60 klatek na sekundę).
- **Silnik fizyki**: Obsługa sił takich jak grawitacja, tarcie i odbicia, z możliwością personalizacji zachowania obiektów.
- **Obsługa dźwięku**: Możliwość odtwarzania jednorazowych dźwięków oraz zarządzanie aktywnymi efektami dźwiękowymi.
- **Kamera**: Dynamiczne przesuwanie widoku na podstawie położenia kamery i pozycji obiektów w scenie.
- **Personalizacja renderowania**: Możliwość manipulacji kolejnością renderowania i dopasowania widoku gry do potrzeb.

### Kto może korzystać z silnika?

Silnik został zaprojektowany z myślą o deweloperach, którzy chcą mieć pełną kontrolę nad swoją grą i cenią sobie możliwość dostosowania mechanik. Idealnie nadaje się do projektów indie, prototypowania, a nawet większych gier 2D.

### Podstawowe założenia

- **Prostota integracji**: Każda klasa i moduł są zoptymalizowane pod kątem łatwego użycia w kodzie gry.
- **Rozszerzalność**: Deweloper może modyfikować lub rozszerzać funkcjonalności, aby dopasować je do specyfiki swojej gry.
- **Wydajność**: Kod jest zoptymalizowany, by działać płynnie na różnych platformach i przy dużej liczbie obiektów na ekranie.

---
## Obiekt **game** i klasa **Engine**

Główny obiekt **game** jest stworzony z klasy Engine i tworzy podstawę silnika. Klasa Engine odpowiada za inicjalizację komponentów, kontrolowanie pętli gry i synchronizację klatek.


### Właściwości

- **window: GameWindow**
```
Główne okno gry, odpowiedzialne za renderowanie scen.
```
- **refreshRate: Long**
```
Liczba klatek na sekundę (FPS), z domyślną wartością 144. Można ją zmieniać w zależności od potrzeb gry.
```
- **deltaTime: Double (Tylko do odczytu)**
```
Czas, jaki upłynął od ostatniej klatki w sekundach. Przydatne do synchronizacji ruchu i animacji.
```


### Funkcje
- **run()**
```
Rozpoczyna działanie silnika:
    Przygotowuje okno gry (window.prepare()).
    Inicjalizuje menedżera scen (sceneManager.init()).
    Uruchamia główną pętlę gry (loop()).
```
- **exit()**
```
Zamyka aplikację.
```
- **loop() (Prywatna)**
```
Główna pętla gry odpowiedzialna za:
Obliczanie czasu między klatkami (deltaTime).
Wywoływanie metod aktualizacji (earlyUpdate, update, lateUpdate) dla aktywnych scen.
Czyszczenie krótkich zdarzeń wejścia przez inputManager.
Renderowanie grafiki za pomocą gameCanvas.repaint().
Synchronizację klatek zgodnie z refreshRate, wykorzystując Thread.sleep().
```

### Przykład użycia
```
fun main() {
    game.refreshRate = 120
    game.run()
}
```
```
fun internalFunction() {
    val slideDistance = game.deltaTime * 4f
    y += slideDistance
}
```


## Klasa **GameWindow**

Klasa `GameWindow` dziedziczy po `JFrame` i jest odpowiedzialna za tworzenie oraz zarządzanie głównym oknem gry. Obsługuje tryb pełnoekranowy, ustawienia okna i integrację z systemem wejścia użytkownika.

### Właściwości

- **fullScreen: Boolean**
```kotlin
Określa, czy okno gry ma być uruchomione w trybie pełnoekranowym. Domyślnie `false`.
```

- **windowWidth: Int**
```kotlin
Szerokość okna gry w pikselach. Domyślnie ustawiona na 800.
```

- **windowHeight: Int**
```kotlin
Wysokość okna gry w pikselach. Domyślnie ustawiona na 600.
```

- **icon: BufferedImage**
```kotlin
Ikona okna gry ładowana z zasobów aplikacji (domyślnie z pliku `/icon.png`).
```

---

### Funkcje

- **prepare()**
```kotlin
Przygotowuje okno gry do wyświetlania. Wykonuje następujące operacje:
- Ustawia ikonę okna (`iconImage`).
- Dodaje `gameCanvas` jako zawartość okna.
- Rejestruje `inputManager` do obsługi zdarzeń wejścia z `gameCanvas`.
- Konfiguruje opcje zamknięcia okna (`EXIT_ON_CLOSE`) oraz właściwości okna (`isResizable = false`).
- W trybie pełnoekranowym ustawia `isUndecorated = true` oraz rozmiar okna na rozdzielczość ekranu.
- Ustawia rozmiar okna na wartość `windowWidth` i `windowHeight`.
```

- **init()**
```kotlin
Inicjalizuje okno gry i wyświetla je. W zależności od trybu pełnoekranowego:
- Dla trybu pełnoekranowego (`fullScreen = true`), przełącza okno w tryb pełnoekranowy przy użyciu `GraphicsDevice`.
- W trybie okienkowym dopasowuje rozmiar okna za pomocą `pack()`.
- Ustawia widoczność okna (`isVisible = true`).
```

---

### Przykład użycia

#### Tworzenie i konfiguracja okna gry:
```kotlin
// Ustawienia okna
game.window.title = "MyAwesomeGame"

game.window.fullScreen = true
game.window.windowWidth = 1024
game.window.windowHeight = 768
```

## Klasa **GameCanvas**

`GameCanvas` jest klasą renderującą w silniku, dziedziczącą po `JPanel`. Odpowiada za rysowanie elementów gry, takich jak obiekty, tło i kamery. Umożliwia również wyświetlanie licznika FPS.

### Właściwości

- **fpsCounter: Boolean**
```kotlin
Flaga określająca, czy licznik FPS ma być wyświetlany. Domyślnie `false`.
```

---

### Funkcje

- **paintComponent(graphics: Graphics)**
```kotlin
Nadpisuje metodę `paintComponent` z klasy `JPanel`. Odpowiada za renderowanie:
- Tła sceny (kolor lub obraz).
- Obiektów gry, sortowanych według `zIndex`.
- Nakładanie przezroczystości dla obiektów i tekstów.
- Przesunięcia rysowania na podstawie pozycji kamery.
- Licznika FPS, jeśli `fpsCounter` jest włączony.

Obsługuje różne typy obiektów gry, takie jak `GameObjectType.OBJECT` i `GameObjectType.TEXT`.
```

- **getPreferredSize(): Dimension**
```kotlin
Zwraca preferowany rozmiar panelu gry (domyślnie 800x600 pikseli).
```

---

### Szczegóły działania

1. **Rysowanie tła**  
   Jeżeli scena ma ustawiony kolor tła (`backgroundColor`), wypełnia całe okno. Jeśli scena zawiera obraz tła (`backgroundImage`), dopasowuje go do rozmiaru okna z zachowaniem proporcji.

2. **Rysowanie obiektów gry**  
   Obiekty gry są renderowane w kolejności `zIndex`, co pozwala na kontrolę warstw renderowania. Używane są właściwości `opacity` i `type` do kontrolowania przezroczystości i rodzaju rysowanych elementów.

3. **Obsługa kamery**  
   Pozycja kamery (`camera.x`, `camera.y`) wpływa na przesunięcie obiektów w scenie, symulując ruch widoku.

4. **Wyświetlanie FPS**  
   Jeśli flaga `fpsCounter` jest włączona, w lewym górnym rogu wyświetlana jest aktualna liczba klatek na sekundę.

---

### Przykład użycia

#### Aktywacja licznika FPS:
```kotlin
gameCanvas.fpsCounter = true
```

#### Renderowanie obiektów gry:
Nie wymaga ręcznej interakcji. `GameCanvas` automatycznie renderuje obiekty z aktywnej sceny w oparciu o ich konfigurację.

---

### Uwagi

- `paintComponent` wykorzystuje zaawansowane techniki renderowania, takie jak przezroczystość (`AlphaComposite`) i przesunięcia (`Graphics2D.translate`), aby obsługiwać dynamiczne sceny.
- Kamera wpływa na przesunięcia wszystkich renderowanych elementów w scenie.
- Licznik FPS opiera się na wartości `game.deltaTime`.


## Klasa **GameObject**

`GameObject` to podstawowy komponent w silniku gry, reprezentujący dowolny obiekt w scenie gry. Obsługuje fizykę, renderowanie, kolizje oraz zdarzenia użytkownika.

### Właściwości

- **name: String**
```kotlin
Nazwa obiektu gry, określona przy jego tworzeniu.
```

- **assignedGameScene: GameScene**
```kotlin
Scena, do której przypisany jest obiekt.
```

- **id: UUID**
```kotlin
Unikalny identyfikator obiektu gry.
```

- **type: GameObjectType**
```kotlin
Typ obiektu gry. Może przyjmować wartości `OBJECT` lub `TEXT`. Domyślnie `OBJECT`.
```

- **enabled: Boolean**
```kotlin
Określa, czy obiekt jest aktywny. Można go włączyć za pomocą `enable()` lub wyłączyć przez `disable()`.
```

- **physics: Physics**
```kotlin
Komponent fizyki przypisany do obiektu.
```

- **sprite: Sprite**
```kotlin
Komponent graficzny obiektu, odpowiedzialny za renderowanie.
```

- **text: Text**
```kotlin
Komponent tekstowy obiektu.
```

- **animation: AnimationManager**
```kotlin
Manager animacji przypisany do obiektu.
```

- **x, y: Double**
```kotlin
Współrzędne pozycji obiektu w przestrzeni gry.
```

- **width, height: Int**
```kotlin
Rozmiar obiektu w pikselach.
```

---

### Funkcje

- **enable()**
```kotlin
Aktywuje obiekt, ustawiając `enabled = true` i wywołując `onEnable()`.
```

- **disable()**
```kotlin
Dezaktywuje obiekt, ustawiając `enabled = false` i wywołując `onDisable()`.
```

- **destroy()**
```kotlin
Usuwa obiekt ze sceny, dezaktywuje go i wywołuje `onDestroy()`.
```

- **updateMouse()**
```kotlin
Aktualizuje pozycję myszy względem obiektu i wywołuje odpowiednie zdarzenia: `onMouseEnter()`, `onMouseOver()`, `onMouseLeave()`.
```

- **setAt[Location](xAxis: Double, yAxis: Double)**
```kotlin
Ustawia pozycję obiektu w różnych punktach:
- `setAtCenterOfPoint()` – na środku wskazanego punktu.
- `setAtTopOfPoint()` – na górze wskazanego punktu.
- `setAtBottomOfPoint()` – na dole wskazanego punktu.
- `setAtLeftOfPoint()` – po lewej stronie wskazanego punktu.
- `setAtRightOfPoint()` – po prawej stronie wskazanego punktu.
- `setAt[Top/Bottom][Left/Right]Corner()` – w jednym z rogów wskazanego punktu.
```

- **getDistanceTo(gameObject: GameObject): Double**
```kotlin
Oblicza odległość między środkiem bieżącego obiektu a środkiem innego obiektu.
```

---

### Przykład użycia

#### Tworzenie obiektu gry:
```kotlin
val gameObject = GameObject("Player", currentScene)
gameObject.x = 100.0
gameObject.y = 200.0
gameObject.width = 50
gameObject.height = 50
gameObject.enable()
```

#### Interakcja z obiektem:
```kotlin
if (gameObject.enabled) {
    println("Odległość do innego obiektu: " + gameObject.getDistanceTo(otherGameObject))
}
```

---

### Uwagi

- Klasa `GameObject` jest przeznaczona do dziedziczenia. Możesz nadpisać metody takie jak `onEnable()`, `onDestroy()`, `update()`, `onCollision()` itp., aby dostosować zachowanie obiektu.
- Upewnij się, że każdy obiekt jest przypisany do odpowiedniej sceny (`GameScene`), co umożliwia poprawne zarządzanie i renderowanie.


## Klasa **Animation**

`Animation` reprezentuje animację w silniku gry, zarządzając ścieżkami do klatek, prędkością FPS oraz synchronizacją wyświetlania animacji z aktualną klatką gry.

### Właściwości

- **name: String**
```kotlin
Nazwa animacji, wykorzystywana do jej identyfikacji.
```

- **parent: GameObject**
```kotlin
Obiekt gry, do którego przypisana jest animacja.
```

- **fpsRate: Int**
```kotlin
Prędkość animacji w klatkach na sekundę. Może być zmieniana dynamicznie.
```

- **initialFpsRate: Int**
```kotlin
Początkowa wartość FPS dla animacji.
```

---

### Funkcje

- **updateFrame()**
```kotlin
Aktualizuje klatkę animacji w zależności od upływu czasu. Jeśli czas od ostatniej aktualizacji przekroczył interwał klatki (obliczany na podstawie `fpsRate`), następuje przejście do kolejnej klatki.
- Pobiera ścieżkę do bieżącej klatki.
- Ładuje obraz przy pomocy `ImageIO.read()`.
- Przechodzi do kolejnej klatki lub resetuje licznik, gdy osiągnięto ostatnią.
```

- **setFramesPaths(mainPath: String, extension: String, lastFrame: Int)**
```kotlin
Ustawia ścieżki do klatek animacji:
- `mainPath`: Główny katalog lub prefiks dla klatek.
- `extension`: Rozszerzenie plików klatek (np. `.png`).
- `lastFrame`: Numer ostatniej klatki w animacji.
Generuje pełne ścieżki do wszystkich klatek, formatując je z użyciem czterocyfrowego zera wiodącego (np. `0001.png`).
```

---

### Szczegóły działania

1. **Obliczanie interwału klatki**
   Interwał między klatkami jest obliczany w nanosekundach na podstawie wartości `fpsRate`.

2. **Synchronizacja z czasem**
   `updateFrame()` sprawdza czas, który upłynął od ostatniej aktualizacji klatki. Jeśli upłynął wystarczający czas, ładowana jest nowa klatka.

3. **Dynamiczna zmiana FPS**
   Możesz zmieniać `fpsRate` animacji w locie, aby dostosować jej prędkość do bieżących wymagań gry.

---

### Przykład użycia

#### Tworzenie animacji:
```kotlin
val animation = Animation("WalkCycle", playerGameObject, 30)
animation.setFramesPaths("/animations/walk_", ".png", 10)
```

#### Aktualizacja animacji w pętli gry:
```kotlin
animation.updateFrame()
```

#### Dynamiczna zmiana FPS:
```kotlin
animation.fpsRate = 60
```

---

### Uwagi

- Ścieżki do klatek muszą być poprawnie skonfigurowane za pomocą `setFramesPaths()`, zanim animacja zostanie zaktualizowana.
- Metoda `updateFrame()` wykorzystuje ścieżki względne do zasobów projektu, co oznacza, że wymagane pliki muszą znajdować się w katalogu zasobów aplikacji.


## Klasa **Physics**

`Physics` to komponent fizyczny przypisany do obiektu gry (`GameObject`). Odpowiada za obliczenia związane z grawitacją, tarciem, kolizjami oraz ruchem.

### Właściwości

- **grounded: Boolean**
```kotlin
Określa, czy obiekt jest w kontakcie z podłożem.
```

- **enabled: Boolean**
```kotlin
Flaga włączająca lub wyłączająca fizykę dla obiektu.
```

- **static: Boolean**
```kotlin
Określa, czy obiekt jest statyczny. Obiekty statyczne nie ulegają zmianom pozycji ani kolizjom dynamicznym.
```

- **velocityX, velocityY: Double**
```kotlin
Prędkości obiektu w kierunku osi X i Y.
```

- **friction: Double**
```kotlin
Współczynnik tarcia, wpływający na zmniejszanie prędkości w czasie. Domyślna wartość: `0.99`.
```

- **mass: Double**
```kotlin
Masa obiektu, używana do obliczeń kolizji i grawitacji. Domyślna wartość: `0.2`.
```

- **bounciness: Double**
```kotlin
Współczynnik odbicia, określający, jak bardzo obiekt odbija się od innych.
```

- **gravity: Double**
```kotlin
Wartość przyspieszenia grawitacyjnego, domyślnie `9.8`.
```

---

### Funkcje

- **updatePhysics()**
```kotlin
Aktualizuje pozycję obiektu na podstawie jego prędkości, tarcia i grawitacji. Jeśli fizyka jest wyłączona lub obiekt jest statyczny, funkcja nie wykonuje żadnych działań.
```

- **addForce(forceX: Double, forceY: Double)**
```kotlin
Dodaje siłę do obiektu, wpływając na jego prędkość w osi X i Y.
```

- **updateCollisions(gameObjects: ConcurrentLinkedQueue<GameObject>)**
```kotlin
Sprawdza kolizje z innymi obiektami gry. Obsługuje:
- Rozpoczęcie kolizji (`onEnterCollision`).
- Aktualizację kolizji (`onCollision`).
- Zakończenie kolizji (`onLeaveCollision`).
Aktualizuje również status `grounded`, jeśli obiekt jest w kontakcie z podłożem.
```

- **collisionDurationWith(other: GameObject): Double**
```kotlin
Zwraca czas (w sekundach), przez jaki obiekt pozostaje w kolizji z innym obiektem.
```

- **resolveCollision(other: GameObject)**
```kotlin
Rozwiązuje kolizję z innym obiektem. Uwzględnia różne scenariusze:
- Kolizje statyczne (ustawianie pozycji obiektu i redukcja prędkości).
- Kolizje dynamiczne (obliczanie nowych prędkości na podstawie masy i prędkości obu obiektów).
```

---

### Szczegóły działania

1. **Ruch i grawitacja**
    - Prędkość w osi Y jest aktualizowana na podstawie wartości `gravity` i `mass`.
    - Tarcie (`friction`) wpływa na obniżanie prędkości w obu osiach.

2. **Kolizje**
    - Kolizje są wykrywane na podstawie prostokątów kolizyjnych obiektów (`isColliding()`).
    - Funkcja `updateCollisions()` zarządza cyklem życia kolizji: wykrywanie początku, aktualizacji i końca.

3. **Dynamiczne kolizje**
    - Podczas kolizji dynamicznej (`resolveCollision`) uwzględniane są wartości mas, prędkości i współczynnika odbicia obu obiektów.

---

### Przykład użycia

#### Inicjalizacja fizyki:
```kotlin
val physics = Physics(playerGameObject)
physics.enabled = true
physics.gravity = 9.8
physics.friction = 0.95
```

#### Dodanie siły do obiektu:
```kotlin
physics.addForce(10.0, -15.0) // Siła w osi X i Y
```

#### Aktualizacja fizyki w pętli gry:
```kotlin
physics.updatePhysics()
```

#### Obsługa kolizji:
```kotlin
physics.updateCollisions(scene.gameObjects)
if (physics.grounded) {
    println("Obiekt dotyka podłoża!")
}
```

---

### Uwagi

- Obiekty statyczne (`static = true`) nie ulegają ruchowi i nie wpływają na inne obiekty podczas kolizji.
- Wartości `mass` i `bounciness` mają kluczowe znaczenie przy obliczaniu kolizji dynamicznych.
- Aby poprawnie działała funkcja kolizji, wszystkie obiekty muszą mieć zdefiniowane wymiary (`width` i `height`).


## Klasa **Sprite**

`Sprite` to komponent graficzny przypisany do obiektu gry (`GameObject`). Odpowiada za przechowywanie i rysowanie obrazu (`BufferedImage`) dla danego obiektu na ekranie.

### Właściwości

- **sprite: BufferedImage?**
```kotlin
Aktualny obraz przypisany do obiektu. Może być `null`, jeśli nie ustawiono żadnego obrazu.
```

- **defaultSprite: BufferedImage?**
```kotlin
Domyślny obraz przypisany do obiektu. Używany jako kopia zapasowa dla `sprite`.
```

- **zIndex: Int**
```kotlin
Wartość określająca kolejność rysowania obiektu. Wyższe wartości są rysowane później, nakładając się na obiekty z niższym `zIndex`.
```

- **opacity: Float**
```kotlin
Przezroczystość obrazu, od `0.0f` (całkowicie przezroczysty) do `1.0f` (całkowicie nieprzezroczysty). Domyślna wartość: `1.0f`.
```

---

### Funkcje

- **set(path: String, width: Int, height: Int, zIndex: Int = 0)**
```kotlin
Ładuje obraz z podanej ścieżki i przypisuje go jako `sprite` i `defaultSprite`. Dodatkowo ustawia wymiary i `zIndex` obiektu.
- `path`: Ścieżka do pliku obrazu.
- `width`: Szerokość obiektu w pikselach.
- `height`: Wysokość obiektu w pikselach.
- `zIndex`: Opcjonalna wartość kolejności rysowania. Domyślna wartość: `0`.
```

- **draw(graphic: Graphics)**
```kotlin
Rysuje obraz na ekranie w aktualnej pozycji obiektu (`parent.x`, `parent.y`) z uwzględnieniem jego wymiarów (`parent.width`, `parent.height`).
Jeśli `sprite` jest `null`, metoda nie wykonuje żadnej operacji.
```

---

### Szczegóły działania

1. **Ładowanie obrazów**
    - Obrazy są ładowane przy użyciu `ImageIO.read()` z podanej ścieżki. Jeśli plik obrazu nie istnieje, metoda `set()` wypisze stos błędów (`e.printStackTrace()`).

2. **Rysowanie**
    - Obraz jest rysowany w aktualnej pozycji obiektu. Przezroczystość (`opacity`) nie jest obsługiwana bezpośrednio w tej wersji, ale może być uwzględniona w przyszłości.

3. **Porządkowanie warstw**
    - Wartość `zIndex` umożliwia kontrolę nad kolejnością rysowania obiektów. Elementy z wyższym `zIndex` są rysowane później, co pozwala na tworzenie efektów nakładania.

---

### Przykład użycia

#### Inicjalizacja sprite'a:
```kotlin
val sprite = Sprite(playerGameObject)
sprite.set("/sprites/player.png", 64, 64, zIndex = 10)
```

#### Rysowanie w pętli gry:
```kotlin
sprite.draw(graphics)
```

#### Zmiana przezroczystości:
```kotlin
sprite.opacity = 0.5f // Ustawia półprzezroczysty sprite
```

---

### Uwagi

- Obrazy powinny znajdować się w katalogu zasobów projektu, aby metoda `set()` mogła poprawnie je załadować.
- Wymiary obiektu (`width` i `height`) są aktualizowane automatycznie podczas ładowania obrazu.
- Użycie `zIndex` wymaga sortowania obiektów w scenie przed ich rysowaniem.


## Klasa **Text**

`Text` to komponent tekstowy przypisany do obiektu gry (`GameObject`). Obsługuje renderowanie tekstu, style przepełnienia, wyrównanie oraz różne opcje wizualne.

### Właściwości

- **text: String**
```kotlin
Treść tekstu do wyświetlenia.
```

- **zIndex: Int**
```kotlin
Wartość określająca kolejność rysowania obiektu tekstowego. Wyższe wartości są rysowane później.
```

- **opacity: Float**
```kotlin
Przezroczystość tekstu, od `0.0f` (całkowicie przezroczysty) do `1.0f` (całkowicie nieprzezroczysty). Domyślna wartość: `1.0f`.
```

- **color: Color?**
```kotlin
Kolor tekstu. Może być `null`, jeśli nie ustawiono wartości.
```

- **stroke: BasicStroke?**
```kotlin
Obrys tekstu. Domyślnie brak obrysu (`null`).
```

- **font: Font?**
```kotlin
Czcionka używana do renderowania tekstu. Domyślnie brak czcionki (`null`).
```

- **overflowStyle: TextOverflowStyle**
```kotlin
Styl przepełnienia tekstu, domyślnie `TextOverflowStyle.WRAP`. Opcje:
- `CLIP`: Przycina tekst do obszaru obiektu.
- `TRUNCATE`: Skraca tekst i dodaje `...`, jeśli nie mieści się w obszarze.
- `RESIZE`: Zmniejsza rozmiar czcionki, aby zmieścić tekst.
- `WRAP`: Zawija tekst na kolejne linie.
```

- **horizontalAlignment: HorizontalAlignment**
```kotlin
Poziome wyrównanie tekstu. Opcje:
- `LEFT`: Wyrównanie do lewej.
- `CENTER`: Wyśrodkowanie.
- `RIGHT`: Wyrównanie do prawej.
```

- **verticalAlignment: VerticalAlignment**
```kotlin
Pionowe wyrównanie tekstu. Opcje:
- `TOP`: Wyrównanie do góry.
- `MIDDLE`: Wyśrodkowanie.
- `BOTTOM`: Wyrównanie do dołu.
```

---

### Funkcje

- **set(...)**
```kotlin
Konfiguruje właściwości tekstu i przypisuje je do obiektu.
- `text`: Treść tekstu.
- `width`, `height`: Wymiary obiektu tekstowego.
- `color`: Kolor tekstu.
- `stroke`: Obrys tekstu.
- `font`: Czcionka tekstu.
- `overflowStyle`: Styl przepełnienia tekstu.
- `horizontalAlignment`: Poziome wyrównanie tekstu.
- `verticalAlignment`: Pionowe wyrównanie tekstu.
- `zIndex`: Kolejność rysowania tekstu.
```

- **draw(graphics: Graphics)**
```kotlin
Rysuje tekst na ekranie z uwzględnieniem stylów, wyrównania i przepełnienia.
- Wykorzystuje właściwości `overflowStyle`, `horizontalAlignment` oraz `verticalAlignment` do kontrolowania renderowania.
- Przeciążenie metod rysowania obsługuje różne style przepełnienia, takie jak przycinanie (`CLIP`), skracanie (`TRUNCATE`), zmiana rozmiaru (`RESIZE`) czy zawijanie (`WRAP`).
```

---

### Szczegóły działania

1. **Styl przepełnienia**
    - `CLIP`: Przycina tekst do wymiarów obiektu.
    - `TRUNCATE`: Skraca tekst i dodaje `...`.
    - `RESIZE`: Zmniejsza rozmiar czcionki w celu dopasowania do obszaru.
    - `WRAP`: Zawija tekst na nowe linie.

2. **Wyrównanie**
    - `horizontalAlignment` i `verticalAlignment` określają, gdzie tekst jest rysowany wewnątrz obiektu.

3. **Opcje wizualne**
    - Możesz ustawić kolor, obrys (`stroke`) oraz czcionkę (`font`) dla tekstu.

---

### Przykład użycia

#### Inicjalizacja komponentu tekstowego:
```kotlin
val text = Text(gameObject)
text.set(
    text = "Hello, World!",
    width = 200,
    height = 50,
    color = Color.BLACK,
    stoke = BasicStroke(1.5f),
    font = Font("Arial", Font.BOLD, 18),
    overflowStyle = TextOverflowStyle.TRUNCATE,
    horizontalAlignment = HorizontalAlignment.CENTER,
    verticalAlignment = VerticalAlignment.MIDDLE
)
```

#### Rysowanie w pętli gry:
```kotlin
text.draw(graphics)
```

---

### Uwagi

- Wymiary obiektu (`width` i `height`) muszą być ustawione przed rysowaniem tekstu.
- `TextOverflowStyle.WRAP` może wymagać większego obszaru, aby poprawnie zawinąć cały tekst.
- `draw()` automatycznie dostosowuje pozycję tekstu do ustawionego wyrównania i stylu przepełnienia.


## Klasa **EventEmitter**

`EventEmitter` to generatywna klasa obsługująca wzorzec obserwatora. Umożliwia rejestrowanie, usuwanie oraz wywoływanie zdarzeń dla wielu nasłuchiwaczy.

### Właściwości

- **listeners: MutableList<EventListener<T>>**
```kotlin
Lista funkcji-nasłuchiwaczy (`EventListener<T>`) zarejestrowanych do odbioru zdarzeń. Każdy nasłuchiwacz jest funkcją przyjmującą jeden argument typu `T`.
```

---

### Funkcje

- **subscribe(listener: EventListener<T>)**
```kotlin
Dodaje funkcję-nasłuchiwacza do listy nasłuchiwaczy.
- `listener`: Funkcja lambda, która zostanie wywołana przy zdarzeniu.
Przykład:
eventEmitter.subscribe { event -> println("Otrzymano zdarzenie: $event") }
```

- **unsubscribe(listener: EventListener<T>)**
```kotlin
Usuwa funkcję-nasłuchiwacza z listy nasłuchiwaczy.
- `listener`: Funkcja lambda, która wcześniej została zarejestrowana.
```

- **emit(event: T)**
```kotlin
Wywołuje wszystkie funkcje-nasłuchiwacze zarejestrowane dla danego zdarzenia.
- `event`: Zdarzenie przekazywane do nasłuchiwaczy.
Przykład:
eventEmitter.emit("Zdarzenie 1")
```

---

### Szczegóły działania

1. **Rejestrowanie nasłuchiwaczy**
    - Metoda `subscribe()` dodaje nasłuchiwacz do listy `listeners`.

2. **Usuwanie nasłuchiwaczy**
    - Metoda `unsubscribe()` usuwa nasłuchiwacza z listy, jeśli ten wcześniej został zarejestrowany.

3. **Wywoływanie zdarzeń**
    - Metoda `emit()` iteruje przez listę nasłuchiwaczy i wywołuje każdy z nich, przekazując im zdarzenie.

---

### Przykład użycia

#### Tworzenie instancji `EventEmitter`:
```kotlin
val eventEmitter = EventEmitter<String>()
```

#### Rejestrowanie nasłuchiwaczy:
```kotlin
val listener: EventListener<String> = { event -> println("Otrzymano zdarzenie: $event") }
eventEmitter.subscribe(listener)
```

#### Wywoływanie zdarzeń:
```kotlin
eventEmitter.emit("Hello, World!")
```

#### Usuwanie nasłuchiwacza:
```kotlin
eventEmitter.unsubscribe(listener)
```

---

### Uwagi

- `EventEmitter` działa z dowolnym typem danych `T`, dzięki czemu można go używać do obsługi różnorodnych zdarzeń.
- Upewnij się, że wszystkie nieużywane nasłuchiwacze są usuwane przy użyciu `unsubscribe()`, aby uniknąć wycieków pamięci.


## Klasa **GameCamera**

`GameCamera` to klasa reprezentująca kamerę w grze. Kamera umożliwia kontrolowanie widoku sceny i jej pozycji względem okna gry.

### Właściwości

- **gameScene: GameScene**
```kotlin
Scena gry, z którą powiązana jest kamera.
```

- **id: UUID**
```kotlin
Unikalny identyfikator kamery.
```

- **enabled: Boolean**
```kotlin
Określa, czy kamera jest aktywna. Domyślna wartość: `false`.
```

- **x: Int**
```kotlin
Pozycja kamery w osi X.
```

- **y: Int**
```kotlin
Pozycja kamery w osi Y.
```

---

### Funkcje

- **enable()**
```kotlin
Aktywuje kamerę, ustawiając `enabled = true`.
```

- **disable()**
```kotlin
Dezaktywuje kamerę, ustawiając `enabled = false`.
```

- **getCenterPoint(): Pair<Double, Double>**
```kotlin
Zwraca współrzędne środka kamery jako parę `(centerX, centerY)`.
```

- **getLeftPosition(): Double**
```kotlin
Zwraca pozycję lewej krawędzi kamery w osi X.
```

- **getRightPosition(): Double**
```kotlin
Zwraca pozycję prawej krawędzi kamery w osi X, uwzględniając szerokość okna gry.
```

- **getTopPosition(): Double**
```kotlin
Zwraca pozycję górnej krawędzi kamery w osi Y.
```

- **getBottomPosition(): Double**
```kotlin
Zwraca pozycję dolnej krawędzi kamery w osi Y, uwzględniając wysokość okna gry.
```

---

### Szczegóły działania

1. **Aktywacja i dezaktywacja kamery**
    - Kamera musi być aktywowana (`enable()`) przed użyciem w renderowaniu sceny.

2. **Obliczenia pozycji**
    - Właściwości `getLeftPosition`, `getRightPosition`, `getTopPosition` i `getBottomPosition` są dynamicznie obliczane na podstawie pozycji kamery i rozmiaru okna gry.

3. **Środek kamery**
    - Metoda `getCenterPoint` pozwala uzyskać aktualne współrzędne środka kamery.

---

### Przykład użycia

#### Tworzenie i aktywacja kamery:
```kotlin
val camera = GameCamera(currentScene)
camera.x = 100
camera.y = 200
camera.enable()
```

#### Pobieranie pozycji kamery:
```kotlin
val center = camera.getCenterPoint()
println("Środek kamery: (${center.first}, ${center.second})")
```

#### Ustawienie dolnej krawędzi jako granicy renderowania:
```kotlin
val bottomEdge = camera.getBottomPosition()
println("Dolna krawędź kamery: $bottomEdge")
```

---

### Uwagi

- Kamera jest powiązana z konkretną sceną, co umożliwia precyzyjne kontrolowanie widoku w danej scenie.
- Wartości pozycji są określone w układzie współrzędnych gry, co pozwala na łatwą integrację z innymi elementami renderowania.


## Klasa **GameScene**

`GameScene` reprezentuje scenę gry, która zawiera obiekty, kamery, tło oraz zarządza logiką gry w jej obrębie.

### Właściwości

- **name: String**
```kotlin
Nazwa sceny, używana do identyfikacji.
```

- **id: UUID**
```kotlin
Unikalny identyfikator sceny.
```

- **initialized: Boolean**
```kotlin
Flaga wskazująca, czy scena została zainicjalizowana. Domyślna wartość: `false`.
```

- **enabled: Boolean**
```kotlin
Określa, czy scena jest aktywna. Może być zmieniana za pomocą `enable()` i `disable()`.
```

- **mainCamera: GameCamera**
```kotlin
Główna kamera powiązana z tą sceną.
```

- **backgroundColor: Color**
```kotlin
Kolor tła sceny. Domyślna wartość: `Color.WHITE`.
```

- **backgroundImage: String?**
```kotlin
Ścieżka do obrazu tła sceny. Domyślnie `null`.
```

- **gameObjects: ConcurrentLinkedQueue<GameObject>**
```kotlin
Lista obiektów gry przypisanych do sceny.
```

- **soundManager: SoundManager**
```kotlin
Menedżer dźwięków obsługujący efekty dźwiękowe i muzykę w scenie.
```

---

### Funkcje

- **flagInitializationDone()**
```kotlin
Ustawia flagę `initialized` na `true`, oznaczając, że scena została zainicjalizowana.
```

- **enable()**
```kotlin
Aktywuje scenę po zakończeniu jej inicjalizacji.
```

- **disable()**
```kotlin
Dezaktywuje scenę i wywołuje metodę `onDisable()`.
```

- **onInit()**
```kotlin
Metoda do nadpisania w celu dodania logiki inicjalizacji sceny. Wywoływana podczas tworzenia sceny.
```

- **onEnable()**
```kotlin
Metoda do nadpisania w celu dodania logiki wykonywanej podczas aktywacji sceny.
```

- **onDisable()**
```kotlin
Metoda do nadpisania w celu dodania logiki wykonywanej podczas dezaktywacji sceny.
```

- **earlyUpdate(), update(), lateUpdate()**
```kotlin
Metody do nadpisania w celu dodania logiki aktualizacji sceny w odpowiednich etapach cyklu gry.
```

- **createObject(...)**
```kotlin
Tworzy nowy obiekt gry na podstawie klasy, nazwy oraz pozycji.
- `name`: Nazwa obiektu.
- `clazz`: Klasa obiektu gry (typ `KClass<T>`).
- `x`, `y`: Początkowa pozycja obiektu w układzie współrzędnych.
- `enable`: Czy obiekt ma być aktywowany po stworzeniu. Domyślnie `true`.
Zwraca instancję obiektu gry.
```

- **getGameObject(name: String): GameObject?**
```kotlin
Zwraca obiekt gry o podanej nazwie, jeśli istnieje w scenie.
```

- **removeObject(gameObject: GameObject)**
```kotlin
Usuwa obiekt gry z listy `gameObjects`.
```

- **earlyUpdateScene()**
```kotlin
Aktualizuje obiekty sceny w fazie `earlyUpdate`. Obsługuje kolizje, fizykę, animacje oraz interakcje myszy.
```

- **updateScene()**
```kotlin
Aktualizuje logikę obiektów w fazie `update`.
```

- **lateUpdateScene()**
```kotlin
Aktualizuje logikę obiektów w fazie `lateUpdate`.
```

---

### Szczegóły działania

1. **Obsługa cyklu gry**
    - `earlyUpdateScene`, `updateScene` i `lateUpdateScene` obsługują odpowiednie etapy cyklu gry, w tym fizykę, kolizje, animacje oraz interakcje.

2. **Zarządzanie obiektami**
    - `createObject` umożliwia dynamiczne tworzenie obiektów w scenie.
    - `removeObject` pozwala usuwać obiekty ze sceny.

3. **Inicjalizacja**
    - Scena może zostać aktywowana dopiero po zakończeniu inicjalizacji za pomocą `flagInitializationDone`.

---

### Przykład użycia

#### Tworzenie nowej sceny:
```kotlin
val scene = GameScene("MainScene")
scene.backgroundColor = Color.BLACK
scene.flagInitializationDone()
scene.enable()
```

#### Dodawanie obiektów do sceny:
```kotlin
val player = scene.createObject("Player", PlayerGameObject::class, x = 100.0, y = 200.0)
```

#### Dezaktywacja sceny:
```kotlin
scene.disable()
```

---

### Uwagi

- Każda scena posiada swoją główną kamerę (`mainCamera`), która jest automatycznie rejestrowana w menedżerze kamer.
- Obiekty gry w scenie są przechowywane w kolejce `ConcurrentLinkedQueue`, co umożliwia bezpieczną współpracę z wieloma wątkami.


## Klasa **GameSound**

`GameSound` obsługuje dźwięki w grze, umożliwiając ich odtwarzanie, pętlę, ustawianie głośności oraz efekty takie jak fade-in i fade-out.

### Właściwości

- **name: String**
```kotlin
Nazwa dźwięku, używana do identyfikacji.
```

- **id: UUID**
```kotlin
Unikalny identyfikator dźwięku.
```

- **volumeLevel: Float**
```kotlin
Aktualny poziom głośności dźwięku. Zakres: od `0.0` (cisza) do `1.0` (maksymalna głośność).
```

- **parent: SoundManager**
```kotlin
Menedżer dźwięku, do którego przypisany jest ten obiekt.
```

---

### Funkcje

- **playOneShot(volume: Float = 0.5f)**
```kotlin
Odtwarza dźwięk jednorazowo, a następnie usuwa go z menedżera dźwięków po zakończeniu.
- `volume`: Poziom głośności podczas odtwarzania (domyślnie `0.5`).
```

- **play(volume: Float = 0.5f)**
```kotlin
Odtwarza dźwięk jednorazowo.
- `volume`: Poziom głośności podczas odtwarzania (domyślnie `0.5`).
```

- **loop(volume: Float = 0.5f)**
```kotlin
Rozpoczyna odtwarzanie dźwięku w pętli.
- `volume`: Poziom głośności podczas odtwarzania (domyślnie `0.5`).
```

- **stop()**
```kotlin
Zatrzymuje odtwarzanie dźwięku.
```

- **isPlaying(): Boolean**
```kotlin
Zwraca `true`, jeśli dźwięk jest aktualnie odtwarzany.
```

- **setVolume(level: Float)**
```kotlin
Ustawia poziom głośności dźwięku.
- `level`: Wartość od `0.0` (cisza) do `1.0` (maksymalna głośność).
```

- **fadeIn(duration: Long = 2000, startVolume: Float = 0f, targetVolume: Float = 1f, method: (Float) -> Unit)**
```kotlin
Stopniowo zwiększa głośność dźwięku w zadanym czasie.
- `duration`: Czas trwania efektu w milisekundach (domyślnie `2000`).
- `startVolume`: Początkowy poziom głośności.
- `targetVolume`: Docelowy poziom głośności.
- `method`: Opcjonalna metoda, która może być wywołana w trakcie zmiany głośności.
```

- **fadeOut(duration: Long = 2000, targetVolume: Float = 0f, stopAfter: Boolean = true)**
```kotlin
Stopniowo zmniejsza głośność dźwięku w zadanym czasie.
- `duration`: Czas trwania efektu w milisekundach (domyślnie `2000`).
- `targetVolume`: Docelowy poziom głośności (domyślnie `0.0`).
- `stopAfter`: Czy zatrzymać odtwarzanie po osiągnięciu docelowej głośności (domyślnie `true`).
```

---

### Szczegóły działania

1. **Obsługa głośności**
    - `setVolume` wykorzystuje `FloatControl`, aby płynnie regulować głośność dźwięku w ramach dostępnego zakresu.

2. **Efekty fade-in i fade-out**
    - Metody `fadeIn` i `fadeOut` zmieniają głośność stopniowo w czasie, tworząc płynne przejścia.

3. **Odtwarzanie jednorazowe**
    - Metoda `playOneShot` odtwarza dźwięk i automatycznie usuwa go z menedżera po zakończeniu.

---

### Przykład użycia

#### Tworzenie dźwięku:
```kotlin
val sound = GameSound("Explosion", "/sounds/explosion.wav", soundManager)
```

#### Odtwarzanie dźwięku:
```kotlin
sound.play(volume = 0.8f)
```

#### Odtwarzanie w pętli:
```kotlin
sound.loop(volume = 0.5f)
```

#### Fade-in i fade-out:
```kotlin
sound.fadeIn(duration = 3000, startVolume = 0f, targetVolume = 1f) // Fade-in w ciągu 3 sekund
sound.fadeOut(duration = 3000, targetVolume = 0f) // Fade-out w ciągu 3 sekund
```

#### Sprawdzenie, czy dźwięk jest odtwarzany:
```kotlin
if (sound.isPlaying()) {
    println("Dźwięk jest odtwarzany.")
}
```

---

### Uwagi

- Pliki dźwiękowe muszą znajdować się w katalogu zasobów projektu, aby mogły być poprawnie załadowane.
- Efekty fade-in i fade-out są realizowane w osobnych wątkach, co może wymagać ostrożności przy zarządzaniu wielowątkowością.
- Odtwarzanie w pętli (`loop`) będzie trwało do momentu ręcznego zatrzymania przez `stop()`.



## Klasa **SoundManager**

`SoundManager` zarządza wszystkimi dźwiękami w grze, umożliwiając ich tworzenie, wyszukiwanie, usuwanie oraz zatrzymywanie.

### Właściwości

- **sounds: MutableList<GameSound>**
```kotlin
Lista wszystkich aktywnych dźwięków zarządzanych przez menedżera.
```

---

### Funkcje

- **createSound(name: String, filePath: String): GameSound**
```kotlin
Tworzy nowy dźwięk i dodaje go do listy zarządzanych dźwięków.
- `name`: Nazwa dźwięku.
- `filePath`: Ścieżka do pliku dźwiękowego.
Zwraca instancję `GameSound`.
```

- **getSoundByName(name: String): GameSound?**
```kotlin
Wyszukuje dźwięk na podstawie jego nazwy.
- `name`: Nazwa dźwięku.
Zwraca instancję `GameSound` lub `null`, jeśli dźwięk nie został znaleziony.
```

- **removeSoundByName(name: String)**
```kotlin
Usuwa dźwięk z listy zarządzanych dźwięków na podstawie jego nazwy.
- `name`: Nazwa dźwięku.
```

- **removeSoundById(id: UUID)**
```kotlin
Usuwa dźwięk z listy zarządzanych dźwięków na podstawie jego unikalnego identyfikatora (`UUID`).
- `id`: Unikalny identyfikator dźwięku.
```

- **stopAllSounds()**
```kotlin
Zatrzymuje wszystkie aktywne dźwięki i czyści listę zarządzanych dźwięków.
```

---

### Szczegóły działania

1. **Tworzenie dźwięków**
    - Funkcja `createSound` umożliwia łatwe tworzenie nowych instancji dźwięków, które automatycznie dodawane są do listy zarządzanej przez `SoundManager`.

2. **Wyszukiwanie i usuwanie**
    - Możesz wyszukiwać dźwięki po nazwie (`getSoundByName`) lub usuwać je, korzystając z nazwy (`removeSoundByName`) lub identyfikatora (`removeSoundById`).

3. **Zatrzymywanie wszystkich dźwięków**
    - Funkcja `stopAllSounds` zatrzymuje wszystkie aktywne dźwięki i usuwa je z listy, co jest przydatne np. podczas zmiany sceny.

---

### Przykład użycia

#### Tworzenie i odtwarzanie dźwięku:
```kotlin
val soundManager = SoundManager()
val sound = soundManager.createSound("Explosion", "/sounds/explosion.wav")
sound.play(volume = 0.8f)
```

#### Wyszukiwanie dźwięku:
```kotlin
val sound = soundManager.getSoundByName("Explosion")
sound?.play()
```

#### Usuwanie dźwięku:
```kotlin
soundManager.removeSoundByName("Explosion")
```

#### Zatrzymywanie wszystkich dźwięków:
```kotlin
soundManager.stopAllSounds()
```

---

### Uwagi

- Pliki dźwiękowe muszą znajdować się w katalogu zasobów projektu, aby mogły być poprawnie załadowane.
- `SoundManager` nie zarządza automatycznym odświeżaniem lub ponownym ładowaniem dźwięków po ich usunięciu.


## Klasa **SceneManager**

`SceneManager` zarządza scenami w grze, umożliwiając ich automatyczne ładowanie, wyszukiwanie, usuwanie oraz przeładowywanie.

### Właściwości

- **gameScenes: ConcurrentLinkedQueue<GameScene>**
```kotlin
Lista wszystkich scen zarządzanych przez menedżera.
```

- **domain: String**
```kotlin
Pakiet domenowy używany przez `Reflections` do automatycznego wykrywania klas scen (`GameScene`).
```

---

### Funkcje

- **init()**
```kotlin
Inicjalizuje wszystkie klasy dziedziczące po `GameScene` zdefiniowane w podanym pakiecie domenowym. Sceny są automatycznie dodawane do `gameScenes`, a ich metoda `onInit()` jest wywoływana przed ustawieniem ich jako zainicjalizowane.
```

- **getSceneByName(name: String): GameScene?**
```kotlin
Wyszukuje scenę na podstawie jej nazwy.
- `name`: Nazwa sceny.
Zwraca instancję `GameScene` lub `null`, jeśli scena nie została znaleziona.
```

- **getSceneByUUID(uuid: UUID): GameScene?**
```kotlin
Wyszukuje scenę na podstawie jej identyfikatora UUID.
- `uuid`: Unikalny identyfikator sceny.
Zwraca instancję `GameScene` lub `null`, jeśli scena nie została znaleziona.
```

- **removeSceneByUUID(uuid: UUID)**
```kotlin
Usuwa scenę na podstawie jej identyfikatora UUID. Scena oraz wszystkie jej obiekty są dezaktywowane i usuwane.
- `uuid`: Unikalny identyfikator sceny.
```

- **reloadScene(uuid: UUID)**
```kotlin
Przeładowuje scenę, usuwając jej bieżącą instancję i tworząc nową.
- `uuid`: Unikalny identyfikator sceny do przeładowania.
```

---

### Szczegóły działania

1. **Automatyczne ładowanie scen**
    - Funkcja `init` korzysta z biblioteki `Reflections`, aby dynamicznie wykrywać wszystkie klasy dziedziczące po `GameScene` w podanym pakiecie domenowym.

2. **Zarządzanie scenami**
    - Możesz dodawać, usuwać i przeładowywać sceny, korzystając z ich nazwy lub identyfikatora UUID.

3. **Przeładowywanie scen**
    - `reloadScene` tworzy nową instancję klasy sceny na podstawie jej nazwy i zastępuje istniejącą scenę.

---

### Przykład użycia

#### Inicjalizacja menedżera scen:
```kotlin
sceneManager.domain = "com.dev.radziu.scenes"
sceneManager.init()
```

#### Wyszukiwanie sceny po nazwie:
```kotlin
val mainScene = sceneManager.getSceneByName("MainScene")
mainScene?.enable()
```

#### Usuwanie sceny:
```kotlin
sceneManager.removeSceneByUUID(UUID.fromString("123e4567-e89b-12d3-a456-426614174000"))
```

#### Przeładowanie sceny:
```kotlin
sceneManager.reloadScene(UUID.fromString("123e4567-e89b-12d3-a456-426614174000"))
```

---

### Uwagi

- Sceny są automatycznie inicjalizowane w metodzie `init`, co eliminuje potrzebę ręcznego dodawania ich do listy `gameScenes`.
- `Reflections` wymaga odpowiednio skonfigurowanego pakietu domenowego, aby poprawnie wykryć wszystkie klasy dziedziczące po `GameScene`.
- Funkcja `reloadScene` wymaga, aby klasa sceny posiadała domyślny konstruktor (`no-args constructor`).


## Klasa **InputManager**

`InputManager` zarządza obsługą wejścia użytkownika, w tym klawiaturą i myszą. Rejestruje zdarzenia klawiszy i przycisków myszy oraz ich stany, umożliwiając łatwą interakcję z grą.

### Właściwości

- **pressedKeys: MutableSet<Int>**
```kotlin
Zbiór aktualnie wciśniętych klawiszy.
```

- **justPressedKeys: MutableSet<Int>**
```kotlin
Zbiór klawiszy, które zostały właśnie wciśnięte w bieżącej klatce.
```

- **justReleasedKeys: MutableSet<Int>**
```kotlin
Zbiór klawiszy, które zostały właśnie zwolnione w bieżącej klatce.
```

- **pressedMouseButtons: MutableSet<Int>**
```kotlin
Zbiór aktualnie wciśniętych przycisków myszy.
```

- **justPressedMouseButtons: MutableSet<Int>**
```kotlin
Zbiór przycisków myszy, które zostały właśnie wciśnięte w bieżącej klatce.
```

- **justReleasedMouseButtons: MutableSet<Int>**
```kotlin
Zbiór przycisków myszy, które zostały właśnie zwolnione w bieżącej klatce.
```

- **mouseX: Int**
```kotlin
Pozycja kursora myszy w osi X.
```

- **mouseY: Int**
```kotlin
Pozycja kursora myszy w osi Y.
```

---

### Funkcje

- **attachToComponent(component: JComponent)**
```kotlin
Przypina menedżera wejścia do komponentu graficznego.
- `component`: Komponent, do którego zostanie przypięty `InputManager`.
```

- **detachFromComponent(component: JComponent)**
```kotlin
Odczepia menedżera wejścia od komponentu graficznego.
- `component`: Komponent, od którego zostanie odczepiony `InputManager`.
```

- **clearShortEvents()**
```kotlin
Czyści zdarzenia krótkotrwałe (`justPressedKeys`, `justReleasedKeys`, `justPressedMouseButtons`, `justReleasedMouseButtons`).
```

- **isPressed(keyCode: Int): Boolean**
```kotlin
Sprawdza, czy dany klawisz jest wciśnięty.
- `keyCode`: Kod klawisza.
Zwraca `true`, jeśli klawisz jest wciśnięty.
```

- **onPress(keyCode: Int): Boolean**
```kotlin
Sprawdza, czy klawisz został wciśnięty w bieżącej klatce.
- `keyCode`: Kod klawisza.
Zwraca `true`, jeśli klawisz został wciśnięty.
```

- **onRelease(keyCode: Int): Boolean**
```kotlin
Sprawdza, czy klawisz został zwolniony w bieżącej klatce.
- `keyCode`: Kod klawisza.
Zwraca `true`, jeśli klawisz został zwolniony.
```

- **isMousePressed(button: Int): Boolean**
```kotlin
Sprawdza, czy przycisk myszy jest wciśnięty.
- `button`: Kod przycisku myszy.
Zwraca `true`, jeśli przycisk myszy jest wciśnięty.
```

- **onMousePress(button: Int): Boolean**
```kotlin
Sprawdza, czy przycisk myszy został wciśnięty w bieżącej klatce.
- `button`: Kod przycisku myszy.
Zwraca `true`, jeśli przycisk został wciśnięty.
```

- **onMouseRelease(button: Int): Boolean**
```kotlin
Sprawdza, czy przycisk myszy został zwolniony w bieżącej klatce.
- `button`: Kod przycisku myszy.
Zwraca `true`, jeśli przycisk został zwolniony.
```

---

### Szczegóły działania

1. **Obsługa klawiszy**
    - Klawisze wciśnięte są przechowywane w zbiorze `pressedKeys`.
    - Krótkotrwałe zdarzenia wciśnięcia i zwolnienia są przechowywane w `justPressedKeys` i `justReleasedKeys`.

2. **Obsługa myszy**
    - Pozycja myszy jest aktualizowana w `mouseX` i `mouseY`.
    - Przyciski myszy są obsługiwane w analogiczny sposób jak klawisze.

3. **Czyszczenie zdarzeń**
    - Funkcja `clearShortEvents` resetuje krótkotrwałe zdarzenia po przetworzeniu ich w bieżącej klatce.

---

### Przykład użycia

#### Przypięcie menedżera do komponentu:
```kotlin
inputManager.attachToComponent(gameCanvas)
```

#### Sprawdzenie wciśniętego klawisza:
```kotlin
if (inputManager.isPressed(KEY._W)) {
    println("Klawisz W jest wciśnięty.")
}
```

#### Obsługa przycisku myszy:
```kotlin
if (inputManager.onMousePress(KEY._MOUSE_BUTTON_1)) {
    println("Lewy przycisk myszy został kliknięty.")
}
```

#### Czyszczenie zdarzeń krótkotrwałych:
```kotlin
inputManager.clearShortEvents()
```

---

### Obiekt **KEY**

`KEY` zawiera stałe reprezentujące kody klawiszy oraz przycisków myszy. Przykłady:

- **_W**: Kod klawisza `W`.
- **_MOUSE_BUTTON_1**: Kod lewego przycisku myszy.
- **_F1**: Kod klawisza funkcyjnego F1.

---

### Uwagi

- `InputManager` powinien być przypięty do komponentu (`JComponent`) za pomocą `attachToComponent`, aby odbierać zdarzenia wejściowe.
- Upewnij się, że komponent ma ustawiony `isFocusable = true` i `requestFocusInWindow`, aby poprawnie odbierać zdarzenia.



## Klasa **EventManager**

`EventManager` jest centralnym systemem zarządzającym zdarzeniami w grze. Umożliwia subskrypcję, wywoływanie i usuwanie zdarzeń opartych na typach klas.

### Właściwości

- **emitters: MutableMap<Class<*>, EventEmitter<*>>**
```kotlin
Mapa powiązująca typy zdarzeń z ich odpowiednimi emiterami (`EventEmitter`).
```

---

### Funkcje

- **getEmitter(eventType: Class<T>): EventEmitter<T>**
```kotlin
Zwraca emiter zdarzeń dla określonego typu zdarzenia. Jeśli emiter nie istnieje, zostaje utworzony.
- `eventType`: Klasa zdarzenia.
Zwraca instancję `EventEmitter` dla podanego typu.
```

- **emit(event: T)**
```kotlin
Wywołuje zdarzenie dla wszystkich subskrybentów powiązanych z jego typem.
- `event`: Obiekt zdarzenia do wyemitowania.
```

- **subscribe(eventType: Class<T>, listener: EventListener<T>)**
```kotlin
Dodaje subskrybenta dla określonego typu zdarzenia.
- `eventType`: Klasa zdarzenia.
- `listener`: Funkcja lub lambda nasłuchująca zdarzenia.
```

- **unsubscribe(eventType: Class<T>, listener: EventListener<T>)**
```kotlin
Usuwa subskrybenta dla określonego typu zdarzenia.
- `eventType`: Klasa zdarzenia.
- `listener`: Funkcja lub lambda do usunięcia z subskrypcji.
```

---

### Szczegóły działania

1. **Emitowanie zdarzeń**
    - Funkcja `emit` wywołuje wszystkie nasłuchiwacze (`listeners`) powiązane z określonym typem zdarzenia.

2. **Subskrypcja zdarzeń**
    - Subskrybenci są przypisywani do konkretnego typu zdarzenia za pomocą funkcji `subscribe`.

3. **Zarządzanie emiterami**
    - Emitery (`EventEmitter`) są automatycznie tworzone podczas pierwszego użycia dla danego typu zdarzenia.

---

### Przykład użycia

#### Definiowanie zdarzenia:
```kotlin
data class PlayerScored(val playerName: String, val score: Int)
```

#### Subskrypcja zdarzenia:
```kotlin
eventManager.subscribe(PlayerScored::class.java) { event ->
    println("Gracz ${event.playerName} zdobył ${event.score} punktów!")
}
```

#### Emitowanie zdarzenia:
```kotlin
eventManager.emit(PlayerScored("John", 100))
```

#### Usuwanie subskrypcji:
```kotlin
val listener: EventListener<PlayerScored> = { event -> println(event) }
eventManager.subscribe(PlayerScored::class.java, listener)
eventManager.unsubscribe(PlayerScored::class.java, listener)
```

---

### Uwagi

- Każdy typ zdarzenia (`T`) jest identyfikowany na podstawie jego klasy (`Class<T>`).
- `EventEmitter` odpowiada za zarządzanie nasłuchiwaczami i emisję zdarzeń.
- Subskrypcje i emisje muszą być zgodne z typem zdarzenia (`Class<T>`), aby uniknąć błędów w czasie działania.


## Klasa **CameraManager**

`CameraManager` zarządza kamerami (`GameCamera`) w grze, umożliwiając dodawanie, usuwanie oraz wyszukiwanie kamer.

### Właściwości

- **gameCameras: ConcurrentLinkedQueue<GameCamera>**
```kotlin
Lista wszystkich kamer zarządzanych przez menedżera.
```

---

### Funkcje

- **addGameCamera(gameCamera: GameCamera)**
```kotlin
Dodaje kamerę do listy zarządzanych kamer.
- `gameCamera`: Instancja `GameCamera`, która ma zostać dodana.
```

- **removeGameCamera(gameCamera: GameCamera)**
```kotlin
Usuwa kamerę z listy zarządzanych kamer.
- `gameCamera`: Instancja `GameCamera`, która ma zostać usunięta.
```

- **getGameCameraByUUID(cameraUUID: UUID): GameCamera?**
```kotlin
Wyszukuje kamerę na podstawie jej identyfikatora UUID.
- `cameraUUID`: Unikalny identyfikator kamery.
Zwraca instancję `GameCamera` lub `null`, jeśli kamera nie została znaleziona.
```

---

### Szczegóły działania

1. **Dodawanie kamer**
    - Kamery dodawane za pomocą `addGameCamera` są przechowywane w kolejce `gameCameras`.

2. **Usuwanie kamer**
    - Kamery można usunąć za pomocą `removeGameCamera`. Kamera zostaje usunięta z listy, ale jej obiekt nie jest niszczony.

3. **Wyszukiwanie kamer**
    - `getGameCameraByUUID` umożliwia szybkie wyszukanie kamery po jej identyfikatorze UUID.

---

### Przykład użycia

#### Dodawanie kamery:
```kotlin
val camera = GameCamera(scene)
cameraManager.addGameCamera(camera)
```

#### Wyszukiwanie kamery:
```kotlin
val cameraUUID = UUID.fromString("123e4567-e89b-12d3-a456-426614174000")
val foundCamera = cameraManager.getGameCameraByUUID(cameraUUID)
println("Kamera znaleziona: $foundCamera")
```

#### Usuwanie kamery:
```kotlin
cameraManager.removeGameCamera(camera)
```

---

### Uwagi

- Menedżer kamer współpracuje z wieloma kamerami, umożliwiając obsługę różnych widoków sceny w grze.
- Kamery są identyfikowane na podstawie ich unikalnych identyfikatorów UUID.
- Kolejka `ConcurrentLinkedQueue` pozwala na bezpieczne operacje w środowisku wielowątkowym.



## Klasa **AnimationManager**

`AnimationManager` zarządza animacjami (`Animation`) przypisanymi do obiektu gry (`GameObject`). Umożliwia dodawanie, odtwarzanie, zatrzymywanie i aktualizowanie animacji.

### Właściwości

- **animations: ConcurrentLinkedQueue<Animation>**
```kotlin
Lista wszystkich animacji przypisanych do menedżera.
```

- **currentPlayedAnimation: Animation?**
```kotlin
Aktualnie odtwarzana animacja. Jeśli brak animacji, wartość to `null`.
```

- **parent: GameObject**
```kotlin
Obiekt gry, do którego przypisany jest menedżer animacji.
```

---

### Funkcje

- **addAnimation(name: String, path: String, ext: String, frames: Int, fpsRate: Int = 60)**
```kotlin
Dodaje nową animację do menedżera.
- `name`: Nazwa animacji.
- `path`: Ścieżka do klatek animacji.
- `ext`: Rozszerzenie plików (np. `.png`).
- `frames`: Liczba klatek w animacji.
- `fpsRate`: Liczba klatek na sekundę (domyślnie `60`).
```

- **playAnimation(name: String)**
```kotlin
Odtwarza animację o podanej nazwie.
- `name`: Nazwa animacji.
Jeśli animacja o podanej nazwie nie istnieje, zgłaszany jest błąd.
```

- **clearAnimation()**
```kotlin
Zatrzymuje aktualnie odtwarzaną animację i ustawia domyślny obraz (`defaultSprite`) obiektu.
```

- **updateAnimation()**
```kotlin
Aktualizuje aktualnie odtwarzaną animację, przechodząc do następnej klatki, jeśli to konieczne.
```

---

### Szczegóły działania

1. **Dodawanie animacji**
    - Funkcja `addAnimation` tworzy nową instancję `Animation` i przypisuje jej ścieżki klatek oraz parametry, takie jak FPS i liczba klatek.

2. **Odtwarzanie animacji**
    - Funkcja `playAnimation` ustawia aktualną animację na podstawie jej nazwy i resetuje jej licznik klatek.

3. **Zatrzymywanie animacji**
    - `clearAnimation` zatrzymuje odtwarzanie i przywraca domyślny obraz obiektu.

4. **Aktualizacja animacji**
    - Funkcja `updateAnimation` odpowiada za przejście do kolejnej klatki aktualnej animacji.

---

### Przykład użycia

#### Dodawanie animacji:
```kotlin
val animationManager = AnimationManager(playerGameObject)
animationManager.addAnimation(
    name = "Run",
    path = "/animations/run_",
    ext = ".png",
    frames = 10,
    fpsRate = 30
)
```

#### Odtwarzanie animacji:
```kotlin
animationManager.playAnimation("Run")
```

#### Aktualizacja animacji w pętli gry:
```kotlin
animationManager.updateAnimation()
```

#### Zatrzymywanie animacji:
```kotlin
animationManager.clearAnimation()
```

---

### Uwagi

- Ścieżki do klatek animacji muszą być poprawnie skonfigurowane za pomocą `addAnimation`.
- Funkcja `updateAnimation` powinna być wywoływana w pętli gry, aby animacje były płynne.
- Nazwy animacji muszą być unikalne w obrębie jednego menedżera.
