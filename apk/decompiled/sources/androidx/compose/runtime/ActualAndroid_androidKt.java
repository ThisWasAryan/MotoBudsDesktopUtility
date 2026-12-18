package androidx.compose.runtime;

import android.os.Looper;
import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002*\f\b\u0000\u0010\u0001\"\u00020\u00002\u00020\u0000¨\u0006\u0002"}, d2 = {"Landroidx/annotation/CheckResult;", "CheckResult", "runtime_release"}, k = 2, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
public final class ActualAndroid_androidKt {
    public static final Lazy a = LazyKt.b(ActualAndroid_androidKt$DefaultMonotonicFrameClock$2.g);
    public static final long b;

    static {
        long id;
        try {
            id = Looper.getMainLooper().getThread().getId();
        } catch (Exception unused) {
            id = -1;
        }
        b = id;
    }
}
