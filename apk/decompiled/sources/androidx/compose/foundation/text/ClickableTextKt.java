package androidx.compose.foundation.text;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.Composer$Companion$Empty$1;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.StructuralEqualityPolicy;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.MultiParagraph;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"foundation_release"}, k = 2, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class ClickableTextKt {
    public static final void a(final AnnotatedString annotatedString, final Modifier modifier, final TextStyle textStyle, boolean z, int i, int i2, Function1 function1, final Function1 function2, Composer composer, final int i3) {
        final Function1 function3;
        ComposerImpl composerImpl;
        final int i4;
        final boolean z2;
        final int i5;
        ComposerImpl composerImplO = composer.o(-246609449);
        int i6 = i3 | (composerImplO.I(annotatedString) ? 4 : 2) | (composerImplO.I(modifier) ? 32 : 16) | (composerImplO.I(textStyle) ? 256 : 128) | 1797120 | (composerImplO.k(function2) ? 8388608 : 4194304);
        if ((23967451 & i6) == 4793490 && composerImplO.r()) {
            composerImplO.v();
            z2 = z;
            i4 = i;
            i5 = i2;
            function3 = function1;
            composerImpl = composerImplO;
        } else {
            composerImplO.e(-492369756);
            Object objF = composerImplO.f();
            Composer$Companion$Empty$1 composer$Companion$Empty$1 = Composer.Companion.a;
            if (objF == composer$Companion$Empty$1) {
                objF = SnapshotStateKt.e(null, StructuralEqualityPolicy.a);
                composerImplO.C(objF);
            }
            composerImplO.T(false);
            final MutableState mutableState = (MutableState) objF;
            composerImplO.e(-1364190227);
            boolean zI = composerImplO.I(mutableState) | composerImplO.k(function2);
            Object objF2 = composerImplO.f();
            if (zI || objF2 == composer$Companion$Empty$1) {
                objF2 = new ClickableTextKt$ClickableText$pressIndicator$1$1(mutableState, function2, null);
                composerImplO.C(objF2);
            }
            composerImplO.T(false);
            Modifier modifierK = modifier.K(SuspendingPointerInputFilterKt.a(Modifier.Companion.f, function2, (Function2) objF2));
            composerImplO.e(-1364189822);
            boolean zI2 = composerImplO.I(mutableState);
            function3 = ClickableTextKt$ClickableText$1.g;
            boolean zK = zI2 | composerImplO.k(function3);
            Object objF3 = composerImplO.f();
            if (zK || objF3 == composer$Companion$Empty$1) {
                objF3 = new Function1<TextLayoutResult, Unit>() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$2$1
                    public final /* synthetic */ Function1 h = ClickableTextKt$ClickableText$1.g;

                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Object i(Object obj) {
                        TextLayoutResult textLayoutResult = (TextLayoutResult) obj;
                        mutableState.setValue(textLayoutResult);
                        this.h.i(textLayoutResult);
                        return Unit.a;
                    }
                };
                composerImplO.C(objF3);
            }
            composerImplO.T(false);
            composerImpl = composerImplO;
            BasicTextKt.a(annotatedString, modifierK, textStyle, (Function1) objF3, 1, true, Integer.MAX_VALUE, 0, null, composerImpl, (i6 & 58254) | 1769472, 896);
            i4 = 1;
            z2 = true;
            i5 = Integer.MAX_VALUE;
        }
        RecomposeScopeImpl recomposeScopeImplV = composerImpl.V();
        if (recomposeScopeImplV != null) {
            recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>(modifier, textStyle, z2, i4, i5, function3, function2, i3) { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$3
                public final /* synthetic */ Modifier h;
                public final /* synthetic */ TextStyle i;
                public final /* synthetic */ boolean j;
                public final /* synthetic */ int k;
                public final /* synthetic */ int l;
                public final /* synthetic */ Function1 m;
                public final /* synthetic */ Function1 n;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Number) obj2).intValue();
                    int iA = RecomposeScopeImplKt.a(1);
                    ClickableTextKt.a(this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, (Composer) obj, iA);
                    return Unit.a;
                }
            };
        }
    }

    public static final Integer b(MutableState mutableState, long j) {
        TextLayoutResult textLayoutResult = (TextLayoutResult) mutableState.getF();
        if (textLayoutResult != null) {
            MultiParagraph multiParagraph = textLayoutResult.b;
            float fD = Offset.d(j);
            float fE = Offset.e(j);
            if (fD <= 0.0f || fE < 0.0f || fD > multiParagraph.d || fE > multiParagraph.e) {
                multiParagraph = null;
            }
            if (multiParagraph != null) {
                return Integer.valueOf(multiParagraph.b(j));
            }
        }
        return null;
    }
}
