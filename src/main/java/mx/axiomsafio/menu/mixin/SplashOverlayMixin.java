package mx.axiomsafio.menu.mixin;

import mx.axiomsafio.menu.MenuTextures;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.SplashOverlay;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** Pantalla de carga al abrir Minecraft ("AXIOM STUDIO CARGANDO"). */
@Mixin(SplashOverlay.class)
public abstract class SplashOverlayMixin {
    @Inject(method = "render", at = @At("HEAD"), cancellable = true)
    private void axiomsafio$render(DrawContext ctx, int mouseX, int mouseY, float delta, CallbackInfo ci) {
        ctx.drawTexture(MenuTextures.SPLASH, 0, 0, ctx.getScaledWindowWidth(), ctx.getScaledWindowHeight(),
                0, 0, 1600, 900, 1600, 900);
        ci.cancel();
    }
}
