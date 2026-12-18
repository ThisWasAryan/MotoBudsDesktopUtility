package androidx.compose.foundation.lazy.layout;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.VectorConvertersKt;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.ParcelableSnapshotMutableFloatState;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.PrimitiveSnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.StructuralEqualityPolicy;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntOffsetKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/lazy/layout/LazyLayoutAnimation;", "", "Companion", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class LazyLayoutAnimation {
    public static final long k = IntOffsetKt.a(Integer.MAX_VALUE, Integer.MAX_VALUE);
    public static final /* synthetic */ int l = 0;
    public final CoroutineScope a;
    public final ParcelableSnapshotMutableState b;
    public final ParcelableSnapshotMutableState c;
    public long d;
    public final Animatable e;
    public final Animatable f;
    public final ParcelableSnapshotMutableState g;
    public final ParcelableSnapshotMutableFloatState h;
    public final Function1 i;
    public long j;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/foundation/lazy/layout/LazyLayoutAnimation$Companion;", "", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    public LazyLayoutAnimation(CoroutineScope coroutineScope) {
        this.a = coroutineScope;
        Boolean bool = Boolean.FALSE;
        this.b = SnapshotStateKt.e(bool, StructuralEqualityPolicy.a);
        this.c = SnapshotStateKt.e(bool, StructuralEqualityPolicy.a);
        long j = k;
        this.d = j;
        long j2 = IntOffset.b;
        Object obj = null;
        int i = 12;
        this.e = new Animatable(new IntOffset(j2), VectorConvertersKt.g, obj, i);
        this.f = new Animatable(Float.valueOf(1.0f), VectorConvertersKt.a, obj, i);
        this.g = SnapshotStateKt.e(new IntOffset(j2), StructuralEqualityPolicy.a);
        this.h = PrimitiveSnapshotStateKt.a(1.0f);
        this.i = new Function1<GraphicsLayerScope, Unit>() { // from class: androidx.compose.foundation.lazy.layout.LazyLayoutAnimation$layerBlock$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj2) {
                ((GraphicsLayerScope) obj2).q(this.g.h.d());
                return Unit.a;
            }
        };
        this.j = j;
    }

    public final void a() {
        if (b()) {
            BuildersKt.c(this.a, null, null, new LazyLayoutAnimation$cancelPlacementAnimation$1(this, null), 3);
        }
    }

    public final boolean b() {
        return ((Boolean) this.b.getF()).booleanValue();
    }

    public final void c(boolean z) {
        this.c.setValue(Boolean.valueOf(z));
    }

    public final void d(boolean z) {
        this.b.setValue(Boolean.valueOf(z));
    }

    public final void e(long j) {
        this.g.setValue(new IntOffset(j));
    }

    public final void f() {
        boolean zB = b();
        CoroutineScope coroutineScope = this.a;
        if (zB) {
            d(false);
            BuildersKt.c(coroutineScope, null, null, new LazyLayoutAnimation$stopAnimations$1(this, null), 3);
        }
        if (((Boolean) this.c.getF()).booleanValue()) {
            c(false);
            BuildersKt.c(coroutineScope, null, null, new LazyLayoutAnimation$stopAnimations$2(this, null), 3);
        }
        e(IntOffset.b);
        this.d = k;
        this.h.l(1.0f);
    }
}
