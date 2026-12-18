package androidx.compose.animation.core;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.Composer$Companion$Empty$1;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.StructuralEqualityPolicy;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.geometry.SizeKt;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntOffsetKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002¨\u0006\b²\u0006*\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\"\u0004\b\u0000\u0010\u0000\"\b\b\u0001\u0010\u0002*\u00020\u00018\nX\u008a\u0084\u0002²\u0006\"\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006\"\u0004\b\u0000\u0010\u0000\"\b\b\u0001\u0010\u0002*\u00020\u00018\nX\u008a\u0084\u0002"}, d2 = {"T", "Landroidx/compose/animation/core/AnimationVector;", "V", "Lkotlin/Function1;", "", "listener", "Landroidx/compose/animation/core/AnimationSpec;", "animSpec", "animation-core_release"}, k = 2, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class AnimateAsStateKt {
    public static final SpringSpec a = AnimationSpecKt.c(7, null);
    public static final SpringSpec b;

    static {
        Rect rect = VisibilityThresholdsKt.a;
        b = AnimationSpecKt.c(3, new Dp(0.1f));
        int i = Size.d;
        SizeKt.a(0.5f, 0.5f);
        int i2 = Offset.e;
        OffsetKt.a(0.5f, 0.5f);
        int i3 = IntOffset.c;
        IntOffsetKt.a(1, 1);
    }

    public static final State a(float f, TweenSpec tweenSpec, Composer composer, int i, int i2) {
        composer.e(-1407150062);
        AnimationSpec animationSpec = tweenSpec;
        if ((i2 & 2) != 0) {
            animationSpec = b;
        }
        State stateC = c(new Dp(f), VectorConvertersKt.c, animationSpec, null, "DpAnimation", composer, (i << 3) & 896, 8);
        composer.G();
        return stateC;
    }

    public static final State b(float f, AnimationSpec animationSpec, Composer composer, int i) {
        composer.e(668842840);
        Float fValueOf = Float.valueOf(0.01f);
        composer.e(841393662);
        if (animationSpec == a) {
            composer.e(1157296644);
            boolean zI = composer.I(fValueOf);
            Object objF = composer.f();
            if (zI || objF == Composer.Companion.a) {
                objF = AnimationSpecKt.c(3, fValueOf);
                composer.C(objF);
            }
            composer.G();
            animationSpec = (AnimationSpec) objF;
        }
        composer.G();
        State stateC = c(Float.valueOf(f), VectorConvertersKt.a, animationSpec, fValueOf, "FloatAnimation", composer, 0, 0);
        composer.G();
        return stateC;
    }

    public static final State c(final Object obj, TwoWayConverter twoWayConverter, AnimationSpec animationSpec, Float f, String str, Composer composer, int i, int i2) {
        composer.e(-1994373980);
        if ((i2 & 8) != 0) {
            f = null;
        }
        composer.e(-492369756);
        Object objF = composer.f();
        Composer$Companion$Empty$1 composer$Companion$Empty$1 = Composer.Companion.a;
        if (objF == composer$Companion$Empty$1) {
            objF = SnapshotStateKt.e(null, StructuralEqualityPolicy.a);
            composer.C(objF);
        }
        composer.G();
        MutableState mutableState = (MutableState) objF;
        composer.e(-492369756);
        Object objF2 = composer.f();
        if (objF2 == composer$Companion$Empty$1) {
            objF2 = new Animatable(obj, twoWayConverter, f);
            composer.C(objF2);
        }
        composer.G();
        Animatable animatable = (Animatable) objF2;
        MutableState mutableStateJ = SnapshotStateKt.j(null, composer);
        if (f != null && (animationSpec instanceof SpringSpec)) {
            SpringSpec springSpec = (SpringSpec) animationSpec;
            if (!Intrinsics.a(springSpec.c, f)) {
                animationSpec = new SpringSpec(springSpec.a, springSpec.b, f);
            }
        }
        MutableState mutableStateJ2 = SnapshotStateKt.j(animationSpec, composer);
        composer.e(-492369756);
        Object objF3 = composer.f();
        if (objF3 == composer$Companion$Empty$1) {
            objF3 = ChannelKt.a(-1, 6, null);
            composer.C(objF3);
        }
        composer.G();
        final Channel channel = (Channel) objF3;
        composer.J(new Function0<Unit>() { // from class: androidx.compose.animation.core.AnimateAsStateKt$animateValueAsState$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                channel.t(obj);
                return Unit.a;
            }
        });
        EffectsKt.c(composer, channel, new AnimateAsStateKt$animateValueAsState$3(channel, animatable, mutableStateJ2, mutableStateJ, null));
        State state = (State) mutableState.getF();
        if (state == null) {
            state = animatable.c;
        }
        composer.G();
        return state;
    }
}
