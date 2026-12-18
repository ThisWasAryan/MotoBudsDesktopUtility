package androidx.compose.runtime.snapshots;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.collection.IdentityArraySet;
import androidx.compose.runtime.internal.StabilityInferred;
import java.util.Arrays;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/runtime/snapshots/NestedMutableSnapshot;", "Landroidx/compose/runtime/snapshots/MutableSnapshot;", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class NestedMutableSnapshot extends MutableSnapshot {
    public final MutableSnapshot o;
    public boolean p;

    public NestedMutableSnapshot(int i, SnapshotIdSet snapshotIdSet, Function1 function1, Function1 function2, MutableSnapshot mutableSnapshot) {
        super(i, snapshotIdSet, function1, function2);
        this.o = mutableSnapshot;
        mutableSnapshot.k();
    }

    @Override // androidx.compose.runtime.snapshots.MutableSnapshot, androidx.compose.runtime.snapshots.Snapshot
    public final void c() {
        if (this.c) {
            return;
        }
        super.c();
        if (this.p) {
            return;
        }
        this.p = true;
        this.o.l();
    }

    @Override // androidx.compose.runtime.snapshots.MutableSnapshot
    public final SnapshotApplyResult v() {
        MutableSnapshot mutableSnapshot = this.o;
        if (mutableSnapshot.m || mutableSnapshot.c) {
            return new SnapshotApplyResult.Failure();
        }
        IdentityArraySet identityArraySet = this.h;
        int i = this.b;
        HashMap mapC = identityArraySet != null ? SnapshotKt.c(mutableSnapshot, this, mutableSnapshot.getA()) : null;
        Object obj = SnapshotKt.c;
        synchronized (obj) {
            try {
                SnapshotKt.d(this);
                if (identityArraySet == null || identityArraySet.f == 0) {
                    a();
                } else {
                    SnapshotApplyResult snapshotApplyResultX = x(this.o.getB(), mapC, this.o.getA());
                    if (!snapshotApplyResultX.equals(SnapshotApplyResult.Success.a)) {
                        return snapshotApplyResultX;
                    }
                    IdentityArraySet h = this.o.getH();
                    if (h != null) {
                        h.b(identityArraySet);
                    } else {
                        this.o.z(identityArraySet);
                        this.h = null;
                    }
                }
                if (this.o.getB() < i) {
                    this.o.u();
                }
                MutableSnapshot mutableSnapshot2 = this.o;
                mutableSnapshot2.r(mutableSnapshot2.getA().c(i).b(this.j));
                this.o.y(i);
                MutableSnapshot mutableSnapshot3 = this.o;
                int i2 = this.d;
                this.d = -1;
                if (i2 >= 0) {
                    int[] iArr = mutableSnapshot3.k;
                    iArr.getClass();
                    int length = iArr.length;
                    int[] iArrCopyOf = Arrays.copyOf(iArr, length + 1);
                    iArrCopyOf[length] = i2;
                    mutableSnapshot3.k = iArrCopyOf;
                } else {
                    mutableSnapshot3.getClass();
                }
                MutableSnapshot mutableSnapshot4 = this.o;
                SnapshotIdSet snapshotIdSet = this.j;
                mutableSnapshot4.getClass();
                synchronized (obj) {
                    mutableSnapshot4.j = mutableSnapshot4.j.g(snapshotIdSet);
                    MutableSnapshot mutableSnapshot5 = this.o;
                    int[] iArrM = this.k;
                    mutableSnapshot5.getClass();
                    if (iArrM.length != 0) {
                        int[] iArr2 = mutableSnapshot5.k;
                        if (iArr2.length != 0) {
                            iArrM = ArraysKt.M(iArr2, iArrM);
                        }
                        mutableSnapshot5.k = iArrM;
                    }
                }
                this.m = true;
                if (!this.p) {
                    this.p = true;
                    this.o.l();
                }
                return SnapshotApplyResult.Success.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
