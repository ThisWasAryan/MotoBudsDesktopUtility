package androidx.compose.material3;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.VectorConvertersKt;
import androidx.compose.foundation.interaction.HoverInteraction;
import androidx.compose.foundation.interaction.Interaction;
import androidx.compose.foundation.interaction.PressInteraction;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.ui.unit.Dp;
import defpackage.j;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/material3/FloatingActionButtonElevationAnimatable;", "", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
final class FloatingActionButtonElevationAnimatable {
    public final Animatable a = new Animatable(new Dp(6.0f), VectorConvertersKt.c, null, 12);
    public Interaction b;
    public Interaction c;

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v3, types: [java.lang.Object, kotlin.Unit] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    public final Object a(Interaction interaction, ContinuationImpl continuationImpl) {
        FloatingActionButtonElevationAnimatable$animateElevation$1 floatingActionButtonElevationAnimatable$animateElevation$1;
        ?? r5;
        Animatable animatable = this.a;
        if (continuationImpl instanceof FloatingActionButtonElevationAnimatable$animateElevation$1) {
            floatingActionButtonElevationAnimatable$animateElevation$1 = (FloatingActionButtonElevationAnimatable$animateElevation$1) continuationImpl;
            int i = floatingActionButtonElevationAnimatable$animateElevation$1.m;
            if ((i & Integer.MIN_VALUE) != 0) {
                floatingActionButtonElevationAnimatable$animateElevation$1.m = i - Integer.MIN_VALUE;
            } else {
                floatingActionButtonElevationAnimatable$animateElevation$1 = new FloatingActionButtonElevationAnimatable$animateElevation$1(this, continuationImpl);
            }
        } else {
            floatingActionButtonElevationAnimatable$animateElevation$1 = new FloatingActionButtonElevationAnimatable$animateElevation$1(this, continuationImpl);
        }
        Object obj = floatingActionButtonElevationAnimatable$animateElevation$1.k;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i2 = floatingActionButtonElevationAnimatable$animateElevation$1.m;
        try {
            if (i2 == 0) {
                ResultKt.b(obj);
                float f = 6.0f;
                if (!(interaction instanceof PressInteraction.Press) && (interaction instanceof HoverInteraction.Enter)) {
                    f = 8.0f;
                }
                this.c = interaction;
                this = this;
                if (!Dp.a(((Dp) animatable.e.getF()).f, f)) {
                    Interaction interaction2 = this.b;
                    floatingActionButtonElevationAnimatable$animateElevation$1.i = this;
                    floatingActionButtonElevationAnimatable$animateElevation$1.j = interaction;
                    floatingActionButtonElevationAnimatable$animateElevation$1.m = 1;
                    this = this;
                    if (ElevationKt.a(animatable, f, interaction2, interaction, floatingActionButtonElevationAnimatable$animateElevation$1) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                }
            } else {
                if (i2 != 1) {
                    j.m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                interaction = floatingActionButtonElevationAnimatable$animateElevation$1.j;
                FloatingActionButtonElevationAnimatable floatingActionButtonElevationAnimatable = (FloatingActionButtonElevationAnimatable) floatingActionButtonElevationAnimatable$animateElevation$1.i;
                ResultKt.b(obj);
                r5 = floatingActionButtonElevationAnimatable;
            }
            r5.b = interaction;
            this = Unit.a;
            return this;
        } catch (Throwable th) {
            this.b = interaction;
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(ContinuationImpl continuationImpl) {
        FloatingActionButtonElevationAnimatable$snapElevation$1 floatingActionButtonElevationAnimatable$snapElevation$1;
        if (continuationImpl instanceof FloatingActionButtonElevationAnimatable$snapElevation$1) {
            floatingActionButtonElevationAnimatable$snapElevation$1 = (FloatingActionButtonElevationAnimatable$snapElevation$1) continuationImpl;
            int i = floatingActionButtonElevationAnimatable$snapElevation$1.l;
            if ((i & Integer.MIN_VALUE) != 0) {
                floatingActionButtonElevationAnimatable$snapElevation$1.l = i - Integer.MIN_VALUE;
            } else {
                floatingActionButtonElevationAnimatable$snapElevation$1 = new FloatingActionButtonElevationAnimatable$snapElevation$1(this, continuationImpl);
            }
        } else {
            floatingActionButtonElevationAnimatable$snapElevation$1 = new FloatingActionButtonElevationAnimatable$snapElevation$1(this, continuationImpl);
        }
        Object obj = floatingActionButtonElevationAnimatable$snapElevation$1.j;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i2 = floatingActionButtonElevationAnimatable$snapElevation$1.l;
        try {
            if (i2 == 0) {
                ResultKt.b(obj);
                Interaction interaction = this.c;
                float f = 6.0f;
                if (!(interaction instanceof PressInteraction.Press) && (interaction instanceof HoverInteraction.Enter)) {
                    f = 8.0f;
                }
                Animatable animatable = this.a;
                if (!Dp.a(((Dp) animatable.e.getF()).f, f)) {
                    Dp dp = new Dp(f);
                    floatingActionButtonElevationAnimatable$snapElevation$1.i = this;
                    floatingActionButtonElevationAnimatable$snapElevation$1.l = 1;
                    if (animatable.e(dp, floatingActionButtonElevationAnimatable$snapElevation$1) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                }
                return Unit.a;
            }
            if (i2 != 1) {
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            this = (FloatingActionButtonElevationAnimatable) floatingActionButtonElevationAnimatable$snapElevation$1.i;
            ResultKt.b(obj);
            this.b = this.c;
            return Unit.a;
        } catch (Throwable th) {
            this.b = this.c;
            throw th;
        }
    }
}
