# Smooth Swapping – how it works

Program flow from the start of a frame to the drawn item.
Boxes with double side lines are subroutines with their own chart below.

## Main flow (once per frame)

```mermaid
flowchart TD
    start(["Frame starts<br/>GameRenderer.render (before 26)<br/>GameRenderer.extract (26+)"])
    isContainer{"Current screen is an<br/>AbstractContainerScreen?"}
    beginFrame["SwapRenderer.beginFrame()<br/>clear the legacy deferred list"]

    subgraph guarded ["try (SwapManager.onFrame)"]
        enabled{"Mod enabled and<br/>not the creative inventory?"}
        resetOff["Clear all swaps<br/>forget the snapshot"]
        frameTime["frameTime = Util.getMillis()<br/>one clock for the whole frame"]
        removeFinished["Remove finished swaps"]
        mouse["Mouse position in slot space<br/>mouse - leftPos - 8, mouse - topPos - 8"]
        detect[["Detection<br/>SwapDetector.detect"]]
    end

    resetError["Log once, clear all swaps<br/>forget the snapshot"]
    screen["The screen draws itself<br/>vanilla or a mod's own render"]
    slots[["Slot rendering<br/>once per drawn slot"]]
    flush[["Flush deferred flying items"]]
    cursor[["Cursor rendering<br/>renderFloatingItem / extractFloatingItem"]]
    finish(["Frame done"])

    start --> isContainer
    isContainer -- no --> finish
    isContainer -- yes --> beginFrame --> enabled
    enabled -- no --> resetOff --> screen
    enabled -- yes --> frameTime --> removeFinished --> mouse --> detect --> screen
    guarded -. exception .-> resetError --> screen
    screen --> slots --> flush --> cursor --> finish
```

Notes:

- Detection runs **before** anything is drawn, so every hook in this frame sees the same swaps and the same `frameTime`.
- Detection starts from `GameRenderer`, not from the screen, so it also runs for screens that override `render` without calling `super` (e.g. Sophisticated).
- When the mod is disabled or an error was caught, there are no swaps. The screen still draws, and every hook just calls the original.
- The `try` only covers the steps inside the box. Exceptions while drawing are not caught there.
- The order slots → flush → cursor is what keeps flying items above every slot but below the carried item.


## Detection (SwapDetector.detect)

```mermaid
flowchart TD
    start(["SwapDetector.detect"])
    valid{"Snapshot still valid?<br/>same screen, same menu,<br/>same number of slots"}
    fresh["Take a fresh snapshot<br/>clear all swaps and the drag state"]
    diff["diff: compare every slot and the cursor with the snapshot<br/>lost items → source, gained items → destination<br/>bundles and shulker boxes: compare their contents"]
    changed{"Anything changed?"}

    subgraph perSource ["for every source that still has swaps flying into it"]
        sameType{"Same item still there?"}
        finish["finishSwapsTo<br/>all of them left"]
        trim["trimSwapsTo<br/>cut to what's still there"]
        keep["Keep the removed swaps on the source<br/>(inFlight)"]
    end

    collect["cursorCollected?<br/>carried stack grew by a double-click"]
    pairs["candidatePairs<br/>same item, closest first"]
    create[["Create swaps<br/>createSwaps"]]
    snapshot["Take a new snapshot"]
    drag["Remember the drag state<br/>running? over which slots?"]
    done(["Done"])

    start --> valid
    valid -- no --> fresh --> done
    valid -- yes --> diff --> changed
    changed -- no --> drag
    changed -- yes --> sameType
    sameType -- no --> finish --> keep
    sameType -- yes --> trim --> keep
    keep --> collect --> pairs --> create --> snapshot --> drag --> done
```

Notes:

- Slots are compared by index, never by stack identity or hash codes.
- Items that only appear or only disappear (nothing to pair with) don't animate, like in vanilla.
- The removed swaps are what lets interrupted items continue from mid-air instead of jumping back to their slot.
