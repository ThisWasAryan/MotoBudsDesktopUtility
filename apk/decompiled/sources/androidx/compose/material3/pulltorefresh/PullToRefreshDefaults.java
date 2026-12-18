package androidx.compose.material3.pulltorefresh;

import androidx.compose.animation.CrossfadeKt;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.TweenSpec;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.ContentColorKt;
import androidx.compose.material3.ExperimentalMaterial3Api;
import androidx.compose.material3.ProgressIndicatorKt;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.PersistentCompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.SkippableUpdater;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import defpackage.e3;
import defpackage.l;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@ExperimentalMaterial3Api
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/material3/pulltorefresh/PullToRefreshDefaults;", "", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class PullToRefreshDefaults {
    public static final PullToRefreshDefaults a = new PullToRefreshDefaults();

    static {
        RoundedCornerShape roundedCornerShape = RoundedCornerShapeKt.a;
    }

    public final void a(final PullToRefreshState pullToRefreshState, Modifier modifier, long j, Composer composer, final int i) {
        int i2;
        final long j2;
        final Modifier modifier2;
        final long j3;
        ComposerImpl composerImplO = composer.o(1160852333);
        if ((i & 6) == 0) {
            i2 = (composerImplO.I(pullToRefreshState) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        int i3 = i2 | 48;
        if ((i & 384) == 0) {
            i3 = i2 | 176;
        }
        if ((i3 & 147) == 146 && composerImplO.r()) {
            composerImplO.v();
            modifier2 = modifier;
            j3 = j;
        } else {
            composerImplO.n0();
            if ((i & 1) == 0 || composerImplO.Z()) {
                j2 = ((Color) composerImplO.w(ContentColorKt.a)).a;
                modifier2 = Modifier.Companion.f;
            } else {
                composerImplO.v();
                modifier2 = modifier;
                j2 = j;
            }
            composerImplO.U();
            CrossfadeKt.b(Boolean.valueOf(pullToRefreshState.a()), null, AnimationSpecKt.d(100, 0, null, 6), null, ComposableLambdaKt.b(composerImplO, -1378661396, new Function3<Boolean, Composer, Integer, Unit>() { // from class: androidx.compose.material3.pulltorefresh.PullToRefreshDefaults$Indicator$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(3);
                }

                @Override // kotlin.jvm.functions.Function3
                public final Object g(Object obj, Object obj2, Object obj3) {
                    boolean zBooleanValue = ((Boolean) obj).booleanValue();
                    Composer composer2 = (Composer) obj2;
                    int iIntValue = ((Number) obj3).intValue();
                    if ((iIntValue & 6) == 0) {
                        iIntValue |= composer2.c(zBooleanValue) ? 4 : 2;
                    }
                    if ((iIntValue & 19) == 18 && composer2.r()) {
                        composer2.v();
                    } else {
                        Modifier modifierK = modifier2.K(SizeKt.c);
                        composer2.e(733328855);
                        MeasurePolicy measurePolicyC = BoxKt.c(Alignment.Companion.d, false, composer2);
                        composer2.e(-1323940314);
                        int p = composer2.getP();
                        PersistentCompositionLocalMap persistentCompositionLocalMapZ = composer2.z();
                        ComposeUiNode.b.getClass();
                        Function0 function0 = ComposeUiNode.Companion.b;
                        ComposableLambdaImpl composableLambdaImplC = LayoutKt.c(modifierK);
                        if (composer2.s() == null) {
                            ComposablesKt.b();
                            throw null;
                        }
                        composer2.q();
                        if (composer2.getO()) {
                            composer2.t(function0);
                        } else {
                            composer2.A();
                        }
                        Updater.a(composer2, measurePolicyC, ComposeUiNode.Companion.g);
                        Updater.a(composer2, persistentCompositionLocalMapZ, ComposeUiNode.Companion.f);
                        Function2 function2 = ComposeUiNode.Companion.j;
                        if (composer2.getO() || !Intrinsics.a(composer2.f(), Integer.valueOf(p))) {
                            e3.t(p, composer2, p, function2);
                        }
                        l.w(0, composableLambdaImplC, new SkippableUpdater(composer2), composer2, 2058660585);
                        long j4 = j2;
                        if (zBooleanValue) {
                            composer2.e(-1849687637);
                            TweenSpec tweenSpec = PullToRefreshKt.a;
                            ProgressIndicatorKt.a(SizeKt.k(Modifier.Companion.f, 16.0f), j4, 2.5f, 0L, 0, composer2, 390, 24);
                            composer2.G();
                        } else {
                            composer2.e(-1849687390);
                            composer2.e(-1849687301);
                            final PullToRefreshState pullToRefreshState2 = pullToRefreshState;
                            boolean zI = composer2.I(pullToRefreshState2);
                            Object objF = composer2.f();
                            if (zI || objF == Composer.Companion.a) {
                                objF = new Function0<Float>() { // from class: androidx.compose.material3.pulltorefresh.PullToRefreshDefaults$Indicator$1$1$1$1
                                    {
                                        super(0);
                                    }

                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return Float.valueOf(pullToRefreshState2.b());
                                    }
                                };
                                composer2.C(objF);
                            }
                            composer2.G();
                            PullToRefreshKt.a((Function0) objF, j4, composer2, 0);
                            composer2.G();
                        }
                        e3.v(composer2);
                    }
                    return Unit.a;
                }
            }), composerImplO, 24960, 10);
            j3 = j2;
        }
        RecomposeScopeImpl recomposeScopeImplV = composerImplO.V();
        if (recomposeScopeImplV != null) {
            recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.pulltorefresh.PullToRefreshDefaults$Indicator$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Number) obj2).intValue();
                    this.g.a(pullToRefreshState, modifier2, j3, (Composer) obj, RecomposeScopeImplKt.a(i | 1));
                    return Unit.a;
                }
            };
        }
    }
}
