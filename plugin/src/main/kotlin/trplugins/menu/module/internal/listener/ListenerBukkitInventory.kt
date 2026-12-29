package trplugins.menu.module.internal.listener

import org.bukkit.entity.Player
import org.bukkit.event.entity.PlayerDeathEvent
import org.bukkit.event.inventory.InventoryOpenEvent
import org.bukkit.event.player.PlayerChangedWorldEvent
import taboolib.common.platform.event.EventPriority
import taboolib.common.platform.event.SubscribeEvent
import trplugins.menu.api.receptacle.vanilla.window.NMS.Companion.useStaticInventory
import trplugins.menu.module.display.MenuSession

/**
 * @author Arasple
 * @date 2020/7/30 11:38
 * Fix the Bukkit inventory GUI incompatibility with other plugins
 */
object ListenerBukkitInventory {

    @SubscribeEvent(priority = EventPriority.HIGHEST)
    fun e(e: InventoryOpenEvent) {
        val player = e.player as Player
        if (player.useStaticInventory()) return

        MenuSession.getSession(player).close(closePacket = false, updateInventory = true)
    }

    @SubscribeEvent(priority = EventPriority.HIGHEST)
    fun e(e: PlayerChangedWorldEvent) {
        MenuSession.getSession(e.player).shut()
    }

    @SubscribeEvent(priority = EventPriority.HIGHEST)
    fun e(e: PlayerDeathEvent) {
        MenuSession.getSession(e.entity).shut()
    }

}