# Эхо Полых / Echoes of the Hollow

Версия / Version 0.6.0. Fabric, Minecraft 1.20.1, Fabric API.

[Русский](#русский) | [English](#english)

---

## Русский

### О моде
Древняя цивилизация пыталась вырезать из мира страх и боль и создала Полых. Они вышли из-под контроля и были запечатаны. Печати слабеют: в темноте появляются Полые, по земле ползёт порча, а внутри тебя растёт Пустотность.

Всё из мода лежит в отдельной вкладке творческого режима «Эхо Полых».

### Пустотность (0–100)
- Растёт в темноте (+1 в секунду) и на заражённых блоках (+2), спадает на свету.
- Удар Полого: +10. Удар клинком в темноте: +3. Ритуал: +20.
- 50+: ночное зрение. 75+: замедление и стук сердца.
- После смерти обнуляется.

### Прохождение

**1. Первые осколки.** Найди аметистовую жеоду под землёй и уголь. Аметистовый осколок + уголь = Осколок Полых. Осколки также падают из Полых (0–2), которые появляются в темноте.

**2. Клинок.** Два осколка и палка столбиком. В темноте наносит дополнительный урон.

**3. Защита от порчи.** Порча расползается по земле и камню. Печать-якорь защищает и очищает область (8 блоков в стороны, 4 вверх и вниз).
Крафт: `. О .` / `О Ф О` / `Б Б Б` (О: осколок, Ф: фонарь, Б: булыжник).

**4. Алтарь.** `. К .` / `О Б О` / `Б Б Б` (К: книга).
Нужны 4 пустотных камня: по диагоналям от алтаря, на 2 блока вбок и на 2 вперёд или назад, на его высоте.
Пустотный камень: камень (не булыжник, переплавь булыжник) + осколок.
Осторожно: он распространяет порчу. Якорь рядом с алтарём очистит столбы.

**5. Ритуал памяти.** Темнота, 4 осколка в руке, 5 уровней опыта, правый клик по алтарю. Ты получишь Отсечённую память. Если её съесть: сила и скорость на 90 секунд, 5 секунд слепоты, +15 Пустотности.

**6. Босс: Полый Страх.** Возьми Отсечённую память в руку и кликни по алтарю (не на мирной сложности). 150 HP, волны тьмы, прыжки к далёкой цели, на половине здоровья зовёт трёх Полых.
Совет: алмазная броня, щит, еда и лук. Награда: 3–5 Остатков эха и 4–8 осколков.

**7. Кирка Эха.** Три Остатка эха и две палки, как обычная кирка. С шансом 25% даёт двойной дроп с руды (не работает с шёлковым касанием).

**8. Броня Полых (финал).**
- Шлем: `О Э О` / `О . О`
- Нагрудник: `О . О` / `О Э О` / `О О О`
- Поножи: `О Э О` / `О . О` / `О . О`
- Ботинки: `Э . Э` / `О . О`

(О: осколок, Э: Остаток эха.) Всего нужно 5 остатков, вместе с киркой 8: придётся победить босса 2–3 раза.
Полный комплект в темноте даёт невидимость и сопротивление, на ярком свету слабость.

### Команды для проверки
- `/summon echoes:hollow`, `/summon echoes:hollow_fear`
- `/gamerule echoesCorruptionSpread false`: остановить порчу
- `/gamerule randomTickSpeed 100`: ускорить порчу (потом верни 3)

### Сборка
Залей проект в репозиторий GitHub (файл `build.gradle` в корне). Во вкладке Actions скачай `echoes-mod`. Положи `.jar` и Fabric API в `.minecraft/mods`.

---

## English

### About
An ancient civilization tried to cut fear and pain out of the world and created the Hollow. They broke free and were sealed away. Now the seals are weakening: Hollow appear in the dark, corruption spreads, and Hollowness grows inside you.

Everything from the mod is in its own creative tab, "Echoes of the Hollow".

### Hollowness (0–100)
- Grows in darkness (+1 per second) and on corrupted blocks (+2), fades in light.
- Hollow hit: +10. Blade hit in darkness: +3. Ritual: +20.
- 50+: night vision. 75+: slowness and a heartbeat.
- Resets on death.

### Walkthrough

**1. First shards.** Amethyst shard + coal = Hollow Shard. Hollow also drop 0–2 shards; they spawn in the dark.

**2. Blade.** Two shards above a stick. Deals bonus damage in darkness.

**3. Stopping corruption.** The Seal Anchor protects and cleanses an area (8 blocks sideways, 4 up and down).
Recipe: `. S .` / `S L S` / `C C C` (S: shard, L: lantern, C: cobblestone).

**4. Altar.** `. B .` / `S C S` / `C C C` (B: book).
Place 4 Hollow Stone diagonally from the altar, 2 blocks sideways and 2 forward or back, at its height.
Hollow Stone: stone (smelted cobblestone) + shard. It spreads corruption. An anchor nearby will cleanse the pillars.

**5. Memory ritual.** In darkness, hold 4 shards, have 5 levels, right-click the altar. You get a Severed Memory. Eating it: Strength and Speed for 90 s, Blindness for 5 s, +15 Hollowness.

**6. Boss: Hollow Fear.** Right-click the altar holding a Severed Memory (not on Peaceful). 150 HP, darkness waves, shadow leaps, calls three Hollow at half health.
Tip: diamond armor, shield, food, bow. Drops 3–5 Echo Residue and 4–8 shards.

**7. Echo Pickaxe.** Three Echo Residue and two sticks. 25% chance of double ore drops (not with Silk Touch).

**8. Hollowbound Armor (endgame).**
- Helmet: `S R S` / `S . S`
- Chestplate: `S . S` / `S R S` / `S S S`
- Leggings: `S R S` / `S . S` / `S . S`
- Boots: `R . R` / `S . S`

(S: shard, R: Echo Residue.) The armor needs 5 residue, 8 with the pickaxe, so expect to beat the boss 2–3 times.
The full set gives invisibility and resistance in darkness, weakness in bright light.

### Test commands
- `/summon echoes:hollow`, `/summon echoes:hollow_fear`
- `/gamerule echoesCorruptionSpread false`: stop corruption
- `/gamerule randomTickSpeed 100`: speed it up (set back to 3)

### Building
Upload the project to a GitHub repository (`build.gradle` in the root). Download `echoes-mod` from the Actions tab. Put the `.jar` and Fabric API into `.minecraft/mods`.
