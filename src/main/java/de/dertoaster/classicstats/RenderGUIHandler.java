package de.dertoaster.classicstats;

import net.minecraft.client.Minecraft;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RenderGuiEvent;

@EventBusSubscriber(modid = ClassicStatsMod.MODID, value = Dist.CLIENT)
public class RenderGUIHandler {

	protected static final Minecraft mc = Minecraft.getInstance();

	@SubscribeEvent
	public static void onGameOverlayRender(RenderGuiEvent.Post event) {
		OverlayStatistics.render(mc, event.getGuiGraphics());
	}

}
