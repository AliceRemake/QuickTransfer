package aliceremake.quicktransfer;

import java.lang.reflect.Method;

public final class QuickTransfer {
	private static volatile int speed = 1;

	private QuickTransfer() {}

	public static void init() {
		try {
			ClassLoader loader = QuickTransfer.class.getClassLoader();
			boolean server = Class.forName("zombie.network.GameServer", false, loader).getField("server").getBoolean(null);
			if (!server) {
				speed = 1;
				return;
			}
			Method rawget = Class.forName("se.krka.kahlua.vm.KahluaTable", false, loader).getMethod("rawget", Object.class);
			Object value = Class.forName("zombie.Lua.LuaManager", false, loader).getField("env").get(null);
			for (String key : new String[] { "SandboxVars", "QuickTransfer", "Speed" }) {
				value = rawget.invoke(value, key);
			}
			speed = ((Number) value).intValue();
		} catch (Throwable ignored) {
			speed = 1;
		}
	}

	public static float speedUp(float vanilla) {
		return vanilla / speed;
	}
}
