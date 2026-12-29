# NoNetheriteTemplate

Paper 1.21.11 plugin. Adds nine smithing transform recipes that upgrade diamond tools and armor to netherite using only:

- the diamond item in the base slot
- one Netherite Ingot in the addition slot
- an empty template slot

Supported items: sword, pickaxe, axe, shovel, hoe, helmet, chestplate, leggings, and boots.

The recipes use Paper's `RecipeChoice.empty()` for the template slot and enable data-component copying so enchantments, custom names, damage/durability state, and other supported item data carry over from the diamond item. The recipes accept diamond equipment only; Netherite equipment is not an input and cannot be upgraded by this plugin.

## Build (Windows)

Requires Java 21 JDK and Apache Maven installed and available on PATH. Double-click `BUILD.bat` in this folder. It runs the Maven build and pauses so you can read the result.

You can also build manually from this folder:

```bash
mvn clean package
```

The plugin JAR will be `target/NoNetheriteTemplate.jar`.

## Install

Put the JAR in the server's `plugins` folder and restart the Paper 1.21.11 server.

## Build on GitHub (no local Maven required)

See `GITHUB-BUILD.txt`. The included `.github/workflows/build.yml` automatically builds
the JAR on GitHub Actions whenever you push/commit the project. Download the resulting
`plugin-jar` artifact from the completed workflow run under the repository's Actions tab.
