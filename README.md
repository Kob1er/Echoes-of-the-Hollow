# Эхо Полых / Echoes of the Hollow

Версия / Version 1.3.0. Fabric, Minecraft 1.20.1, Fabric API.

[Русский](#русский) | [English](#english)

---

## Русский

### Установка
1. Поставь Fabric Loader для Minecraft 1.20.1.
2. Положи Fabric API и `echoes-of-the-hollow-1.3.0.jar` в `.minecraft/mods`.
3. Сделай копию мира: порча меняет блоки.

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

**9. Измерение Эхо.** Разрыв Эха: `. О .` / `О Э О` / `. О .` (О: осколок, Э: Остаток эха).
Поставь разрыв и кликни по нему правой кнопкой. В Эхо вечная ночь, Полых много, а чёрная вода и серая трава напоминают, что отсюда что-то вырезали.
- Рядом с местом прибытия появляется обратный разрыв. Запомни координаты.
- Каждый переход: +10 Пустотности, а темнота добавляет ещё.
- Под землёй есть Руда Эха (нужна железная кирка или лучше), из неё выпадает Остаток эха. Это замена долгому фарму босса.
- Обратный переход ведёт на поверхность обычного мира над теми же X и Z.

Совет: возьми факелы, еду, броню и запасной разрыв.

**10. Три босса.** Все вызываются на алтаре (столбы, темнота, не мирная сложность), по одному за раз.

| Приношение в руке | Босс | Здоровье | Опасность | Ядро |
|---|---|---|---|---|
| Отсечённая память | Полый Страх | 150 | тьма, прыжки, помощники | страха |
| Золотое яблоко | Полый Голод | 200 | голод, лечится ударами | голода |
| Остаток эха | Безымянный | 220 | ослепляет, крадёт уровни | имени |

Каждый также даёт 3–5 Остатков эха и 4–8 осколков.

**11. Выбор пути (финал).** Нужны все три ядра. Путь выбирается один раз и навсегда: кликни предметом по алтарю.
- **Путь Печати:** три ядра + фонарь = Великая Печать. Пустотность не выше 25, на свету сопротивление.
- **Путь Пустоты:** три ядра + Отсечённая память = Сердце Пустоты. Пустотность всегда 100, в темноте сила, на ярком свету слабость, обычные Полые тебя не трогают.

**12. Кинжал Завесы.** Осколок над палкой. Быстрый, а удар в спину намного сильнее.

**13. Забвение.** Кликни по алтарю алмазной киркой: она исчезнет, ты забудешь, как её крафтить, и получишь Кирку Забвения (очень быстрая и прочная). +20 Пустотности.
Чтобы вспомнить: присядь и нажми по алтарю пустой рукой. Цена: 5 сердец и +20 Пустотности.

**14. Новые Полые** (0–2 осколка): Ползучий лазает по стенам, Шепчущий наполняет Пустотностью, Пожиратель света ломает факелы и фонари.

**15. Безликий.** Четвёртый босс (240 HP): кликни по алтарю стеклянной панелью. Меняется с тобой местами. Из ядра лица и 4 осколков (`О Я О` / `О . О`) делается Маска: обычные Полые тебя не замечают.

**16. Древние руины.** Редко встречаются на поверхности в новых чанках: готовый алтарь с колоннами и сундук.

**17. Дерево и свет.** Порча превращает брёвна в пустые, из них делают доски. Светильник памяти (4 осколка крестом, в центре Отсечённая память) снимает Пустотность в радиусе 8 блоков.

**18. Сила Пустоты.** Слева сверху есть шкала; выше 50 мир сереет. С 75 в темноте ты сильнее, присев становишься невидимым, слышишь галлюцинации. Присядь и нажми пустой рукой по заражённой стене, чтобы пройти сквозь неё (до 4 блоков).

**19. Жертва.** Убей животное Кинжалом Завесы рядом с алтарём со столбами: получишь Остаток эха и +10 Пустотности.

**20. Дополнительно.**
- Клинок при ударе по Полому в темноте крадёт Пустоту и лечит.
- Каждая часть брони Полых даёт -10% урона от Полых и +15% урона от огня.
- Семя порчи (осколок + семена пшеницы) заражает область 3x3.
- Изредка порча сама открывает Разрыв Эха.
- В Эхо странная гравитация и искажённые мобы.
- Хранитель Печати ослабляет Полых вокруг.

**21. Что нового в 1.3.0.**
- У каждого Полого своя форма и анимация, свои звуки.
- Порча превращает стоячую воду в чёрную и вязкую: она замедляет и добавляет Пустотность.
- Память в броне: броня в основной руке, Отсечённая память во второй, клик по алтарю со столбами в темноте. Шлем: ночное зрение, нагрудник: сопротивление, поножи: скорость, ботинки: прыжок. Цена: иногда теряется уровень опыта.
- Кирка Эха с шансом 5% оставляет на месте руды или камня неразрушимый Шрам пустоты: там больше ничего не построить.
- Три вида руин: алтарь, обрушенная башня, круг печатей.

### Команды для проверки
- `/summon echoes:hollow_hunger`, `/summon echoes:nameless`
- `/execute in echoes:echo run tp @s 0 120 0`: попасть в Эхо (лучше в творческом режиме)
- `/summon echoes:hollow`, `/summon echoes:hollow_fear`
- `/gamerule echoesCorruptionSpread false`: остановить порчу
- `/gamerule randomTickSpeed 100`: ускорить порчу (потом верни 3)

### Сборка
Залей проект в репозиторий GitHub (файл `build.gradle` в корне). Во вкладке Actions скачай `echoes-mod`. Положи `.jar` и Fabric API в `.minecraft/mods`.

---

## English

### Installation
1. Install Fabric Loader for Minecraft 1.20.1.
2. Put Fabric API and `echoes-of-the-hollow-1.3.0.jar` into `.minecraft/mods`.
3. Back up your world: corruption changes blocks.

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

**9. The Echo dimension.** Echo Rift: `. S .` / `S R S` / `. S .` (S: shard, R: Echo Residue).
Place the rift and right-click it. The Echo is in eternal night and full of Hollow, with black water and grey grass.
- A return rift appears next to where you arrive. Note the coordinates.
- Each crossing: +10 Hollowness, and the darkness adds more.
- Echo Ore underground (iron pickaxe or better) drops Echo Residue, an alternative to farming the boss.
- Returning puts you on the Overworld surface at the same X and Z.

Tip: bring torches, food, armor and a spare rift.

**10. Three bosses.** All are summoned at the altar (pillars, darkness, not Peaceful), one at a time.

| Offering in hand | Boss | Health | Danger | Core |
|---|---|---|---|---|
| Severed Memory | Hollow Fear | 150 | darkness, leaps, helpers | Fear |
| Golden Apple | Hollow Hunger | 200 | hunger, heals on hit | Hunger |
| Echo Residue | The Nameless | 220 | blinds, steals levels | Name |

Each also drops 3–5 Echo Residue and 4–8 shards.

**11. Choose a path (endgame).** You need all three cores. The choice is permanent: use the item on the altar.
- **Path of the Seal:** three cores + lantern = Great Seal. Hollowness stays at 25 or lower, resistance in light.
- **Path of the Void:** three cores + Severed Memory = Heart of the Void. Hollowness is always 100, strength in darkness, weakness in bright light, ordinary Hollow leave you alone.

**12. Veil Dagger.** A shard above a stick. Fast, and a backstab hits much harder.

**13. Oblivion.** Right-click the altar with a diamond pickaxe: it is consumed, you forget how to craft it and receive the Pickaxe of Oblivion (very fast and durable). +20 Hollowness.
To remember: sneak and right-click the altar with an empty hand. Cost: 5 hearts and +20 Hollowness.

**14. New Hollow** (0–2 shards): the Crawler climbs walls, the Whisperer raises Hollowness, the Light Eater breaks torches and lanterns.

**15. The Faceless.** Fourth boss (240 HP): right-click the altar with a glass pane. It swaps places with you. Core of the Face plus 4 shards (`S F S` / `S . S`) makes the Mask: ordinary Hollow ignore you.

**16. Ancient ruins.** Rare on the surface in new chunks: a ready altar with pillars and a chest.

**17. Wood and light.** Corruption turns logs hollow; craft them into planks. The Memory Lantern (4 shards in a cross, Severed Memory in the centre) lowers Hollowness within 8 blocks.

**18. Void powers.** A bar sits top left; above 50 the world turns grey. From 75 you are stronger in darkness, invisible while sneaking, and hear hallucinations. Sneak and right-click a corrupted wall with an empty hand to pass through it (up to 4 blocks).

**19. Sacrifice.** Kill an animal with the Veil Dagger next to an altar with pillars: you get Echo Residue and +10 Hollowness.

**20. Extras.**
- Hitting a Hollow with the Blade in darkness steals void and heals you.
- Each Hollowbound armor piece gives -10% damage from Hollow and +15% damage from fire.
- Corruption Seed (shard + wheat seeds) infects a 3x3 area.
- Corruption occasionally opens an Echo Rift by itself.
- The Echo has strange gravity and distorted mobs.
- A Keeper of the Seal weakens nearby Hollow.

**21. New in 1.3.0.**
- Every Hollow has its own shape, animation and sounds.
- Corruption turns still water black and viscous: it slows you and adds Hollowness.
- Memory in armor: armor in the main hand, Severed Memory in the off hand, click the altar (pillars, darkness). Helmet: night vision, chestplate: resistance, leggings: speed, boots: jump. Cost: you sometimes lose an experience level.
- The Echo Pickaxe has a 5% chance to leave an unbreakable Void Scar where ore or stone was: nothing can be built there again.
- Three kinds of ruins: altar, collapsed tower, seal circle.

### Test commands
- `/summon echoes:hollow_hunger`, `/summon echoes:nameless`
- `/execute in echoes:echo run tp @s 0 120 0`: visit the Echo (best in Creative)
- `/summon echoes:hollow`, `/summon echoes:hollow_fear`
- `/gamerule echoesCorruptionSpread false`: stop corruption
- `/gamerule randomTickSpeed 100`: speed it up (set back to 3)

### Building
Upload the project to a GitHub repository (`build.gradle` in the root). Download `echoes-mod` from the Actions tab. Put the `.jar` and Fabric API into `.minecraft/mods`.
