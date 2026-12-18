package io.ktor.utils.io.pool;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003¨\u0006\u0004"}, d2 = {"Lio/ktor/utils/io/pool/SingleInstancePool;", "", "T", "Lio/ktor/utils/io/pool/ObjectPool;", "ktor-io"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public abstract class SingleInstancePool<T> implements ObjectPool<T> {
    public static final /* synthetic */ AtomicIntegerFieldUpdater f = AtomicIntegerFieldUpdater.newUpdater(SingleInstancePool.class, "borrowed");
    public static final /* synthetic */ AtomicIntegerFieldUpdater g = AtomicIntegerFieldUpdater.newUpdater(SingleInstancePool.class, "disposed");

    @NotNull
    private volatile /* synthetic */ int borrowed;

    @NotNull
    private volatile /* synthetic */ int disposed;

    @NotNull
    private volatile /* synthetic */ Object instance;

    public abstract void a();

    @Override // io.ktor.utils.io.pool.ObjectPool
    public final void b() {
        if (!g.compareAndSet(this, 0, 1) || this.instance == null) {
            return;
        }
        this.instance = null;
        a();
    }

    public abstract Object c();

    @Override // io.ktor.utils.io.pool.ObjectPool
    public final Object c0() {
        int i;
        do {
            i = this.borrowed;
            if (i != 0) {
                j.m("Instance is already consumed");
                return null;
            }
        } while (!f.compareAndSet(this, i, 1));
        Object objC = c();
        this.instance = objC;
        return objC;
    }

    @Override // io.ktor.utils.io.pool.ObjectPool
    public final void v1(Object obj) {
        obj.getClass();
        if (this.instance != obj) {
            if (this.instance != null || this.borrowed == 0) {
                j.m("Unable to recycle irrelevant instance");
                return;
            } else {
                j.m("Already recycled or an irrelevant instance tried to be recycled");
                return;
            }
        }
        this.instance = null;
        if (g.compareAndSet(this, 0, 1)) {
            a();
        } else {
            j.m("An instance is already disposed");
        }
    }
}
