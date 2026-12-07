# Poznámky k programátorskému stylu a principům v GALP

Tento dokument slouží jako referenční příručka pro zachování jednotného stylu kódu podle principů vyučujícího v předmětu GALP (Grafické algoritmy / Počítačová grafika, OSU).

---

## 1. Architektura a tok dat (Data Flow)

Projekt je postaven na oddělení GUI (Swing) od vlastní simulované grafické paměti (`V_RAM`):

1. **GUI vrstva:**
   - `MainWindow`: Hlavní okno, drží instanční proměnnou `vram` (`private V_RAM vram;`).
   - `ImagePanel`: Pouze pasivní komponenta pro vykreslení. Drží `BufferedImage` a vykresluje jej v `paintComponent`.
2. **Grafická vrstva (`V_RAM`):**
   - Všechny grafické úpravy, algoritmy (kreslení primitiv, transformace, filtry, vybarvování) probíhají **výhradně ve `V_RAM`**, nikoliv přímo v `BufferedImage` nebo přes `Graphics2D`!
3. **Typický cyklus zobrazení:**
   ```text
   Vstup (obrázek / inicializace) 
       -> Načtení do V_RAM 
       -> Úprava pixelů ve V_RAM 
       -> vram.getImage() vytvoří BufferedImage 
       -> imagePanel.setImage(...) vykreslí na obrazovku
   ```

---

## 2. Reprezentace dat ve `V_RAM`

- **2D matice pixelů:**
  ```java
  private int width;
  private int height;
  private int[][] rawData; // rawData[y][x], resp. rawData[row][col]
  ```
- **POZOR na indexaci:** 
  - První index je **řádek / výška / $y$** (`row`, `y`).
  - Druhý index je **sloupec / šířka / $x$** (`col`, `x`).
  - Tedy: `rawData[y][x]` nebo `rawData[row][col]`.
- **Formát barvy:**
  - Každý pixel je 32bitové celé číslo (`int`) ve formátu **ARGB** (Alpha, Red, Green, Blue po 8 bitech).
  - Plná neprůhlednost: `255 << 24`.
  - Složení barvy: `255 << 24 | ((red & 0xFF) << 16) | ((green & 0xFF) << 8) | (blue & 0xFF)`.

---

## 3. Zvyklosti a styl vyučujícího

### A. Tovární metody (Static Factory Methods)
- Namísto přetěžování konstruktorů se složitou logikou učitel preferuje **statické metody vytvářející instanci**.
- Příklad:
  ```java
  public static V_RAM createFromBufferedImage(BufferedImage sampleImage) {
      int width = sampleImage.getWidth();
      int height = sampleImage.getHeight();
      V_RAM export = new V_RAM(width, height);

      for (int row = 0; row < height; row++) {
          for (int col = 0; col < width; col++) {
              export.rawData[row][col] = sampleImage.getRGB(col, row);
          }
      }

      return export;
  }
  ```

### B. Práce s instancemi a `this`
- **Ve statických metodách:** `this` neexistuje. Vytváří se lokální proměnná (typicky nazvaná `export` nebo `result`), plní se její pole a vrací se na konci.
- **V `MainWindow`:** Odkazuje se na instanční proměnnou `vram`:
  ```java
  this.vram = V_RAM.createFromBufferedImage(temp);
  this.imagePanel.setImage(this.vram.getImage());
  ```

### C. Názvosloví a iterace
- Pro průchod maticí se často používá:
  - `row` (od `0` do `height`)
  - `col` (od `0` do `width`)
  - Případně `y` (výška) a `x` (šířka).
  - Vždy pozor: `sampleImage.getRGB(col, row)` bere `(x, y)`, tedy `(col, row)`!

### D. Práce s pixely a barvami (`Color`)
- `getPixel(int x, int y)` vrací původní `int` (hodnotu z `rawData[y][x]`).
- `getPixelColor(int x, int y)` vrací instanci `java.awt.Color`:
  ```java
  public Color getPixelColor(int x, int y) {
      return new Color(rawData[y][x]);
  }
  ```
- Ze získaného objektu `Color` lze jednoduše číst složky: `color.getRed()`, `color.getGreen()`, `color.getBlue()`.
- Metody pro zápis:
  ```java
  public void setPixel(int x, int y, int red, int green, int blue)
  public void setPixel(int x, int y, Color color)
  ```

### E. Bodové filtry (Pixel Transforms / Filtry)
- Čtení pixelu probíhá čistě přes `Color color = getPixelColor(x, y);`.
- Složky: `color.getRed()`, `color.getGreen()`, `color.getBlue()`.
- Aplikuje se transformace (např. negativ: `255 - color.getRed()`).
- Zápis zpět: `setPixel(x, y, newRed, newGreen, newBlue);` (nebo s `Color`).
- V GUI se tlačítkem zavolá metoda nad `vram` a provede se refresh:
  ```java
  vram.applyNegative();
  imagePanel.setImage(vram.getImage());
  ```

---

## 4. Pravidla pro psaní dalšího kódu
1. **Nenarušovat původní šablonu:** Držet se balíčku `cz.osu`, zachovávat stávající signatury metod.
2. **Přímý a srozumitelný kód:** Žádné zbytečné externí knihovny, streamy ani složité abstrakce – čistá práce s poli, maticemi a čísly.
3. **Výsledný refresh:** Kdykoliv se modifikuje `vram`, zobrazení se obnoví zavoláním:
   ```java
   imagePanel.setImage(vram.getImage());
   ```
