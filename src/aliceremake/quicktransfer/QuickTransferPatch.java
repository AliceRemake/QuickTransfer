package aliceremake.quicktransfer;

import me.zed_0xff.zombie_buddy.Patch;

public class QuickTransferPatch {
	@Patch(className = "zombie.network.GameServer", methodName = "startServer")
	public static class StartServer {
		@Patch.OnEnter
		public static void onStartServer() {
			QuickTransfer.init();
		}
	}

	@Patch(className = "zombie.core.Transaction", methodName = "getDuration")
	public static class Duration {
		@Patch.OnExit
		public static void onGetDurationExit(@Patch.Return(readOnly = false) float result) {
			result = QuickTransfer.speedUp(result);
		}
	}
}
