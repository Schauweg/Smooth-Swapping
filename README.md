# Smooth Swapping

[![Modrinth Downloads](https://img.shields.io/modrinth/dt/smooth-swapping?logo=modrinth&logoColor=%2300AF5C&color=%2300AF5C)](https://modrinth.com/mod/smooth-swapping)
[![CurseForge Downloads](https://img.shields.io/curseforge/dt/513689?logo=curseforge&logoColor=%23F16436&color=%23F16436)](https://www.curseforge.com/minecraft/mc-mods/smooth-swapping)

Smooth Swapping is a client-side mod that animates item movement inside inventories.

![Animation of items swapping in an inventory](https://cdn.modrinth.com/data/ydZic5r4/images/6c973871b4d7caf25ba74f51aa58ebccbd0b7c2f.webp)

## Features

- Items fly smoothly from slot to slot instead of jumping
- Picking items up with the cursor and putting them down is animated too (can be turned off for simple clicks)
- Works no matter what moved the items: clicks, shift-clicks, hoppers, sorting mods or the server
- Items moving into and out of bundles are animated
- Items that get moved again while still flying continue from where they are

## Settings

![The settings menu with the animation curve and preview inventory](https://cdn.modrinth.com/data/ydZic5r4/images/7745b74a39786a5e2369130dbc8876b1d5aaf563.webp)

- Toggle to enable and disable the mod
- Animation mode: every swap takes the same time, or every item moves at the same speed
- Slider to adjust the animation speed
- Toggle to animate simple cursor clicks (picking up and putting down a stack)
- Graph to change the animation curve
    - Right-click on an empty space to create a new curve point
    - Left-click and drag a point to move it. The first and last point can't be moved
    - Right-click on a point to delete it
- Small inventory to preview your animation

## Compatibility

| | |
|---|---|
| Minecraft | 1.19+ |
| Loaders | Fabric, NeoForge, Forge |
| Side | Client only - works on any server |

### Requirements

- [ShwgConfig](https://modrinth.com/mod/shwgconfig) (all loaders)
- [Fabric API](https://modrinth.com/mod/fabric-api) (Fabric only)
- [Mod Menu](https://modrinth.com/mod/modmenu) (Fabric only, optional, to open the settings)

Built with [Stonecraft](https://stonecraft.meza.gg/) (Stonecutter + Architectury).

## Downloads

- [Modrinth](https://modrinth.com/mod/smooth-swapping)
- [CurseForge](https://www.curseforge.com/minecraft/mc-mods/smooth-swapping)

## For mod developers

The mod ID is `smooth_swapping`. Other mods can check whether an item is currently being drawn as a flying item with
[`SmoothSwappingApi`](src/main/java/dev/shwg/smoothswapping/api/SmoothSwappingApi.java), for example to skip or adjust their own item rendering:

```java
@Inject(method = "renderItem(Lnet/minecraft/world/item/ItemStack;II)V", at = @At("HEAD"))
private void onRenderItem(ItemStack stack, int x, int y, CallbackInfo ci) {
    if (SmoothSwappingApi.isSwapStack(stack)) {
        // this draw call is a flying item
    }
}
```

- The check only works during the draw call of the item. Outside of it, it always returns `false`.
- Slot swaps are drawn through `renderItem(ItemStack, int, int, int)` (with the seed), cursor swaps through `renderItem(ItemStack, int, int)`, so check both (named `item(...)` on 26.x; on versions before 1.20 use `ItemRenderer.renderAndDecorateItem`).
- The flight is applied through the current pose: drawing at `x`/`y` with the same graphics lands on the flying item.

## Issues & Suggestions

Found a bug or have an idea? Please open an [issue](../../issues). For bugs, include your Minecraft version, mod loader and, if possible, your log.

## License

This project is licensed under the [Mozilla Public License 2.0](LICENSE).
