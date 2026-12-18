package androidx.compose.foundation.layout;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.BiasAlignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.SubcomposeLayoutKt;
import androidx.compose.ui.layout.SubcomposeMeasureScope;
import androidx.compose.ui.unit.Constraints;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"foundation-layout_release"}, k = 2, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class BoxWithConstraintsKt {
    public static final void a(final Modifier modifier, Alignment alignment, final ComposableLambdaImpl composableLambdaImpl, Composer composer, final int i) {
        int i2;
        final Alignment alignment2;
        ComposerImpl composerImplO = composer.o(1781813501);
        if ((i & 14) == 0) {
            i2 = (composerImplO.I(modifier) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        int i3 = i2 | 432;
        if ((i3 & 5851) == 1170 && composerImplO.r()) {
            composerImplO.v();
            alignment2 = alignment;
        } else {
            BiasAlignment biasAlignment = Alignment.Companion.a;
            final MeasurePolicy measurePolicyC = BoxKt.c(biasAlignment, false, composerImplO);
            composerImplO.e(-1765292870);
            boolean zK = composerImplO.k(composableLambdaImpl) | composerImplO.I(measurePolicyC);
            Object objF = composerImplO.f();
            if (zK || objF == Composer.Companion.a) {
                objF = new Function2<SubcomposeMeasureScope, Constraints, MeasureResult>() { // from class: androidx.compose.foundation.layout.BoxWithConstraintsKt$BoxWithConstraints$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        SubcomposeMeasureScope subcomposeMeasureScope = (SubcomposeMeasureScope) obj;
                        long j = ((Constraints) obj2).a;
                        final BoxWithConstraintsScopeImpl boxWithConstraintsScopeImpl = new BoxWithConstraintsScopeImpl(subcomposeMeasureScope, j);
                        final ComposableLambdaImpl composableLambdaImpl2 = composableLambdaImpl;
                        return measurePolicyC.a(subcomposeMeasureScope, subcomposeMeasureScope.F(Unit.a, new ComposableLambdaImpl(-1945019079, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.BoxWithConstraintsKt$BoxWithConstraints$1$1$measurables$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj3, Object obj4) {
                                Composer composer2 = (Composer) obj3;
                                if ((((Number) obj4).intValue() & 11) == 2 && composer2.r()) {
                                    composer2.v();
                                } else {
                                    composableLambdaImpl2.g(boxWithConstraintsScopeImpl, composer2, 0);
                                }
                                return Unit.a;
                            }
                        }, true)), j);
                    }
                };
                composerImplO.C(objF);
            }
            composerImplO.T(false);
            SubcomposeLayoutKt.a(modifier, (Function2) objF, composerImplO, i3 & 14, 0);
            alignment2 = biasAlignment;
        }
        RecomposeScopeImpl recomposeScopeImplV = composerImplO.V();
        if (recomposeScopeImplV != null) {
            recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.layout.BoxWithConstraintsKt$BoxWithConstraints$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Number) obj2).intValue();
                    int iA = RecomposeScopeImplKt.a(i | 1);
                    BoxWithConstraintsKt.a(modifier, alignment2, composableLambdaImpl, (Composer) obj, iA);
                    return Unit.a;
                }
            };
        }
    }
}
