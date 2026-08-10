package sunsuke.veganism

import net.fabricmc.api.ModInitializer
import net.fabricmc.fabric.api.event.player.UseItemCallback
import net.minecraft.resources.Identifier
import net.minecraft.world.InteractionHand
import net.minecraft.world.InteractionResult
import net.minecraft.world.entity.player.Player
import net.minecraft.world.level.Level
import org.slf4j.LoggerFactory
import net.minecraft.tags.ItemTags
import net.minecraft.world.item.Items
import net.minecraft.core.registries.BuiltInRegistries

object Veganism : ModInitializer {
	const val MOD_ID: String = "veganism"

	private val LOGGER = LoggerFactory.getLogger(MOD_ID)

	override fun onInitialize() {
		// handle right click
		UseItemCallback.EVENT.register { pl: Player, asdad: Level, hnd: InteractionHand ->
			val stack = pl.getItemInHand(hnd)
			val item = stack.item

			// no milk
			if (stack.`is`(Items.MILK_BUCKET)) {
				return@register InteractionResult.FAIL
			}

			// no meat
			if (stack.`is`(ItemTags.MEAT)) {
				return@register InteractionResult.FAIL
			}

			// 3. no armor
			val resourceLocation = BuiltInRegistries.ITEM.getKey(item)
			if (resourceLocation != null && resourceLocation.path.contains("leather")) { // mod compat
				return@register InteractionResult.FAIL
			}

			InteractionResult.PASS
		}

		LOGGER.info("veganism loaded")
	}

	fun id(path: String): Identifier {
		return Identifier.fromNamespaceAndPath(MOD_ID, path)
	}
}