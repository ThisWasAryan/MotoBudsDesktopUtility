package androidx.tracing;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public final class Trace {
    public static boolean a() {
        return TraceApi29Impl.a();
    }

    public static String b(String str) {
        return str.length() <= 127 ? str : str.substring(0, 127);
    }
}
