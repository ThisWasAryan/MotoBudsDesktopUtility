package androidx.compose.runtime;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.runtime.internal.ThreadMap;
import androidx.compose.runtime.internal.ThreadMap_jvmKt;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002¨\u0006\u0003"}, d2 = {"Landroidx/compose/runtime/SnapshotThreadLocal;", "T", "", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class SnapshotThreadLocal<T> {
    public final AtomicReference a = new AtomicReference(ThreadMap_jvmKt.a);
    public final Object b = new Object();
    public Object c;

    public final Object a() {
        if (Thread.currentThread().getId() == ActualAndroid_androidKt.b) {
            return this.c;
        }
        ThreadMap threadMap = (ThreadMap) this.a.get();
        int iA = threadMap.a(Thread.currentThread().getId());
        if (iA >= 0) {
            return threadMap.c[iA];
        }
        return null;
    }

    public final void b(Object obj) {
        long id = Thread.currentThread().getId();
        if (id == ActualAndroid_androidKt.b) {
            this.c = obj;
            return;
        }
        synchronized (this.b) {
            ThreadMap threadMap = (ThreadMap) this.a.get();
            int iA = threadMap.a(id);
            if (iA < 0) {
                this.a.set(threadMap.b(id, obj));
            } else {
                threadMap.c[iA] = obj;
            }
        }
    }
}
