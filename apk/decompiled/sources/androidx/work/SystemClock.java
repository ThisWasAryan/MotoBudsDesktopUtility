package androidx.work;

import androidx.annotation.RestrictTo;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public class SystemClock implements Clock {
    @Override // androidx.work.Clock
    public final long a() {
        return System.currentTimeMillis();
    }
}
