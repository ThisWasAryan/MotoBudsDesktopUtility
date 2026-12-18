package io.ktor.network.selector;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0002\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0001:\u0002\u0003\u0004¨\u0006\u0005"}, d2 = {"Lio/ktor/network/selector/LockFreeMPSCQueueCore;", "", "E", "Placeholder", "Companion", "ktor-network"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
final class LockFreeMPSCQueueCore<E> {
    public final int a;
    public final int b;
    public final AtomicReferenceArray c;

    @NotNull
    private volatile /* synthetic */ Object nextRef = null;

    @NotNull
    private volatile /* synthetic */ long stateRef = 0;
    public static final LockFreeMPSCQueueCore$Companion$REMOVE_FROZEN$1 f = new LockFreeMPSCQueueCore$Companion$REMOVE_FROZEN$1();
    public static final /* synthetic */ AtomicReferenceFieldUpdater d = AtomicReferenceFieldUpdater.newUpdater(LockFreeMPSCQueueCore.class, Object.class, "nextRef");
    public static final /* synthetic */ AtomicLongFieldUpdater e = AtomicLongFieldUpdater.newUpdater(LockFreeMPSCQueueCore.class, "stateRef");

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u000e\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0004R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\u0004R\u0014\u0010\f\u001a\u00020\b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\nR\u0014\u0010\r\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\u0004R\u0014\u0010\u000e\u001a\u00020\b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\nR\u0014\u0010\u000f\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\u0004R\u0014\u0010\u0010\u001a\u00020\b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\nR\u0014\u0010\u0011\u001a\u00020\u00018\u0000X\u0081\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0013\u001a\u00020\u00028\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0013\u0010\u0004R\u0014\u0010\u0014\u001a\u00020\u00028\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0014\u0010\u0004R\u0014\u0010\u0015\u001a\u00020\u00028\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0015\u0010\u0004¨\u0006\u0016"}, d2 = {"Lio/ktor/network/selector/LockFreeMPSCQueueCore$Companion;", "", "", "INITIAL_CAPACITY", "I", "CAPACITY_BITS", "MAX_CAPACITY_MASK", "HEAD_SHIFT", "", "HEAD_MASK", "J", "TAIL_SHIFT", "TAIL_MASK", "FROZEN_SHIFT", "FROZEN_MASK", "CLOSED_SHIFT", "CLOSED_MASK", "REMOVE_FROZEN", "Ljava/lang/Object;", "ADD_SUCCESS", "ADD_FROZEN", "ADD_CLOSED", "ktor-network"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/network/selector/LockFreeMPSCQueueCore$Placeholder;", "", "ktor-network"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Placeholder {
    }

    public LockFreeMPSCQueueCore(int i) {
        this.a = i;
        int i2 = i - 1;
        this.b = i2;
        this.c = new AtomicReferenceArray(i);
        if (i2 > 1073741823) {
            j.m("Check failed.");
            throw null;
        }
        if ((i & i2) == 0) {
            return;
        }
        j.m("Check failed.");
        throw null;
    }

    public final boolean a() {
        long j = this.stateRef;
        return ((int) (1073741823 & j)) == ((int) ((j & 1152921503533105152L) >> 30));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final LockFreeMPSCQueueCore b() {
        long j;
        LockFreeMPSCQueueCore<E> lockFreeMPSCQueueCore;
        while (true) {
            j = this.stateRef;
            if ((j & 1152921504606846976L) != 0) {
                lockFreeMPSCQueueCore = this;
                break;
            }
            long j2 = j | 1152921504606846976L;
            lockFreeMPSCQueueCore = this;
            if (e.compareAndSet(lockFreeMPSCQueueCore, j, j2)) {
                j = j2;
                break;
            }
            this = lockFreeMPSCQueueCore;
        }
        while (true) {
            LockFreeMPSCQueueCore lockFreeMPSCQueueCore2 = (LockFreeMPSCQueueCore) lockFreeMPSCQueueCore.nextRef;
            if (lockFreeMPSCQueueCore2 != null) {
                return lockFreeMPSCQueueCore2;
            }
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = d;
            LockFreeMPSCQueueCore lockFreeMPSCQueueCore3 = new LockFreeMPSCQueueCore(lockFreeMPSCQueueCore.a * 2);
            int i = (int) (1073741823 & j);
            int i2 = (int) ((1152921503533105152L & j) >> 30);
            while (true) {
                int i3 = lockFreeMPSCQueueCore.b;
                int i4 = i & i3;
                if (i4 == (i3 & i2)) {
                    break;
                }
                AtomicReferenceArray atomicReferenceArray = lockFreeMPSCQueueCore3.c;
                int i5 = lockFreeMPSCQueueCore3.b & i;
                Object placeholder = lockFreeMPSCQueueCore.c.get(i4);
                if (placeholder == null) {
                    placeholder = new Placeholder();
                }
                atomicReferenceArray.set(i5, placeholder);
                i++;
            }
            lockFreeMPSCQueueCore3.stateRef = (-1152921504606846977L) & j;
            while (!atomicReferenceFieldUpdater.compareAndSet(lockFreeMPSCQueueCore, null, lockFreeMPSCQueueCore3) && atomicReferenceFieldUpdater.get(lockFreeMPSCQueueCore) == null) {
            }
        }
    }

    public final Object c() {
        Object obj;
        LockFreeMPSCQueueCore<E> lockFreeMPSCQueueCoreB = this;
        long j = lockFreeMPSCQueueCoreB.stateRef;
        if ((j & 1152921504606846976L) != 0) {
            return f;
        }
        int i = (int) (j & 1073741823);
        int i2 = lockFreeMPSCQueueCoreB.b;
        int i3 = ((int) ((1152921503533105152L & j) >> 30)) & i2;
        int i4 = i2 & i;
        if (i3 == i4 || (obj = lockFreeMPSCQueueCoreB.c.get(i4)) == null || (obj instanceof Placeholder)) {
            return null;
        }
        long j2 = (i + 1) & 1073741823;
        if (e.compareAndSet(lockFreeMPSCQueueCoreB, j, (j & (-1073741824)) | j2)) {
            lockFreeMPSCQueueCoreB.c.set(lockFreeMPSCQueueCoreB.b & i, null);
            return obj;
        }
        while (true) {
            long j3 = lockFreeMPSCQueueCoreB.stateRef;
            int i5 = (int) (j3 & 1073741823);
            if (i5 != i) {
                j.m("This queue can have only one consumer");
                return null;
            }
            if ((j3 & 1152921504606846976L) != 0) {
                lockFreeMPSCQueueCoreB = lockFreeMPSCQueueCoreB.b();
            } else {
                LockFreeMPSCQueueCore<E> lockFreeMPSCQueueCore = lockFreeMPSCQueueCoreB;
                if (e.compareAndSet(lockFreeMPSCQueueCore, j3, (j3 & (-1073741824)) | j2)) {
                    lockFreeMPSCQueueCore.c.set(i5 & lockFreeMPSCQueueCore.b, null);
                    lockFreeMPSCQueueCoreB = null;
                } else {
                    lockFreeMPSCQueueCoreB = lockFreeMPSCQueueCore;
                }
            }
            if (lockFreeMPSCQueueCoreB == null) {
                return obj;
            }
        }
    }
}
