# Antojitos UAM-I: plan del mod para Fabric 26.4

Plan de trabajo · 13 de diciembre de 2026

Un mod donde el jugador prepara antojitos chilangos inspirados en la vida estudiantil de la UAM Iztapalapa. La versión 1.0 incluye cinco platillos, un comal funcional y tres logros. Antigravity programa y una persona prueba y aprueba.

## Inspiración

| Referencia | Cómo entra en el juego | Versión |
| --- | --- | --- |
| Antojitos para aguantar la jornada de clases | Platillos con efectos y el comal | 1.0 |
| Verde, color de la unidad Iztapalapa | Paleta de interfaz, puesto y íconos | 1.0 |
| Pantera negra, mascota de la UAM | Compañera felina con diseño propio | 1.2 |
| Cerro de la Estrella y el Fuego Nuevo | Brasero ceremonial y logro especial | 1.2 |
| Biblioteca (edificio L) y edificios con letras | Libro de recetas y bloques de campus | 1.3 |
| Metro UAM-I, Línea 8 | Letrero original y decoración de estación | 1.3 |

Es un proyecto de fans, sin vínculo oficial con la UAM ni con el Metro. No se copian escudos, logotipos ni íconos de estación.

## Contenido de la versión 1.0

Los valores son iniciales. El hambre se mide en puntos (2 puntos = 1 muslo).

| Platillo | Receta | Hambre | Efecto |
| --- | --- | --- | --- |
| Chilaquiles | tazón + totopos + salsa verde + cubeta de leche | 10 | Resistencia al fuego, 60 s |
| Torta de chilaquiles | pan + chilaquiles | 14 | Resistencia al fuego, 45 s |
| Guajolota | pan + tamal | 14 | Lentitud I, 10 s |
| Pambazo | pan + papa + chuleta cocida + salsa | 11 | Absorción I, 30 s |
| Esquites | tazón + 2 trigos (hacen de maíz) + bayas dulces | 7 | Visión nocturna, 30 s |

**Ingredientes nuevos:** masa, tortilla, totopos, salsa verde, tamal (con paso intermedio de tamal crudo) y chile verde.

**Chile verde (adelantado de 1.1 a 1.0 en M2):** cultivo de 4 etapas. Las semillas aparecen en los cofres de todas las aldeas. Salsa verde y chile se comen aunque tengas el hambre llena y quitan medio corazón.

**Comal:** se coloca sobre fuego, fogata encendida o lava. Al usar masa sobre él, entrega una tortilla al instante. No necesita menú propio. Receta: 3 lingotes de hierro en fila. La tortilla solo sale del comal.

**Logros:** «Primer trimestre» (usar el comal), «Desayuno de campeón» (comer una torta de chilaquiles) y «Pantera bien comida» (probar los cinco platillos).

**Después:** quesillo, bebidas, cultivo de maíz (1.1), y taquero con su puesto (1.2).

## Base técnica

| Componente | Versión |
| --- | --- |
| Minecraft Java | 26.4 |
| Java (JDK) | 25 |
| Fabric Loader | 0.20.1 |
| Fabric API | 0.169.2+26.4 o posterior para 26.4 |
| Loom | 1.19 |
| Gradle | 9.8.0 |

También se necesitan Antigravity, Git y una cuenta con Minecraft Java. El id del mod será `antojitosuami`.

## Tareas para Antigravity

| Tarea | Trabajo | Se acepta cuando |
| --- | --- | --- |
| M0. Proyecto base | Plantilla oficial de Fabric, Git y reglas | `gradlew build` termina y el juego abre con el mod cargado |
| M1. Primer platillo | Chilaquiles, con textura provisional | Se fabrican, se comen y protegen del fuego |
| M2. Ingredientes | Masa, tortilla, totopos, salsa, tamal y cultivo de chile verde | Se obtienen en supervivencia |
| M3. Comal | Bloque funcional; quitar la receta provisional de tortilla en fogata | Produce tortillas solo con fuego debajo |
| M4. Menú | Los cuatro platillos restantes | Recetas y efectos coinciden con la tabla |
| M5. Progresión | Logros y pestaña creativa | Los tres logros se desbloquean |
| M6. Arte | Texturas de 16×16, nombres en es\_mx y en\_us | No hay texturas ni nombres faltantes |
| M7. Entrega | Prueba en servidor y archivo .jar | Funciona en un jugador y en servidor |

## Reglas del proyecto

Guardar como `AGENTS.md` en la raíz. M0 lo puede crear.

```markdown
# Antojitos UAM-I

Mod de Fabric para Minecraft Java 26.4. Java 25. modid: antojitosuami.
Plan: docs/PLAN.md.

## Reglas
- Parte de la plantilla oficial de Fabric. Confirma versiones en fabricmc.net.
- 26.4 cambió varias API: verifica en docs.fabricmc.net y en el código del juego antes de usar ejemplos antiguos.
- Haz una tarea a la vez, ejecuta gradlew build y espera aprobación.
- No afirmes que algo funciona en el juego si nadie lo probó.
- Registra cada comida desde una sola clase para que sea fácil agregar más.
- No cambies ids ya publicados.
- Usa arte original. Sin logotipos ni marcas reales.
- Anota cada cambio en CHANGELOG.md y haz un commit por tarea.
- Pide permiso antes de instalar programas o publicar.
```

## Fuentes

- [Fabric for Minecraft 26.4](https://fabricmc.net/2026/12/08/264.html)
- [UAM Unidad Iztapalapa, Wikipedia](https://es.wikipedia.org/wiki/Universidad_Aut%C3%B3noma_Metropolitana_Unidad_Iztapalapa)
- [Estación UAM-I, Wikipedia](<https://es.wikipedia.org/wiki/UAM-I_(estaci%C3%B3n)>)
- [Iztapalapa, Wikipedia](https://en.wikipedia.org/wiki/Iztapalapa)
