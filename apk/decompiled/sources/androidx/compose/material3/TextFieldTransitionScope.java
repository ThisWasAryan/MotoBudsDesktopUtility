package androidx.compose.material3;

import androidx.compose.animation.ColorVectorConverterKt;
import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.animation.core.Transition;
import androidx.compose.animation.core.TransitionKt;
import androidx.compose.animation.core.TransitionState;
import androidx.compose.animation.core.TwoWayConverter;
import androidx.compose.animation.core.VectorConvertersKt;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.Composer$Companion$Empty$1;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.colorspace.ColorSpace;
import defpackage.y5;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bÂ\u0002\u0018\u00002\u00020\u0001¨\u0006\t²\u0006\f\u0010\u0003\u001a\u00020\u00028\nX\u008a\u0084\u0002²\u0006\f\u0010\u0004\u001a\u00020\u00028\nX\u008a\u0084\u0002²\u0006\f\u0010\u0005\u001a\u00020\u00028\nX\u008a\u0084\u0002²\u0006\f\u0010\u0007\u001a\u00020\u00068\nX\u008a\u0084\u0002²\u0006\f\u0010\b\u001a\u00020\u00068\nX\u008a\u0084\u0002"}, d2 = {"Landroidx/compose/material3/TextFieldTransitionScope;", "", "", "labelProgress", "placeholderOpacity", "prefixSuffixOpacity", "Landroidx/compose/ui/graphics/Color;", "labelTextStyleColor", "labelContentColor", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
final class TextFieldTransitionScope {
    public static final TextFieldTransitionScope a = new TextFieldTransitionScope();

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[InputPhase.values().length];
            try {
                iArr[0] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[1] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[2] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            a = iArr;
        }
    }

    /* JADX WARN: Code duplicated, block: B:61:0x012f  */
    /* JADX WARN: Code duplicated, block: B:74:0x0159  */
    public final void a(final InputPhase inputPhase, final long j, final long j2, final Function3 function3, final boolean z, final ComposableLambdaImpl composableLambdaImpl, Composer composer, final int i) {
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        ComposerImpl composerImplO = composer.o(-995111872);
        int i2 = i | (composerImplO.I(inputPhase) ? 4 : 2) | (composerImplO.i(j) ? 32 : 16) | (composerImplO.i(j2) ? 256 : 128) | (composerImplO.k(function3) ? 2048 : 1024) | (composerImplO.c(z) ? 16384 : 8192);
        if ((74899 & i2) == 74898 && composerImplO.r()) {
            composerImplO.v();
        } else {
            Transition transitionE = TransitionKt.e(inputPhase, "TextFieldInputState", composerImplO, (i2 & 14) | 48, 0);
            TransitionState transitionState = transitionE.a;
            ParcelableSnapshotMutableState parcelableSnapshotMutableState = transitionE.c;
            composerImplO.e(-1338768149);
            TwoWayConverter twoWayConverter = VectorConvertersKt.a;
            composerImplO.e(-142660079);
            InputPhase inputPhase2 = (InputPhase) transitionState.a();
            composerImplO.e(240378898);
            int iOrdinal = inputPhase2.ordinal();
            float f6 = 0.0f;
            if (iOrdinal == 0) {
                f = 1.0f;
            } else if (iOrdinal != 1) {
                if (iOrdinal != 2) {
                    y5.d();
                    return;
                }
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            composerImplO.T(false);
            Float fValueOf = Float.valueOf(f);
            InputPhase inputPhase3 = (InputPhase) parcelableSnapshotMutableState.getF();
            composerImplO.e(240378898);
            int iOrdinal2 = inputPhase3.ordinal();
            if (iOrdinal2 == 0) {
                f2 = 1.0f;
            } else if (iOrdinal2 != 1) {
                if (iOrdinal2 != 2) {
                    y5.d();
                    return;
                }
                f2 = 1.0f;
            } else {
                f2 = 0.0f;
            }
            composerImplO.T(false);
            Transition.TransitionAnimationState transitionAnimationStateC = TransitionKt.c(transitionE, fValueOf, Float.valueOf(f2), (FiniteAnimationSpec) TextFieldTransitionScope$Transition$labelProgress$2.g.g(transitionE.b(), composerImplO, 0), twoWayConverter, composerImplO);
            composerImplO.T(false);
            composerImplO.T(false);
            composerImplO.e(-1338768149);
            composerImplO.e(-142660079);
            InputPhase inputPhase4 = (InputPhase) transitionState.a();
            composerImplO.e(2067512179);
            int iOrdinal3 = inputPhase4.ordinal();
            if (iOrdinal3 == 0) {
                f3 = 1.0f;
            } else {
                if (iOrdinal3 != 1) {
                    if (iOrdinal3 != 2) {
                        y5.d();
                        return;
                    }
                } else if (!z) {
                    f3 = 1.0f;
                }
                f3 = 0.0f;
            }
            composerImplO.T(false);
            Float fValueOf2 = Float.valueOf(f3);
            InputPhase inputPhase5 = (InputPhase) parcelableSnapshotMutableState.getF();
            composerImplO.e(2067512179);
            int iOrdinal4 = inputPhase5.ordinal();
            if (iOrdinal4 == 0) {
                f4 = 1.0f;
            } else {
                if (iOrdinal4 != 1) {
                    if (iOrdinal4 != 2) {
                        y5.d();
                        return;
                    }
                } else if (!z) {
                    f4 = 1.0f;
                }
                f4 = 0.0f;
            }
            composerImplO.T(false);
            Transition.TransitionAnimationState transitionAnimationStateC2 = TransitionKt.c(transitionE, fValueOf2, Float.valueOf(f4), (FiniteAnimationSpec) TextFieldTransitionScope$Transition$placeholderOpacity$2.g.g(transitionE.b(), composerImplO, 0), twoWayConverter, composerImplO);
            composerImplO.T(false);
            composerImplO.T(false);
            composerImplO.e(-1338768149);
            composerImplO.e(-142660079);
            InputPhase inputPhase6 = (InputPhase) transitionState.a();
            composerImplO.e(5829913);
            int iOrdinal5 = inputPhase6.ordinal();
            if (iOrdinal5 == 0) {
                f5 = 1.0f;
            } else {
                if (iOrdinal5 != 1) {
                    if (iOrdinal5 != 2) {
                        y5.d();
                        return;
                    }
                } else if (z) {
                    f5 = 0.0f;
                }
                f5 = 1.0f;
            }
            composerImplO.T(false);
            Float fValueOf3 = Float.valueOf(f5);
            InputPhase inputPhase7 = (InputPhase) parcelableSnapshotMutableState.getF();
            composerImplO.e(5829913);
            int iOrdinal6 = inputPhase7.ordinal();
            if (iOrdinal6 == 0) {
                f6 = 1.0f;
            } else {
                if (iOrdinal6 != 1) {
                    if (iOrdinal6 != 2) {
                        y5.d();
                        return;
                    }
                } else if (!z) {
                }
                f6 = 1.0f;
            }
            composerImplO.T(false);
            Transition.TransitionAnimationState transitionAnimationStateC3 = TransitionKt.c(transitionE, fValueOf3, Float.valueOf(f6), (FiniteAnimationSpec) TextFieldTransitionScope$Transition$prefixSuffixOpacity$2.g.g(transitionE.b(), composerImplO, 0), twoWayConverter, composerImplO);
            composerImplO.T(false);
            composerImplO.T(false);
            composerImplO.e(-1939694975);
            InputPhase inputPhase8 = (InputPhase) parcelableSnapshotMutableState.getF();
            composerImplO.e(-1468066062);
            int[] iArr = WhenMappings.a;
            long j3 = iArr[inputPhase8.ordinal()] == 1 ? j : j2;
            composerImplO.T(false);
            ColorSpace colorSpaceF = Color.f(j3);
            composerImplO.e(1157296644);
            boolean zI = composerImplO.I(colorSpaceF);
            Object objF = composerImplO.f();
            Composer$Companion$Empty$1 composer$Companion$Empty$1 = Composer.Companion.a;
            if (zI || objF == composer$Companion$Empty$1) {
                int i3 = Color.h;
                objF = (TwoWayConverter) ColorVectorConverterKt.a().i(colorSpaceF);
                composerImplO.C(objF);
            }
            composerImplO.T(false);
            TwoWayConverter twoWayConverter2 = (TwoWayConverter) objF;
            composerImplO.e(-142660079);
            InputPhase inputPhase9 = (InputPhase) transitionState.a();
            composerImplO.e(-1468066062);
            long j4 = iArr[inputPhase9.ordinal()] == 1 ? j : j2;
            composerImplO.T(false);
            Color color = new Color(j4);
            InputPhase inputPhase10 = (InputPhase) parcelableSnapshotMutableState.getF();
            composerImplO.e(-1468066062);
            long j5 = iArr[inputPhase10.ordinal()] == 1 ? j : j2;
            composerImplO.T(false);
            Transition.TransitionAnimationState transitionAnimationStateC4 = TransitionKt.c(transitionE, color, new Color(j5), (FiniteAnimationSpec) TextFieldTransitionScope$Transition$labelTextStyleColor$2.g.g(transitionE.b(), composerImplO, 0), twoWayConverter2, composerImplO);
            composerImplO.T(false);
            composerImplO.T(false);
            int i4 = (i2 & 7168) | 384;
            composerImplO.e(-1939694975);
            TextFieldImplKt$CommonDecorationBox$labelColor$1 textFieldImplKt$CommonDecorationBox$labelColor$1 = (TextFieldImplKt$CommonDecorationBox$labelColor$1) function3;
            ColorSpace colorSpaceF2 = Color.f(((Color) textFieldImplKt$CommonDecorationBox$labelColor$1.g(parcelableSnapshotMutableState.getF(), composerImplO, Integer.valueOf((i4 >> 6) & 112))).a);
            composerImplO.e(1157296644);
            boolean zI2 = composerImplO.I(colorSpaceF2);
            Object objF2 = composerImplO.f();
            if (zI2 || objF2 == composer$Companion$Empty$1) {
                int i5 = Color.h;
                objF2 = (TwoWayConverter) ColorVectorConverterKt.a().i(colorSpaceF2);
                composerImplO.C(objF2);
            }
            composerImplO.T(false);
            composerImplO.e(-142660079);
            int i6 = ((((i4 << 3) & 57344) | 3136) >> 9) & 112;
            Transition.TransitionAnimationState transitionAnimationStateC5 = TransitionKt.c(transitionE, textFieldImplKt$CommonDecorationBox$labelColor$1.g(transitionState.a(), composerImplO, Integer.valueOf(i6)), textFieldImplKt$CommonDecorationBox$labelColor$1.g(parcelableSnapshotMutableState.getF(), composerImplO, Integer.valueOf(i6)), (FiniteAnimationSpec) TextFieldTransitionScope$Transition$labelContentColor$2.g.g(transitionE.b(), composerImplO, 0), (TwoWayConverter) objF2, composerImplO);
            composerImplO.T(false);
            composerImplO.T(false);
            composableLambdaImpl.e(Float.valueOf(((Number) transitionAnimationStateC.m.getF()).floatValue()), new Color(((Color) transitionAnimationStateC4.m.getF()).a), new Color(((Color) transitionAnimationStateC5.m.getF()).a), Float.valueOf(((Number) transitionAnimationStateC2.m.getF()).floatValue()), Float.valueOf(((Number) transitionAnimationStateC3.m.getF()).floatValue()), composerImplO, 196608);
            composerImplO = composerImplO;
        }
        RecomposeScopeImpl recomposeScopeImplV = composerImplO.V();
        if (recomposeScopeImplV != null) {
            recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>(inputPhase, j, j2, function3, z, composableLambdaImpl, i) { // from class: androidx.compose.material3.TextFieldTransitionScope$Transition$1
                public final /* synthetic */ InputPhase h;
                public final /* synthetic */ long i;
                public final /* synthetic */ long j;
                public final /* synthetic */ Function3 k;
                public final /* synthetic */ boolean l;
                public final /* synthetic */ ComposableLambdaImpl m;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Number) obj2).intValue();
                    int iA = RecomposeScopeImplKt.a(1769473);
                    this.g.a(this.h, this.i, this.j, this.k, this.l, this.m, (Composer) obj, iA);
                    return Unit.a;
                }
            };
        }
    }
}
