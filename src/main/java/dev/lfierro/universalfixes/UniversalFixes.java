package dev.lfierro.universalfixes;

import net.minecraftforge.fml.common.Mod;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * UniversalFixes 2.0 - cross-mod compatibility and crash patches for Luis's modpack.
 *
 * All fixes are mixins (see universalfixes.mixins.json); this class only anchors the mod.
 * Each mixin targets a specific upstream bug and is applied conditionally:
 * the config uses "required": false so a missing target mod only logs a warning.
 */
@Mod(UniversalFixes.MOD_ID)
public class UniversalFixes {

    public static final String MOD_ID = "universalfixes";
    public static final Logger LOGGER = LogManager.getLogger("UniversalFixes");

    public UniversalFixes() {
        LOGGER.info("UniversalFixes 2.0 loaded - cross-mod compatibility patches active");
    }
}
