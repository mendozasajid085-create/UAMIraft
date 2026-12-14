# Changelog

## [0.3.0] - M3. Comal
- Nuevo bloque `antojitosuami:comal` (disco de hierro, 2 px de alto). Se pica con pico.
- Receta: 3 lingotes de hierro en fila.
- Clic derecho con masa: entrega 1 tortilla al instante, solo con calor debajo (fuego, fuego de almas, fogata encendida o lava). Sin calor muestra «El comal está frío».
- Eliminada la receta provisional `tortilla_fogata.json`: la tortilla ahora solo sale del comal.

## [0.2.0] - M2. Ingredientes y chile verde
- Nuevos ingredientes: masa, tortilla, tamal crudo y tamal.
- Cultivo de chile verde: semillas (`semillas_chile_verde`), planta de 4 etapas (`chile_verde_cultivo`) y chile (`chile_verde`).
  - La planta madura suelta 1–3 chiles y semillas extra (con bonificación de fortuna).
  - Semillas en los 16 cofres de aldea vanilla (25 %, 1–3 semillas) vía `LootTableEvents.MODIFY`.
  - 1 chile verde → 2 semillas.
- Recetas: masa (2 trigos sin forma → 1; antes eran 3 en fila y chocaba con el pan), totopos (tortilla en horno/ahumador), salsa verde (frasco + 2 chiles), tamal crudo (masa + pollo crudo + helecho) → tamal (fogata/ahumador).
- **Tortilla en fogata: receta PROVISIONAL (`tortilla_fogata.json`). Eliminar en M3 al agregar el comal.**
- Comida: tortilla y totopos (2, sat. 0.3), tamal (6, sat. 0.6). Salsa verde y chile verde (1, sat. 0.1) se comen con hambre llena y quitan medio corazón (daño mágico, ignora armadura).
- Texturas provisionales originales de 16×16 y nombres en es_mx y en_us.

## [0.1.0] - M1. Primer platillo
- Nueva clase `ModFoods`: único lugar donde se registran comidas e ingredientes.
- Chilaquiles (`antojitosuami:chilaquiles`): 10 de hambre, saturación 0.8, Resistencia al fuego 60 s, devuelve el tazón, pila de 16.
- Receta sin forma: tazón + totopos + salsa verde + cubeta de leche (deja la cubeta vacía).
- Ingredientes `antojitosuami:totopos` y `antojitosuami:salsa_verde` registrados sin receta (se obtienen en M2).
- Texturas provisionales originales de 16×16 y nombres en es_mx y en_us.
- Los objetos aparecen en la pestaña creativa «Comida y bebidas».

## [0.0.1] - M0. Proyecto base
- Proyecto creado desde la plantilla oficial de Fabric (rama 26.4 de fabric-example-mod).
- Minecraft 26.4, Fabric Loader 0.20.1, Fabric API 0.169.3+26.4, Loom 1.19, Gradle 9.8.2, Java 25.
- modid `antojitosuami`, paquete `mx.uami.antojitos`, código de cliente separado.
- Se quitaron los mixins de ejemplo.
- Reglas del proyecto en AGENTS.md.
