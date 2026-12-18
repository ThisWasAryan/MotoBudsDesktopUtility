package io.ktor.utils.io.pool;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import defpackage.wa;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003¨\u0006\u0004"}, d2 = {"Lio/ktor/utils/io/pool/DefaultPool;", "", "T", "Lio/ktor/utils/io/pool/ObjectPool;", "ktor-io"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public abstract class DefaultPool<T> implements ObjectPool<T> {
    public static final /* synthetic */ AtomicLongFieldUpdater j = AtomicLongFieldUpdater.newUpdater(DefaultPool.class, "top");
    public final int f;
    public final int g;
    public final AtomicReferenceArray h;
    public final int[] i;

    @NotNull
    private volatile /* synthetic */ long top;

    public DefaultPool(int i) {
        if (i <= 0) {
            j.v(wa.e(i, "capacity should be positive but it is "));
            throw null;
        }
        if (i > 536870911) {
            j.v(wa.e(i, "capacity should be less or equal to 536870911 but it is "));
            throw null;
        }
        this.top = 0L;
        int iHighestOneBit = Integer.highestOneBit((i * 4) - 1) * 2;
        this.f = iHighestOneBit;
        this.g = Integer.numberOfLeadingZeros(iHighestOneBit) + 1;
        int i2 = iHighestOneBit + 1;
        this.h = new AtomicReferenceArray(i2);
        this.i = new int[i2];
    }

    @Override // io.ktor.utils.io.pool.ObjectPool
    public final void b() {
        while (d() != null) {
        }
    }

    public abstract Object c();

    @Override // io.ktor.utils.io.pool.ObjectPool
    public final Object c0() {
        Object objD = d();
        return objD != null ? a(objD) : c();
    }

    public final Object d() {
        int i;
        DefaultPool<T> defaultPool;
        while (true) {
            long j2 = this.top;
            if (j2 != 0) {
                long j3 = ((j2 >> 32) & 4294967295L) + 1;
                i = (int) (4294967295L & j2);
                if (i != 0) {
                    defaultPool = this;
                    if (j.compareAndSet(defaultPool, j2, (j3 << 32) | ((long) this.i[i]))) {
                        break;
                    }
                    this = defaultPool;
                }
            }
            i = 0;
            defaultPool = this;
            break;
        }
        if (i == 0) {
            return null;
        }
        return defaultPool.h.getAndSet(i, null);
    }

    public void e(Object obj) {
        obj.getClass();
    }

    @Override // io.ktor.utils.io.pool.ObjectPool
    public final void v1(Object obj) {
        DefaultPool<T> defaultPool;
        obj.getClass();
        e(obj);
        int iIdentityHashCode = ((System.identityHashCode(obj) * (-1640531527)) >>> this.g) + 1;
        int i = 0;
        while (i < 8) {
            AtomicReferenceArray atomicReferenceArray = this.h;
            while (true) {
                if (!atomicReferenceArray.compareAndSet(iIdentityHashCode, null, obj)) {
                    defaultPool = this;
                    if (atomicReferenceArray.get(iIdentityHashCode) != null) {
                        break;
                    } else {
                        this = defaultPool;
                    }
                } else {
                    if (iIdentityHashCode <= 0) {
                        j.x("index should be positive");
                        return;
                    }
                    while (true) {
                        long j2 = this.top;
                        long j3 = ((((j2 >> 32) & 4294967295L) + 1) << 32) | ((long) iIdentityHashCode);
                        this.i[iIdentityHashCode] = (int) (4294967295L & j2);
                        DefaultPool<T> defaultPool2 = this;
                        if (j.compareAndSet(defaultPool2, j2, j3)) {
                            return;
                        } else {
                            this = defaultPool2;
                        }
                    }
                }
            }
            iIdentityHashCode--;
            if (iIdentityHashCode == 0) {
                iIdentityHashCode = defaultPool.f;
            }
            i++;
            this = defaultPool;
        }
    }

    public Object a(Object obj) {
        return obj;
    }
}
