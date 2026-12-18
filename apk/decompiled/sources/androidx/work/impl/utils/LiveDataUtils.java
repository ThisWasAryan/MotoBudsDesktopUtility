package androidx.work.impl.utils;

import androidx.annotation.RestrictTo;
import androidx.lifecycle.Observer;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public class LiveDataUtils {

    /* JADX INFO: renamed from: androidx.work.impl.utils.LiveDataUtils$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    class AnonymousClass1 implements Observer<Object> {
        public Object f;

        @Override // androidx.lifecycle.Observer
        public final void e(final Object obj) {
            new Runnable() { // from class: androidx.work.impl.utils.LiveDataUtils.1.1
                @Override // java.lang.Runnable
                public final void run() {
                    throw null;
                }
            };
            throw null;
        }
    }
}
