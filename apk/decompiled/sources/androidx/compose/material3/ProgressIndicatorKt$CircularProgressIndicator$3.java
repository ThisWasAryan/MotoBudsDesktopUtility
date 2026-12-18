package androidx.compose.material3;

import androidx.compose.foundation.CanvasKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.Stroke;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.semantics.ProgressBarRangeInfo;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.unit.Density;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
final class ProgressIndicatorKt$CircularProgressIndicator$3 extends Lambda implements Function2<Composer, Integer, Unit> {
    public final /* synthetic */ Function0 g;
    public final /* synthetic */ Modifier h;
    public final /* synthetic */ long i;
    public final /* synthetic */ float j;
    public final /* synthetic */ long k;
    public final /* synthetic */ int l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProgressIndicatorKt$CircularProgressIndicator$3(Function0 function0, Modifier modifier, long j, float f, long j2, int i) {
        super(2);
        this.g = function0;
        this.h = modifier;
        this.i = j;
        this.j = f;
        this.k = j2;
        this.l = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v18 */
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i;
        final long j;
        final long j2;
        ?? r2;
        ((Number) obj2).intValue();
        int iA = RecomposeScopeImplKt.a(this.l | 1);
        Modifier modifier = ProgressIndicatorKt.a;
        ComposerImpl composerImplO = ((Composer) obj).o(-761680467);
        int i2 = iA & 6;
        final Function0 function0 = this.g;
        if (i2 == 0) {
            i = (composerImplO.k(function0) ? 4 : 2) | iA;
        } else {
            i = iA;
        }
        int i3 = iA & 48;
        Modifier modifier2 = this.h;
        if (i3 == 0) {
            i |= composerImplO.I(modifier2) ? 32 : 16;
        }
        int i4 = iA & 384;
        long j3 = this.i;
        if (i4 == 0) {
            i |= composerImplO.i(j3) ? 256 : 128;
        }
        int i5 = iA & 3072;
        float f = this.j;
        if (i5 == 0) {
            i |= composerImplO.g(f) ? 2048 : 1024;
        }
        int i6 = iA & 24576;
        long j4 = this.k;
        if (i6 == 0) {
            i |= composerImplO.i(j4) ? 16384 : 8192;
        }
        if ((196608 & iA) == 0) {
            i |= composerImplO.h(0) ? 131072 : 65536;
        }
        if ((74899 & i) == 74898 && composerImplO.r()) {
            composerImplO.v();
            j2 = j3;
            j = j4;
        } else {
            composerImplO.n0();
            if ((iA & 1) != 0 && !composerImplO.Z()) {
                composerImplO.v();
            }
            composerImplO.U();
            composerImplO.e(821866314);
            boolean z = (i & 14) == 4;
            Object objF = composerImplO.f();
            Object obj3 = Composer.Companion.a;
            if (z || objF == obj3) {
                objF = new Function0<Float>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$coercedProgress$1$1
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Float.valueOf(RangesKt.b(((Number) function0.invoke()).floatValue(), 0.0f, 1.0f));
                    }
                };
                composerImplO.C(objF);
            }
            final Function0 function1 = (Function0) objF;
            composerImplO.T(false);
            final Stroke stroke = new Stroke(((Density) composerImplO.w(CompositionLocalsKt.e)).G0(f), 0.0f, 0, 0, 26);
            composerImplO.e(821866535);
            boolean zI = composerImplO.I(function1);
            Object objF2 = composerImplO.f();
            if (zI || objF2 == obj3) {
                objF2 = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$1$1
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Object i(Object obj4) {
                        SemanticsPropertiesKt.p((SemanticsPropertyReceiver) obj4, new ProgressBarRangeInfo(((Number) function1.invoke()).floatValue(), RangesKt.g(0.0f, 1.0f), 0));
                        return Unit.a;
                    }
                };
                composerImplO.C(objF2);
            }
            composerImplO.T(false);
            Modifier modifierK = SizeKt.k(SemanticsModifierKt.b(modifier2, true, (Function1) objF2), ProgressIndicatorKt.d);
            composerImplO.e(821866689);
            boolean zI2 = composerImplO.I(function1) | ((((i & 57344) ^ 24576) > 16384 && composerImplO.i(j4)) || (i & 24576) == 16384) | composerImplO.k(stroke) | ((((i & 896) ^ 384) > 256 && composerImplO.i(j3)) || (i & 384) == 256);
            Object objF3 = composerImplO.f();
            if (zI2 || objF3 == obj3) {
                j = j4;
                j2 = j3;
                r2 = 0;
                Function1<DrawScope, Unit> function2 = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$2$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Object i(Object obj4) {
                        DrawScope drawScope = (DrawScope) obj4;
                        float fFloatValue = ((Number) function1.invoke()).floatValue() * 360.0f;
                        long j5 = j;
                        Stroke stroke2 = stroke;
                        ProgressIndicatorKt.b(drawScope, 0.0f, 360.0f, j5, stroke2);
                        ProgressIndicatorKt.b(drawScope, 270.0f, fFloatValue, j2, stroke2);
                        return Unit.a;
                    }
                };
                composerImplO.C(function2);
                objF3 = function2;
            } else {
                j2 = j3;
                j = j4;
                r2 = 0;
            }
            composerImplO.T(r2);
            CanvasKt.a(modifierK, (Function1) objF3, composerImplO, r2);
        }
        RecomposeScopeImpl recomposeScopeImplV = composerImplO.V();
        if (recomposeScopeImplV != null) {
            recomposeScopeImplV.d = new ProgressIndicatorKt$CircularProgressIndicator$3(function0, modifier2, j2, f, j, iA);
        }
        return Unit.a;
    }
}
