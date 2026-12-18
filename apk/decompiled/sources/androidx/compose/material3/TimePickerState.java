package androidx.compose.material3;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimatableKt;
import androidx.compose.foundation.MutatorMutex;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.ParcelableSnapshotMutableFloatState;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.PrimitiveSnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.Stable;
import androidx.compose.runtime.State;
import androidx.compose.runtime.StructuralEqualityPolicy;
import androidx.compose.ui.unit.DpKt;
import androidx.compose.ui.unit.DpOffset;
import androidx.compose.ui.unit.IntOffset;
import defpackage.j;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@ExperimentalMaterial3Api
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Landroidx/compose/material3/TimePickerState;", "", "Companion", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@Stable
@SourceDebugExtension
public final class TimePickerState {
    public final boolean a;
    public final State b;
    public final ParcelableSnapshotMutableState c;
    public final ParcelableSnapshotMutableState d;
    public final ParcelableSnapshotMutableState e;
    public final ParcelableSnapshotMutableState f;
    public final ParcelableSnapshotMutableFloatState g;
    public final ParcelableSnapshotMutableFloatState h;
    public final MutatorMutex i;
    public final State j;
    public final Animatable k;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/material3/TimePickerState$Companion;", "", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    public TimePickerState(int i, int i2, final boolean z) {
        if (i < 0 || i >= 24) {
            j.x("initialHour should in [0..23] range");
            throw null;
        }
        if (i2 < 0 || i2 >= 60) {
            j.x("initialMinute should be in [0..59] range");
            throw null;
        }
        this.a = z;
        this.b = SnapshotStateKt.c(SnapshotStateKt.l(), new Function0<DpOffset>() { // from class: androidx.compose.material3.TimePickerState$selectorPos$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                float f;
                TimePickerState timePickerState = this.g;
                boolean zBooleanValue = ((Boolean) timePickerState.f.getF()).booleanValue();
                Animatable animatable = timePickerState.k;
                if (z && zBooleanValue && timePickerState.b() == 0) {
                    List list = TimePickerKt.a;
                    f = 69.0f;
                } else {
                    List list2 = TimePickerKt.a;
                    f = 101.0f;
                }
                float f2 = (f - 24.0f) + 24.0f;
                return new DpOffset(DpKt.a((((float) Math.cos(((Number) animatable.d()).floatValue())) * f2) + 128.0f, (f2 * ((float) Math.sin(((Number) animatable.d()).floatValue()))) + 128.0f));
            }
        });
        this.c = SnapshotStateKt.e(new IntOffset(IntOffset.b), StructuralEqualityPolicy.a);
        this.d = SnapshotStateKt.e(new Selection(0), StructuralEqualityPolicy.a);
        this.e = SnapshotStateKt.e(Boolean.valueOf(i >= 12 && !z), StructuralEqualityPolicy.a);
        this.f = SnapshotStateKt.e(Boolean.valueOf(i >= 12), StructuralEqualityPolicy.a);
        ParcelableSnapshotMutableFloatState parcelableSnapshotMutableFloatStateA = PrimitiveSnapshotStateKt.a(((i % 12) * 0.5235988f) - 1.5707964f);
        this.g = parcelableSnapshotMutableFloatStateA;
        this.h = PrimitiveSnapshotStateKt.a((i2 * 0.10471976f) - 1.5707964f);
        this.i = new MutatorMutex();
        this.j = SnapshotStateKt.d(new Function0<Boolean>() { // from class: androidx.compose.material3.TimePickerState$isAfternoon$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                TimePickerState timePickerState = this.g;
                return Boolean.valueOf((timePickerState.a && ((Boolean) timePickerState.f.getF()).booleanValue()) || ((Boolean) timePickerState.e.getF()).booleanValue());
            }
        });
        this.k = AnimatableKt.a(parcelableSnapshotMutableFloatStateA.d());
    }

    public static int d(float f) {
        return ((int) ((((double) f) + 1.6231562058117728d) / 0.10471975803375244d)) % 60;
    }

    public final long a() {
        return ((IntOffset) this.c.getF()).a;
    }

    public final int b() {
        return ((Selection) this.d.getF()).a;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0082, code lost:
    
        if (androidx.compose.animation.core.Animatable.b(r9, r10, r3, null, null, r6, 12) == r0) goto L22;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object c(kotlin.coroutines.jvm.internal.ContinuationImpl r10) {
        /*
            r9 = this;
            boolean r0 = r10 instanceof androidx.compose.material3.TimePickerState$settle$1
            if (r0 == 0) goto L14
            r0 = r10
            androidx.compose.material3.TimePickerState$settle$1 r0 = (androidx.compose.material3.TimePickerState$settle$1) r0
            int r1 = r0.m
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.m = r1
        L12:
            r6 = r0
            goto L1a
        L14:
            androidx.compose.material3.TimePickerState$settle$1 r0 = new androidx.compose.material3.TimePickerState$settle$1
            r0.<init>(r9, r10)
            goto L12
        L1a:
            java.lang.Object r10 = r6.k
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.f
            int r1 = r6.m
            r2 = 2
            r3 = 1
            r4 = 0
            if (r1 == 0) goto L3e
            if (r1 == r3) goto L33
            if (r1 != r2) goto L2d
            kotlin.ResultKt.b(r10)
            goto L85
        L2d:
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j.m(r9)
            return r4
        L33:
            kotlin.Pair r9 = r6.j
            androidx.compose.material3.TimePickerState r1 = r6.i
            kotlin.ResultKt.b(r10)
            r8 = r1
            r1 = r9
            r9 = r8
            goto L66
        L3e:
            kotlin.ResultKt.b(r10)
            androidx.compose.animation.core.Animatable r10 = r9.k
            java.lang.Object r1 = r10.d()
            java.lang.Number r1 = (java.lang.Number) r1
            float r1 = r1.floatValue()
            androidx.compose.runtime.ParcelableSnapshotMutableFloatState r5 = r9.h
            float r5 = r5.d()
            kotlin.Pair r1 = androidx.compose.material3.TimePickerKt.a(r1, r5)
            java.lang.Object r5 = r1.f
            r6.i = r9
            r6.j = r1
            r6.m = r3
            java.lang.Object r10 = r10.e(r5, r6)
            if (r10 != r0) goto L66
            goto L84
        L66:
            androidx.compose.animation.core.Animatable r9 = r9.k
            java.lang.Object r10 = r1.g
            r1 = 0
            r3 = 6
            r5 = 200(0xc8, float:2.8E-43)
            androidx.compose.animation.core.TweenSpec r3 = androidx.compose.animation.core.AnimationSpecKt.d(r5, r1, r4, r3)
            r6.i = r4
            r6.j = r4
            r6.m = r2
            r4 = 0
            r5 = 0
            r7 = 12
            r1 = r9
            r2 = r10
            java.lang.Object r9 = androidx.compose.animation.core.Animatable.b(r1, r2, r3, r4, r5, r6, r7)
            if (r9 != r0) goto L85
        L84:
            return r0
        L85:
            kotlin.Unit r9 = kotlin.Unit.a
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.TimePickerState.c(kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }
}
