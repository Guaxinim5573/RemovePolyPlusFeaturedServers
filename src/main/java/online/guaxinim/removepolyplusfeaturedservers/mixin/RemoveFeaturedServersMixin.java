package online.guaxinim.removepolyplusfeaturedservers.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(targets = "org.polyfrost.polyplus.client.featured.FeaturedServers")
public class RemoveFeaturedServersMixin {

	@Inject(at = @At("HEAD"), method = "refresh", cancellable = true)
	private static void refresh(CallbackInfo ci) {
		System.out.println("[RemovePolyPlusFeaturedServers] refresh() cancelled");
		ci.cancel();
	}

	@Inject(at = @At("HEAD"), method = "restoreCache", cancellable = true)
	private static void restoreCache(CallbackInfo ci) {
		System.out.println("[RemovePolyPlusFeaturedServers] restoreCache() cancelled");
		ci.cancel();
	}
}

