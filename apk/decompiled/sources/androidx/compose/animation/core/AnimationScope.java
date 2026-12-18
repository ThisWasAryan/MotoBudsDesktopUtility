package androidx.compose.animation.core;

import androidx.compose.animation.core.AnimationVector;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.StructuralEqualityPolicy;
import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u0001*\b\b\u0001\u0010\u0003*\u00020\u00022\u00020\u0004¨\u0006\u0005"}, d2 = {"Landroidx/compose/animation/core/AnimationScope;", "T", "Landroidx/compose/animation/core/AnimationVector;", "V", "", "animation-core_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class AnimationScope<T, V extends AnimationVector> {
    public final TwoWayConverter a;
    public final Object b;
    public final long c;
    public final Function0 d;
    public final ParcelableSnapshotMutableState e;
    public AnimationVector f;
    public long g;
    public long h = Long.MIN_VALUE;
    public final ParcelableSnapshotMutableState i = SnapshotStateKt.e(Boolean.TRUE, StructuralEqualityPolicy.a);

    public AnimationScope(Object obj, TwoWayConverter twoWayConverter, AnimationVector animationVector, long j, Object obj2, long j2, Function0 function0) {
        this.a = twoWayConverter;
        this.b = obj2;
        this.c = j2;
        this.d = function0;
        this.e = SnapshotStateKt.e(obj, StructuralEqualityPolicy.a);
        this.f = AnimationVectorsKt.a(animationVector);
        this.g = j;
    }

    public final void a() {
        this.i.setValue(Boolean.FALSE);
        this.d.invoke();
    }
}
