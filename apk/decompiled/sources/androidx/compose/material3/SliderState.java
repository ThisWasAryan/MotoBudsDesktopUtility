package androidx.compose.material3;

import androidx.compose.foundation.MutatorMutex;
import androidx.compose.foundation.gestures.DragScope;
import androidx.compose.foundation.gestures.DraggableState;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.ParcelableSnapshotMutableFloatState;
import androidx.compose.runtime.ParcelableSnapshotMutableIntState;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.PrimitiveSnapshotStateKt;
import androidx.compose.runtime.SnapshotIntStateKt;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.Stable;
import androidx.compose.runtime.StructuralEqualityPolicy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.ClosedFloatingPointRange;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CoroutineScopeKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@ExperimentalMaterial3Api
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/material3/SliderState;", "Landroidx/compose/foundation/gestures/DraggableState;", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@Stable
@SourceDebugExtension
public final class SliderState implements DraggableState {
    public final ClosedFloatingPointRange a;
    public final ParcelableSnapshotMutableFloatState b;
    public Function1 c;
    public final float[] d;
    public final ParcelableSnapshotMutableIntState e;
    public boolean f;
    public final ParcelableSnapshotMutableFloatState g;
    public final ParcelableSnapshotMutableState h;
    public final Function0 i;
    public final ParcelableSnapshotMutableFloatState j;
    public final ParcelableSnapshotMutableFloatState k;
    public final SliderState$dragScope$1 l;
    public final MutatorMutex m;

    /* JADX WARN: Type inference failed for: r3v4, types: [androidx.compose.material3.SliderState$dragScope$1] */
    public SliderState(float f, ClosedFloatingPointRange closedFloatingPointRange) {
        this.a = closedFloatingPointRange;
        this.b = PrimitiveSnapshotStateKt.a(f);
        float f2 = SliderKt.b;
        this.d = new float[0];
        this.e = SnapshotIntStateKt.a(0);
        this.g = PrimitiveSnapshotStateKt.a(0.0f);
        this.h = SnapshotStateKt.e(Boolean.FALSE, StructuralEqualityPolicy.a);
        this.i = new SliderState$gestureEndAction$1(this);
        this.j = PrimitiveSnapshotStateKt.a(SliderKt.j(((Number) closedFloatingPointRange.b()).floatValue(), ((Number) closedFloatingPointRange.c()).floatValue(), f, 0.0f, 0.0f));
        this.k = PrimitiveSnapshotStateKt.a(0.0f);
        this.l = new DragScope() { // from class: androidx.compose.material3.SliderState$dragScope$1
            @Override // androidx.compose.foundation.gestures.DragScope
            public final void b(float f3) {
                this.a.b(f3);
            }
        };
        this.m = new MutatorMutex();
    }

    @Override // androidx.compose.foundation.gestures.DraggableState
    public final Object a(Function2 function2, Continuation continuation) {
        Object objC = CoroutineScopeKt.c(new SliderState$drag$2(this, function2, null), continuation);
        return objC == CoroutineSingletons.f ? objC : Unit.a;
    }

    public final void b(float f) {
        float f2 = this.e.f();
        ParcelableSnapshotMutableFloatState parcelableSnapshotMutableFloatState = this.g;
        float fMax = Math.max(f2 - (parcelableSnapshotMutableFloatState.d() / 2.0f), 0.0f);
        float fMin = Math.min(parcelableSnapshotMutableFloatState.d() / 2.0f, fMax);
        ParcelableSnapshotMutableFloatState parcelableSnapshotMutableFloatState2 = this.j;
        float fD = parcelableSnapshotMutableFloatState2.d() + f;
        ParcelableSnapshotMutableFloatState parcelableSnapshotMutableFloatState3 = this.k;
        parcelableSnapshotMutableFloatState2.l(parcelableSnapshotMutableFloatState3.d() + fD);
        parcelableSnapshotMutableFloatState3.l(0.0f);
        float fH = SliderKt.h(parcelableSnapshotMutableFloatState2.d(), fMin, fMax, this.d);
        ClosedFloatingPointRange closedFloatingPointRange = this.a;
        float fJ = SliderKt.j(fMin, fMax, fH, ((Number) closedFloatingPointRange.b()).floatValue(), ((Number) closedFloatingPointRange.c()).floatValue());
        if (fJ == this.b.d()) {
            return;
        }
        Function1 function1 = this.c;
        if (function1 != null) {
            function1.i(Float.valueOf(fJ));
        } else {
            d(fJ);
        }
    }

    public final float c() {
        ClosedFloatingPointRange closedFloatingPointRange = this.a;
        return SliderKt.i(((Number) closedFloatingPointRange.b()).floatValue(), ((Number) closedFloatingPointRange.c()).floatValue(), RangesKt.b(this.b.d(), ((Number) closedFloatingPointRange.b()).floatValue(), ((Number) closedFloatingPointRange.c()).floatValue()));
    }

    public final void d(float f) {
        ClosedFloatingPointRange closedFloatingPointRange = this.a;
        this.b.l(SliderKt.h(RangesKt.b(f, ((Number) closedFloatingPointRange.b()).floatValue(), ((Number) closedFloatingPointRange.c()).floatValue()), ((Number) closedFloatingPointRange.b()).floatValue(), ((Number) closedFloatingPointRange.c()).floatValue(), this.d));
    }
}
