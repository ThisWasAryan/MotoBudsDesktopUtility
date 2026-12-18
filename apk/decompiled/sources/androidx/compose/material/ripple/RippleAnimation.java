package androidx.compose.material.ripple;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimatableKt;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.StructuralEqualityPolicy;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.geometry.Offset;
import defpackage.j;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CompletableDeferredKt;
import kotlinx.coroutines.CoroutineScopeKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/material/ripple/RippleAnimation;", "", "material-ripple_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class RippleAnimation {
    public Offset a;
    public final float b;
    public final boolean c;
    public Float d;
    public Float e;
    public Offset f;
    public final Animatable g = AnimatableKt.a(0.0f);
    public final Animatable h = AnimatableKt.a(0.0f);
    public final Animatable i = AnimatableKt.a(0.0f);
    public final CompletableDeferred j = CompletableDeferredKt.a(null);
    public final ParcelableSnapshotMutableState k;
    public final ParcelableSnapshotMutableState l;

    public RippleAnimation(Offset offset, float f, boolean z) {
        this.a = offset;
        this.b = f;
        this.c = z;
        Boolean bool = Boolean.FALSE;
        this.k = SnapshotStateKt.e(bool, StructuralEqualityPolicy.a);
        this.l = SnapshotStateKt.e(bool, StructuralEqualityPolicy.a);
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0080  */
    /* JADX WARN: Code duplicated, block: B:34:0x0084 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(ContinuationImpl continuationImpl) {
        RippleAnimation$animate$1 rippleAnimation$animate$1;
        Object objC;
        if (continuationImpl instanceof RippleAnimation$animate$1) {
            rippleAnimation$animate$1 = (RippleAnimation$animate$1) continuationImpl;
            int i = rippleAnimation$animate$1.l;
            if ((i & Integer.MIN_VALUE) != 0) {
                rippleAnimation$animate$1.l = i - Integer.MIN_VALUE;
            } else {
                rippleAnimation$animate$1 = new RippleAnimation$animate$1(this, continuationImpl);
            }
        } else {
            rippleAnimation$animate$1 = new RippleAnimation$animate$1(this, continuationImpl);
        }
        Object obj = rippleAnimation$animate$1.j;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i2 = rippleAnimation$animate$1.l;
        Unit unit = Unit.a;
        if (i2 == 0) {
            ResultKt.b(obj);
            rippleAnimation$animate$1.i = this;
            rippleAnimation$animate$1.l = 1;
            Object objC2 = CoroutineScopeKt.c(new RippleAnimation$fadeIn$2(this, null), rippleAnimation$animate$1);
            if (objC2 != coroutineSingletons) {
                objC2 = unit;
            }
            if (objC2 != coroutineSingletons) {
            }
            return coroutineSingletons;
        }
        if (i2 == 1) {
            this = rippleAnimation$animate$1.i;
            ResultKt.b(obj);
        } else {
            if (i2 != 2) {
                if (i2 == 3) {
                    ResultKt.b(obj);
                    return unit;
                }
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            this = rippleAnimation$animate$1.i;
            ResultKt.b(obj);
        }
        rippleAnimation$animate$1.i = null;
        rippleAnimation$animate$1.l = 3;
        this.getClass();
        objC = CoroutineScopeKt.c(new RippleAnimation$fadeOut$2(this, null), rippleAnimation$animate$1);
        if (objC != coroutineSingletons) {
            objC = unit;
        }
        if (objC != coroutineSingletons) {
            return coroutineSingletons;
        }
        return unit;
        this.k.setValue(Boolean.TRUE);
        CompletableDeferred completableDeferred = this.j;
        rippleAnimation$animate$1.i = this;
        rippleAnimation$animate$1.l = 2;
        if (completableDeferred.b0(rippleAnimation$animate$1) != coroutineSingletons) {
            rippleAnimation$animate$1.i = null;
            rippleAnimation$animate$1.l = 3;
            this.getClass();
            objC = CoroutineScopeKt.c(new RippleAnimation$fadeOut$2(this, null), rippleAnimation$animate$1);
            if (objC != coroutineSingletons) {
                objC = unit;
            }
            if (objC != coroutineSingletons) {
                return unit;
            }
        }
        return coroutineSingletons;
    }
}
