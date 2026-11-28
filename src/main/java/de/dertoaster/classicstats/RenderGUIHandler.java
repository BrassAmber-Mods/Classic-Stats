package de.dertoaster.classicstats;

import net.minecraft.client.Minecraft;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RenderGuiEvent;

@EventBusSubscriber(modid = ClassicStatsMod.MODID, value = Dist.CLIENT)
public class RenderGUIHandler {

	@SubscribeEvent
	public static void onGameOverlayRender(RenderGuiEvent.Post event) {
		OverlayStatistics.render(Minecraft.getInstance(), event.getGuiGraphics());
	}

}
