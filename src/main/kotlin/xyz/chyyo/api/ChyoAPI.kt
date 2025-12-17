package xyz.chyyo.api

import org.bukkit.plugin.java.JavaPlugin


class ChyoAPI : JavaPlugin() {

  //  private val logger = LoggerFactory.getLogger("chyoAPI")



    override fun onEnable() {
        logger.info("chyoAPI has been enabled.")

        // Plugin startup logic
    }

    override fun onDisable() {
        logger.info("chyoAPI has been disabled.")
        // Plugin shutdown logic
    }
}
