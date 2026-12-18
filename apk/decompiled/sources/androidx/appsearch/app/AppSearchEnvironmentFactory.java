package androidx.appsearch.app;

import androidx.annotation.RestrictTo;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public class AppSearchEnvironmentFactory {
    public static volatile JetpackAppSearchEnvironment a;

    public static AppSearchEnvironment a() {
        JetpackAppSearchEnvironment jetpackAppSearchEnvironment;
        JetpackAppSearchEnvironment jetpackAppSearchEnvironment2 = a;
        if (jetpackAppSearchEnvironment2 != null) {
            return jetpackAppSearchEnvironment2;
        }
        synchronized (AppSearchEnvironmentFactory.class) {
            try {
                jetpackAppSearchEnvironment = a;
                if (jetpackAppSearchEnvironment == null) {
                    jetpackAppSearchEnvironment = new JetpackAppSearchEnvironment();
                    a = jetpackAppSearchEnvironment;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return jetpackAppSearchEnvironment;
    }
}
