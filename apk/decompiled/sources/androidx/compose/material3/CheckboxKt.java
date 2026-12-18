package androidx.compose.material3;

import androidx.compose.animation.SingleValueAnimationKt;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.animation.core.Transition;
import androidx.compose.animation.core.TransitionKt;
import androidx.compose.animation.core.TransitionState;
import androidx.compose.animation.core.TwoWayConverter;
import androidx.compose.animation.core.VectorConvertersKt;
import androidx.compose.foundation.CanvasKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.Composer$Companion$Empty$1;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.CornerRadiusKt;
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.AndroidPath;
import androidx.compose.ui.graphics.AndroidPathMeasure;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.Fill;
import androidx.compose.ui.graphics.drawscope.Stroke;
import androidx.compose.ui.state.ToggleableState;
import androidx.compose.ui.util.MathHelpersKt;
import defpackage.y5;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"material3_release"}, k = 2, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class CheckboxKt {

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    public /* synthetic */ class WhenMappings {
        static {
            int[] iArr = new int[ToggleableState.values().length];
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
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final void a(final boolean z, final ToggleableState toggleableState, final Modifier modifier, final CheckboxColors checkboxColors, Composer composer, final int i) {
        int i2;
        float f;
        float f2;
        float f3;
        State stateJ;
        State stateJ2;
        ComposerImpl composerImplO = composer.o(2007131616);
        if ((i & 6) == 0) {
            i2 = (composerImplO.c(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerImplO.I(toggleableState) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerImplO.I(modifier) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerImplO.I(checkboxColors) ? 2048 : 1024;
        }
        if ((i2 & 1171) == 1170 && composerImplO.r()) {
            composerImplO.v();
        } else {
            Transition transitionE = TransitionKt.e(toggleableState, null, composerImplO, (i2 >> 3) & 14, 2);
            ParcelableSnapshotMutableState parcelableSnapshotMutableState = transitionE.c;
            TransitionState transitionState = transitionE.a;
            composerImplO.e(-1338768149);
            TwoWayConverter twoWayConverter = VectorConvertersKt.a;
            composerImplO.e(-142660079);
            ToggleableState toggleableState2 = (ToggleableState) transitionState.a();
            composerImplO.e(1800065638);
            int iOrdinal = toggleableState2.ordinal();
            float f4 = 0.0f;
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
            ToggleableState toggleableState3 = (ToggleableState) parcelableSnapshotMutableState.getF();
            composerImplO.e(1800065638);
            int iOrdinal2 = toggleableState3.ordinal();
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
            final Transition.TransitionAnimationState transitionAnimationStateC = TransitionKt.c(transitionE, fValueOf, Float.valueOf(f2), (FiniteAnimationSpec) CheckboxKt$CheckboxImpl$checkDrawFraction$1.g.g(transitionE.b(), composerImplO, 0), twoWayConverter, composerImplO);
            composerImplO.T(false);
            composerImplO.T(false);
            composerImplO.e(-1338768149);
            composerImplO.e(-142660079);
            ToggleableState toggleableState4 = (ToggleableState) transitionState.a();
            composerImplO.e(-1426969489);
            int iOrdinal3 = toggleableState4.ordinal();
            if (iOrdinal3 == 0 || iOrdinal3 == 1) {
                f3 = 0.0f;
            } else {
                if (iOrdinal3 != 2) {
                    y5.d();
                    return;
                }
                f3 = 1.0f;
            }
            composerImplO.T(false);
            Float fValueOf2 = Float.valueOf(f3);
            ToggleableState toggleableState5 = (ToggleableState) parcelableSnapshotMutableState.getF();
            composerImplO.e(-1426969489);
            int iOrdinal4 = toggleableState5.ordinal();
            if (iOrdinal4 != 0 && iOrdinal4 != 1) {
                if (iOrdinal4 != 2) {
                    y5.d();
                    return;
                }
                f4 = 1.0f;
            }
            composerImplO.T(false);
            final Transition.TransitionAnimationState transitionAnimationStateC2 = TransitionKt.c(transitionE, fValueOf2, Float.valueOf(f4), (FiniteAnimationSpec) CheckboxKt$CheckboxImpl$checkCenterGravitationShiftFraction$1.g.g(transitionE.b(), composerImplO, 0), twoWayConverter, composerImplO);
            composerImplO.T(false);
            composerImplO.T(false);
            composerImplO.e(-661291556);
            Object objF = composerImplO.f();
            Composer$Companion$Empty$1 composer$Companion$Empty$1 = Composer.Companion.a;
            if (objF == composer$Companion$Empty$1) {
                objF = new CheckDrawingCache();
                composerImplO.C(objF);
            }
            final CheckDrawingCache checkDrawingCache = (CheckDrawingCache) objF;
            composerImplO.T(false);
            checkboxColors.getClass();
            composerImplO.e(-507585681);
            ToggleableState toggleableState6 = ToggleableState.g;
            final State stateA = SingleValueAnimationKt.a(0L, AnimationSpecKt.d(toggleableState == toggleableState6 ? 100 : 50, 0, null, 6), composerImplO, 0);
            composerImplO.T(false);
            composerImplO.e(360729865);
            if (z) {
                int iOrdinal5 = toggleableState.ordinal();
                if (iOrdinal5 != 0 && iOrdinal5 != 1 && iOrdinal5 != 2) {
                    y5.d();
                    return;
                }
            } else {
                int iOrdinal6 = toggleableState.ordinal();
                if (iOrdinal6 != 0 && iOrdinal6 != 1 && iOrdinal6 != 2) {
                    y5.d();
                    return;
                }
            }
            if (z) {
                composerImplO.e(1143723294);
                stateJ = SingleValueAnimationKt.a(0L, AnimationSpecKt.d(toggleableState == toggleableState6 ? 100 : 50, 0, null, 6), composerImplO, 0);
                composerImplO.T(false);
            } else {
                composerImplO.e(1143723480);
                stateJ = SnapshotStateKt.j(new Color(0L), composerImplO);
                composerImplO.T(false);
            }
            composerImplO.T(false);
            composerImplO.e(1009643462);
            if (z) {
                int iOrdinal7 = toggleableState.ordinal();
                if (iOrdinal7 != 0 && iOrdinal7 != 1 && iOrdinal7 != 2) {
                    y5.d();
                    return;
                }
            } else {
                int iOrdinal8 = toggleableState.ordinal();
                if (iOrdinal8 != 0 && iOrdinal8 != 1 && iOrdinal8 != 2) {
                    y5.d();
                    return;
                }
            }
            if (z) {
                composerImplO.e(1209374481);
                stateJ2 = SingleValueAnimationKt.a(0L, AnimationSpecKt.d(toggleableState == toggleableState6 ? 100 : 50, 0, null, 6), composerImplO, 0);
                composerImplO.T(false);
            } else {
                composerImplO.e(1209374667);
                stateJ2 = SnapshotStateKt.j(new Color(0L), composerImplO);
                composerImplO.T(false);
            }
            composerImplO.T(false);
            Modifier modifierG = SizeKt.g(SizeKt.q(modifier, Alignment.Companion.d, 2), 20.0f);
            composerImplO.e(-661291243);
            boolean zI = composerImplO.I(stateJ) | composerImplO.I(stateJ2) | composerImplO.I(stateA) | composerImplO.I(transitionAnimationStateC) | composerImplO.I(transitionAnimationStateC2);
            Object objF2 = composerImplO.f();
            if (zI || objF2 == composer$Companion$Empty$1) {
                final State state = stateJ;
                final State state2 = stateJ2;
                objF2 = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.CheckboxKt$CheckboxImpl$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Object i(Object obj) {
                        float f5;
                        float f6;
                        DrawScope drawScope = (DrawScope) obj;
                        float fFloor = (float) Math.floor(drawScope.G0(2.0f));
                        long j = ((Color) state.getF()).a;
                        long j2 = ((Color) state2.getF()).a;
                        float fG0 = drawScope.G0(2.0f);
                        float f7 = fFloor / 2.0f;
                        Stroke stroke = new Stroke(fFloor, 0.0f, 0, 0, 30);
                        float fD = Size.d(drawScope.t());
                        boolean zC = Color.c(j, j2);
                        Fill fill = Fill.a;
                        if (zC) {
                            DrawScope.l1(drawScope, j, 0L, androidx.compose.ui.geometry.SizeKt.a(fD, fD), CornerRadiusKt.a(fG0, fG0), fill, 226);
                            f5 = fFloor;
                            f6 = 0.0f;
                        } else {
                            long jA = OffsetKt.a(fFloor, fFloor);
                            float f8 = fD - (2.0f * fFloor);
                            long jA2 = androidx.compose.ui.geometry.SizeKt.a(f8, f8);
                            float fMax = Math.max(0.0f, fG0 - fFloor);
                            f5 = fFloor;
                            f6 = 0.0f;
                            DrawScope.l1(drawScope, j, jA, jA2, CornerRadiusKt.a(fMax, fMax), fill, 224);
                            float f9 = fD - f5;
                            float f10 = fG0 - f7;
                            DrawScope.l1(drawScope, j2, OffsetKt.a(f7, f7), androidx.compose.ui.geometry.SizeKt.a(f9, f9), CornerRadiusKt.a(f10, f10), stroke, 224);
                        }
                        long j3 = ((Color) stateA.getF()).a;
                        float fFloatValue = ((Number) transitionAnimationStateC.getF()).floatValue();
                        float fFloatValue2 = ((Number) transitionAnimationStateC2.getF()).floatValue();
                        Stroke stroke2 = new Stroke(f5, 0.0f, 2, 0, 26);
                        float fD2 = Size.d(drawScope.t());
                        float fA = MathHelpersKt.a(0.4f, 0.5f, fFloatValue2);
                        float fA2 = MathHelpersKt.a(0.7f, 0.5f, fFloatValue2);
                        float fA3 = MathHelpersKt.a(0.5f, 0.5f, fFloatValue2);
                        float fA4 = MathHelpersKt.a(0.3f, 0.5f, fFloatValue2);
                        CheckDrawingCache checkDrawingCache2 = checkDrawingCache;
                        checkDrawingCache2.a.reset();
                        AndroidPath androidPath = checkDrawingCache2.a;
                        androidPath.a(0.2f * fD2, fA3 * fD2);
                        androidPath.c(fA * fD2, fA2 * fD2);
                        androidPath.c(0.8f * fD2, fD2 * fA4);
                        AndroidPathMeasure androidPathMeasure = checkDrawingCache2.b;
                        androidPathMeasure.b(androidPath);
                        AndroidPath androidPath2 = checkDrawingCache2.c;
                        androidPath2.reset();
                        androidPathMeasure.a(f6, androidPathMeasure.a.getLength() * fFloatValue, androidPath2);
                        DrawScope.y(drawScope, checkDrawingCache2.c, j3, 0.0f, stroke2, 52);
                        return Unit.a;
                    }
                };
                composerImplO.C(objF2);
            }
            composerImplO.T(false);
            CanvasKt.a(modifierG, (Function1) objF2, composerImplO, 0);
        }
        RecomposeScopeImpl recomposeScopeImplV = composerImplO.V();
        if (recomposeScopeImplV != null) {
            recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.CheckboxKt$CheckboxImpl$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Number) obj2).intValue();
                    CheckboxKt.a(z, toggleableState, modifier, checkboxColors, (Composer) obj, RecomposeScopeImplKt.a(i | 1));
                    return Unit.a;
                }
            };
        }
    }
}
