package retrofit2;

import java.lang.invoke.MethodHandles;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
class Platform {

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static final class Android extends Platform {

        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        public static final class MainThreadExecutor implements Executor {
            @Override // java.util.concurrent.Executor
            public final void execute(Runnable runnable) {
                throw null;
            }
        }
    }

    static {
        if ("Dalvik".equals(System.getProperty("java.vm.name"))) {
            new Android();
        } else {
            new Platform();
        }
    }

    public Platform() {
        try {
            MethodHandles.Lookup.class.getDeclaredConstructor(Class.class, Integer.TYPE).setAccessible(true);
        } catch (NoClassDefFoundError | NoSuchMethodException unused) {
        }
    }
}
