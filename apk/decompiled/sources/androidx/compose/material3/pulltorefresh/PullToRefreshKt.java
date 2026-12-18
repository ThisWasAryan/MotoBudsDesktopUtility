package androidx.compose.material3.pulltorefresh;

import androidx.compose.animation.core.AnimateAsStateKt;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.EasingKt;
import androidx.compose.animation.core.TweenSpec;
import androidx.compose.foundation.CanvasKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.Composer$Companion$Empty$1;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.graphics.AndroidPath;
import androidx.compose.ui.graphics.AndroidPath_androidKt;
import androidx.compose.ui.graphics.Path;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScope$drawContext$1;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.Stroke;
import androidx.compose.ui.semantics.ProgressBarRangeInfo;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0007\n\u0002\b\u0002¨\u0006\u0002²\u0006\f\u0010\u0001\u001a\u00020\u00008\nX\u008a\u0084\u0002"}, d2 = {"", "targetAlpha", "material3_release"}, k = 2, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class PullToRefreshKt {
    public static final TweenSpec a = AnimationSpecKt.d(300, 0, EasingKt.c, 2);

    public static final void a(final Function0 function0, final long j, Composer composer, final int i) {
        int i2;
        ComposerImpl composerImplO = composer.o(-569718810);
        if ((i & 6) == 0) {
            i2 = (composerImplO.k(function0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerImplO.i(j) ? 32 : 16;
        }
        if ((i2 & 19) == 18 && composerImplO.r()) {
            composerImplO.v();
        } else {
            composerImplO.e(-656076138);
            Object objF = composerImplO.f();
            Composer$Companion$Empty$1 composer$Companion$Empty$1 = Composer.Companion.a;
            Object obj = objF;
            if (objF == composer$Companion$Empty$1) {
                AndroidPath androidPathA = AndroidPath_androidKt.a();
                androidPathA.h(1);
                composerImplO.C(androidPathA);
                obj = androidPathA;
            }
            final Path path = (Path) obj;
            composerImplO.T(false);
            composerImplO.e(-656075976);
            Object objF2 = composerImplO.f();
            if (objF2 == composer$Companion$Empty$1) {
                objF2 = SnapshotStateKt.d(new Function0<Float>() { // from class: androidx.compose.material3.pulltorefresh.PullToRefreshKt$CircularArrowProgressIndicator$targetAlpha$2$1
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Float.valueOf(((Number) function0.invoke()).floatValue() < 1.0f ? 0.3f : 1.0f);
                    }
                });
                composerImplO.C(objF2);
            }
            composerImplO.T(false);
            final State stateB = AnimateAsStateKt.b(((Number) ((State) objF2).getF()).floatValue(), a, composerImplO, 48);
            composerImplO.e(-656075714);
            int i3 = i2 & 14;
            boolean z = i3 == 4;
            Object objF3 = composerImplO.f();
            if (z || objF3 == composer$Companion$Empty$1) {
                objF3 = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.pulltorefresh.PullToRefreshKt$CircularArrowProgressIndicator$1$1
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Object i(Object obj2) {
                        SemanticsPropertiesKt.p((SemanticsPropertyReceiver) obj2, new ProgressBarRangeInfo(((Number) function0.invoke()).floatValue(), RangesKt.g(0.0f, 1.0f), 0));
                        return Unit.a;
                    }
                };
                composerImplO.C(objF3);
            }
            composerImplO.T(false);
            Modifier modifierK = SizeKt.k(SemanticsModifierKt.b(Modifier.Companion.f, true, (Function1) objF3), 16.0f);
            composerImplO.e(-656075558);
            boolean zI = (i3 == 4) | composerImplO.I(stateB) | ((i2 & 112) == 32) | composerImplO.k(path);
            Object objF4 = composerImplO.f();
            if (zI || objF4 == composer$Companion$Empty$1) {
                Function1<DrawScope, Unit> function1 = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.pulltorefresh.PullToRefreshKt$CircularArrowProgressIndicator$2$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Object i(Object obj2) {
                        DrawScope drawScope = (DrawScope) obj2;
                        float fFloatValue = ((Number) function0.invoke()).floatValue();
                        TweenSpec tweenSpec = PullToRefreshKt.a;
                        float fMax = (Math.max(Math.min(1.0f, fFloatValue) - 0.4f, 0.0f) * 5.0f) / 3.0f;
                        float fB = RangesKt.b(Math.abs(fFloatValue) - 1.0f, 0.0f, 2.0f);
                        float fPow = (((0.4f * fMax) - 0.25f) + (fB - (((float) Math.pow(fB, 2.0d)) / 4.0f))) * 0.5f;
                        float f = fPow * 360.0f;
                        float f2 = ((0.8f * fMax) + fPow) * 360.0f;
                        float fMin = Math.min(1.0f, fMax);
                        float fFloatValue2 = ((Number) stateB.getF()).floatValue();
                        long jH1 = drawScope.h1();
                        CanvasDrawScope$drawContext$1 g = drawScope.getG();
                        long jB = g.b();
                        g.a().i();
                        g.a.c(fPow, jH1);
                        float fG0 = (drawScope.G0(2.5f) / 2.0f) + drawScope.G0(5.5f);
                        long jB2 = androidx.compose.ui.geometry.SizeKt.b(drawScope.t());
                        Rect rect = new Rect(Offset.d(jB2) - fG0, Offset.e(jB2) - fG0, Offset.d(jB2) + fG0, Offset.e(jB2) + fG0);
                        long jF = rect.f();
                        long jE = rect.e();
                        Stroke stroke = new Stroke(drawScope.G0(2.5f), 0.0f, 0, 0, 26);
                        long j2 = j;
                        DrawScope.u0(drawScope, j2, f, f2 - f, jF, jE, fFloatValue2, stroke, 768);
                        Path path2 = path;
                        path2.reset();
                        path2.a(0.0f, 0.0f);
                        path2.c((drawScope.G0(10.0f) * fMin) / 2.0f, drawScope.G0(5.0f) * fMin);
                        path2.c(drawScope.G0(10.0f) * fMin, 0.0f);
                        path2.l(OffsetKt.a((Offset.d(rect.c()) + (Math.min(rect.g(), rect.d()) / 2.0f)) - ((drawScope.G0(10.0f) * fMin) / 2.0f), Offset.e(rect.c()) - drawScope.G0(2.5f)));
                        float fG1 = f2 - drawScope.G0(2.5f);
                        long jH2 = drawScope.h1();
                        CanvasDrawScope$drawContext$1 g2 = drawScope.getG();
                        long jB3 = g2.b();
                        g2.a().i();
                        g2.a.c(fG1, jH2);
                        DrawScope.y(drawScope, path2, j2, fFloatValue2, new Stroke(drawScope.G0(2.5f), 0.0f, 0, 0, 30), 48);
                        g2.a().r();
                        g2.f(jB3);
                        g.a().r();
                        g.f(jB);
                        return Unit.a;
                    }
                };
                composerImplO.C(function1);
                objF4 = function1;
            }
            composerImplO.T(false);
            CanvasKt.a(modifierK, (Function1) objF4, composerImplO, 0);
        }
        RecomposeScopeImpl recomposeScopeImplV = composerImplO.V();
        if (recomposeScopeImplV != null) {
            recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.pulltorefresh.PullToRefreshKt$CircularArrowProgressIndicator$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    ((Number) obj3).intValue();
                    int iA = RecomposeScopeImplKt.a(i | 1);
                    PullToRefreshKt.a(function0, j, (Composer) obj2, iA);
                    return Unit.a;
                }
            };
        }
    }
}
