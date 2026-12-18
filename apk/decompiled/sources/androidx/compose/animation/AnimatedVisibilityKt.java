package androidx.compose.animation;

import androidx.compose.animation.core.Transition;
import androidx.compose.animation.core.TransitionState;
import androidx.compose.animation.core.TwoWayConverter;
import androidx.compose.animation.core.VectorConvertersKt;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.Composer$Companion$Empty$1;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.PersistentCompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.SkippableUpdater;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.StructuralEqualityPolicy;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.GraphicsLayerModifierKt;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.LayoutModifierKt;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntSizeKt;
import defpackage.l;
import defpackage.t5;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.EmptyMap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003¨\u0006\u0006²\u0006$\u0010\u0004\u001a\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001\"\u0004\b\u0000\u0010\u00008\nX\u008a\u0084\u0002²\u0006\u0012\u0010\u0005\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u00008\nX\u008a\u0084\u0002"}, d2 = {"T", "Lkotlin/Function2;", "Landroidx/compose/animation/EnterExitState;", "", "shouldDisposeBlockUpdated", "shouldDisposeAfterExit", "animation_release"}, k = 2, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class AnimatedVisibilityKt {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v28 */
    /* JADX WARN: Type inference failed for: r12v29, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r12v33 */
    public static final void a(final Transition transition, final Function1 function1, final Modifier modifier, final EnterTransition enterTransition, final ExitTransition exitTransition, final Function2 function2, final Function3 function3, Composer composer, final int i) {
        int i2;
        boolean z;
        Transition.DeferredAnimation deferredAnimationB;
        boolean z2;
        boolean z3;
        Transition.DeferredAnimation deferredAnimationB2;
        boolean z4;
        Transition.DeferredAnimation deferredAnimationB3;
        boolean z5;
        Transition.DeferredAnimation deferredAnimationB4;
        ?? r12;
        Transition.DeferredAnimation deferredAnimationB5;
        ParcelableSnapshotMutableState parcelableSnapshotMutableState = transition.c;
        ComposerImpl composerImplO = composer.o(-891967166);
        if ((i & 14) == 0) {
            i2 = (composerImplO.I(transition) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= composerImplO.k(function1) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= composerImplO.I(modifier) ? 256 : 128;
        }
        if ((i & 7168) == 0) {
            i2 |= composerImplO.I(enterTransition) ? 2048 : 1024;
        }
        if ((57344 & i) == 0) {
            i2 |= composerImplO.I(exitTransition) ? 16384 : 8192;
        }
        if ((458752 & i) == 0) {
            i2 |= composerImplO.k(function2) ? 131072 : 65536;
        }
        int i3 = i2 | 1572864;
        if ((29360128 & i) == 0) {
            i3 |= composerImplO.k(function3) ? 8388608 : 4194304;
        }
        if ((23967451 & i3) == 4793490 && composerImplO.r()) {
            composerImplO.v();
        } else {
            TransitionState transitionState = transition.a;
            if (((Boolean) function1.i(parcelableSnapshotMutableState.getF())).booleanValue() || ((Boolean) function1.i(transitionState.a())).booleanValue() || transition.c()) {
                composerImplO.e(1215497572);
                int i4 = ((i3 & 14) | 48) & 14;
                composerImplO.e(1157296644);
                boolean zI = composerImplO.I(transition);
                Object objF = composerImplO.f();
                Composer$Companion$Empty$1 composer$Companion$Empty$1 = Composer.Companion.a;
                if (zI || objF == composer$Companion$Empty$1) {
                    objF = transitionState.a();
                    composerImplO.C(objF);
                }
                composerImplO.T(false);
                if (transition.c()) {
                    objF = transitionState.a();
                }
                composerImplO.e(-466616829);
                EnterExitState enterExitStateD = d(transition, function1, objF, composerImplO);
                composerImplO.T(false);
                Object f = parcelableSnapshotMutableState.getF();
                composerImplO.e(-466616829);
                EnterExitState enterExitStateD2 = d(transition, function1, f, composerImplO);
                composerImplO.T(false);
                Transition transitionA = androidx.compose.animation.core.TransitionKt.a(transition, enterExitStateD, enterExitStateD2, composerImplO, i4 | 3072);
                composerImplO.T(false);
                MutableState mutableStateJ = SnapshotStateKt.j(function2, composerImplO);
                TransitionState transitionState2 = transitionA.a;
                TransitionState transitionState3 = transitionA.a;
                ParcelableSnapshotMutableState parcelableSnapshotMutableState2 = transitionA.c;
                Object objInvoke = function2.invoke(transitionState2.a(), parcelableSnapshotMutableState2.getF());
                composerImplO.e(1276593483);
                boolean zI2 = composerImplO.I(transitionA) | composerImplO.I(mutableStateJ);
                Object objF2 = composerImplO.f();
                if (zI2 || objF2 == composer$Companion$Empty$1) {
                    objF2 = new AnimatedVisibilityKt$AnimatedEnterExitImpl$shouldDisposeAfterExit$2$1(transitionA, mutableStateJ, null);
                    composerImplO.C(objF2);
                }
                composerImplO.T(false);
                MutableState mutableStateH = SnapshotStateKt.h(composerImplO, objInvoke, (Function2) objF2);
                Object objA = transitionState3.a();
                EnterExitState enterExitState = EnterExitState.h;
                if (objA != enterExitState || parcelableSnapshotMutableState2.getF() != enterExitState || !((Boolean) mutableStateH.getF()).booleanValue()) {
                    composerImplO.e(1157296644);
                    boolean zI3 = composerImplO.I(transition);
                    Object objF3 = composerImplO.f();
                    if (zI3 || objF3 == composer$Companion$Empty$1) {
                        objF3 = new AnimatedVisibilityScopeImpl(transitionA);
                        composerImplO.C(objF3);
                    }
                    composerImplO.T(false);
                    AnimatedVisibilityScopeImpl animatedVisibilityScopeImpl = (AnimatedVisibilityScopeImpl) objF3;
                    TwoWayConverter twoWayConverter = EnterExitTransitionKt.a;
                    composerImplO.e(914000546);
                    composerImplO.e(21614502);
                    composerImplO.e(1157296644);
                    boolean zI4 = composerImplO.I(transitionA);
                    Object objF4 = composerImplO.f();
                    if (zI4 || objF4 == composer$Companion$Empty$1) {
                        objF4 = SnapshotStateKt.e(enterTransition, StructuralEqualityPolicy.a);
                        composerImplO.C(objF4);
                    }
                    composerImplO.T(false);
                    MutableState mutableState = (MutableState) objF4;
                    Object objA2 = transitionState3.a();
                    Object f2 = parcelableSnapshotMutableState2.getF();
                    EnterExitState enterExitState2 = EnterExitState.g;
                    if (objA2 == f2 && transitionState3.a() == enterExitState2) {
                        if (transitionA.c()) {
                            mutableState.setValue(enterTransition);
                        } else {
                            mutableState.setValue(EnterTransition.a);
                        }
                    } else if (parcelableSnapshotMutableState2.getF() == enterExitState2) {
                        mutableState.setValue(((EnterTransition) mutableState.getF()).b(enterTransition));
                    }
                    EnterTransition enterTransition2 = (EnterTransition) mutableState.getF();
                    composerImplO.T(false);
                    composerImplO.e(-1363864804);
                    composerImplO.e(1157296644);
                    boolean zI5 = composerImplO.I(transitionA);
                    Object objF5 = composerImplO.f();
                    if (zI5 || objF5 == composer$Companion$Empty$1) {
                        objF5 = SnapshotStateKt.e(exitTransition, StructuralEqualityPolicy.a);
                        composerImplO.C(objF5);
                    }
                    composerImplO.T(false);
                    MutableState mutableState2 = (MutableState) objF5;
                    if (transitionState3.a() == parcelableSnapshotMutableState2.getF() && transitionState3.a() == enterExitState2) {
                        if (transitionA.c()) {
                            mutableState2.setValue(exitTransition);
                        } else {
                            mutableState2.setValue(ExitTransition.a);
                        }
                    } else if (parcelableSnapshotMutableState2.getF() != enterExitState2) {
                        mutableState2.setValue(((ExitTransition) mutableState2.getF()).b(exitTransition));
                    }
                    ExitTransition exitTransition2 = (ExitTransition) mutableState2.getF();
                    composerImplO.T(false);
                    boolean z6 = (enterTransition2.getB().b == null && exitTransition2.getC().b == null) ? false : true;
                    boolean z7 = (enterTransition2.getB().c == null && exitTransition2.getC().c == null) ? false : true;
                    composerImplO.e(1657242209);
                    if (z6) {
                        int i5 = IntOffset.c;
                        TwoWayConverter twoWayConverter2 = VectorConvertersKt.g;
                        composerImplO.e(-492369756);
                        Object objF6 = composerImplO.f();
                        if (objF6 == composer$Companion$Empty$1) {
                            objF6 = "Built-in slide";
                            composerImplO.C("Built-in slide");
                        }
                        z = false;
                        composerImplO.T(false);
                        deferredAnimationB = androidx.compose.animation.core.TransitionKt.b(transitionA, twoWayConverter2, (String) objF6, composerImplO, 0);
                    } else {
                        z = false;
                        deferredAnimationB = null;
                    }
                    composerImplO.T(z);
                    composerImplO.e(1657242379);
                    if (z7) {
                        TwoWayConverter twoWayConverter3 = VectorConvertersKt.h;
                        composerImplO.e(-492369756);
                        Object objF7 = composerImplO.f();
                        if (objF7 == composer$Companion$Empty$1) {
                            objF7 = "Built-in shrink/expand";
                            composerImplO.C("Built-in shrink/expand");
                        }
                        z2 = true;
                        z3 = false;
                        composerImplO.T(false);
                        deferredAnimationB2 = androidx.compose.animation.core.TransitionKt.b(transitionA, twoWayConverter3, (String) objF7, composerImplO, 0);
                    } else {
                        z2 = true;
                        z3 = false;
                        deferredAnimationB2 = null;
                    }
                    composerImplO.T(z3);
                    composerImplO.e(1657242547);
                    if (z7) {
                        int i6 = IntOffset.c;
                        TwoWayConverter twoWayConverter4 = VectorConvertersKt.g;
                        composerImplO.e(-492369756);
                        Object objF8 = composerImplO.f();
                        if (objF8 == composer$Companion$Empty$1) {
                            objF8 = "Built-in InterruptionHandlingOffset";
                            composerImplO.C("Built-in InterruptionHandlingOffset");
                        }
                        z4 = false;
                        composerImplO.T(false);
                        deferredAnimationB3 = androidx.compose.animation.core.TransitionKt.b(transitionA, twoWayConverter4, (String) objF8, composerImplO, 0);
                    } else {
                        z4 = false;
                        deferredAnimationB3 = null;
                    }
                    composerImplO.T(z4);
                    ChangeSize changeSize = enterTransition2.getB().c;
                    ChangeSize changeSize2 = exitTransition2.getC().c;
                    boolean z8 = !z7;
                    composerImplO.e(642253525);
                    boolean z9 = (enterTransition2.getB().a == null && exitTransition2.getC().a == null) ? false : z2;
                    boolean z10 = (enterTransition2.getB().d == null && exitTransition2.getC().d == null) ? false : z2;
                    composerImplO.e(-1158245383);
                    if (z9) {
                        TwoWayConverter twoWayConverter5 = VectorConvertersKt.a;
                        composerImplO.e(-492369756);
                        Object objF9 = composerImplO.f();
                        if (objF9 == composer$Companion$Empty$1) {
                            objF9 = "Built-in alpha";
                            composerImplO.C("Built-in alpha");
                        }
                        z5 = false;
                        composerImplO.T(false);
                        deferredAnimationB4 = androidx.compose.animation.core.TransitionKt.b(transitionA, twoWayConverter5, (String) objF9, composerImplO, 0);
                    } else {
                        z5 = false;
                        deferredAnimationB4 = null;
                    }
                    composerImplO.T(z5);
                    composerImplO.e(-1158245186);
                    if (z10) {
                        TwoWayConverter twoWayConverter6 = VectorConvertersKt.a;
                        composerImplO.e(-492369756);
                        Object objF10 = composerImplO.f();
                        if (objF10 == composer$Companion$Empty$1) {
                            objF10 = "Built-in scale";
                            composerImplO.C("Built-in scale");
                        }
                        r12 = 0;
                        composerImplO.T(false);
                        deferredAnimationB5 = androidx.compose.animation.core.TransitionKt.b(transitionA, twoWayConverter6, (String) objF10, composerImplO, 0);
                    } else {
                        r12 = 0;
                        deferredAnimationB5 = null;
                    }
                    composerImplO.T(r12);
                    t5 t5Var = new t5(deferredAnimationB4, deferredAnimationB5, transitionA, enterTransition2, exitTransition2, z10 ? androidx.compose.animation.core.TransitionKt.b(transitionA, EnterExitTransitionKt.a, "TransformOriginInterruptionHandling", composerImplO, r12) : null);
                    composerImplO.T(r12);
                    Modifier.Companion companion = Modifier.Companion.f;
                    Modifier modifierK = GraphicsLayerModifierKt.b(companion, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, !z8, 126975).K(new EnterExitTransitionElement(transitionA, deferredAnimationB2, deferredAnimationB3, deferredAnimationB, enterTransition2, exitTransition2, t5Var));
                    composerImplO.T(false);
                    Modifier modifierK2 = modifier.K(modifierK.K(companion));
                    composerImplO.e(-492369756);
                    Object objF11 = composerImplO.f();
                    if (objF11 == composer$Companion$Empty$1) {
                        objF11 = new AnimatedEnterExitMeasurePolicy(animatedVisibilityScopeImpl);
                        composerImplO.C(objF11);
                    }
                    composerImplO.T(false);
                    MeasurePolicy measurePolicy = (MeasurePolicy) objF11;
                    composerImplO.e(-1323940314);
                    int i7 = composerImplO.P;
                    PersistentCompositionLocalMap persistentCompositionLocalMapO = composerImplO.O();
                    ComposeUiNode.b.getClass();
                    Function0 function0 = ComposeUiNode.Companion.b;
                    ComposableLambdaImpl composableLambdaImplC = LayoutKt.c(modifierK2);
                    composerImplO.q();
                    if (composerImplO.O) {
                        composerImplO.t(function0);
                    } else {
                        composerImplO.A();
                    }
                    Updater.a(composerImplO, measurePolicy, ComposeUiNode.Companion.g);
                    Updater.a(composerImplO, persistentCompositionLocalMapO, ComposeUiNode.Companion.f);
                    Function2 function4 = ComposeUiNode.Companion.j;
                    if (composerImplO.O || !Intrinsics.a(composerImplO.f(), Integer.valueOf(i7))) {
                        l.v(i7, composerImplO, i7, function4);
                    }
                    l.x(0, composableLambdaImplC, new SkippableUpdater(composerImplO), composerImplO, 2058660585);
                    function3.g(animatedVisibilityScopeImpl, composerImplO, Integer.valueOf(((i3 >> 18) & 112) | 8));
                    composerImplO.T(false);
                    composerImplO.T(z2);
                    composerImplO.T(false);
                }
            }
        }
        RecomposeScopeImpl recomposeScopeImplV = composerImplO.V();
        if (recomposeScopeImplV != null) {
            recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedEnterExitImpl$4
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Number) obj2).intValue();
                    AnimatedVisibilityKt.a(transition, function1, modifier, enterTransition, exitTransition, function2, function3, (Composer) obj, RecomposeScopeImplKt.a(i | 1));
                    return Unit.a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x003e  */
    /* JADX WARN: Code duplicated, block: B:25:0x0044  */
    /* JADX WARN: Code duplicated, block: B:26:0x0047  */
    /* JADX WARN: Code duplicated, block: B:30:0x0050  */
    /* JADX WARN: Code duplicated, block: B:32:0x0056  */
    /* JADX WARN: Code duplicated, block: B:33:0x0059  */
    /* JADX WARN: Code duplicated, block: B:37:0x0066  */
    /* JADX WARN: Code duplicated, block: B:39:0x006c  */
    /* JADX WARN: Code duplicated, block: B:40:0x006f  */
    /* JADX WARN: Code duplicated, block: B:48:0x0089 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:49:0x008b  */
    /* JADX WARN: Code duplicated, block: B:50:0x008f  */
    /* JADX WARN: Code duplicated, block: B:54:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:56:? A[RETURN, SYNTHETIC] */
    public static final void b(final boolean z, Modifier modifier, final EnterTransition enterTransition, final ExitTransition exitTransition, String str, final ComposableLambdaImpl composableLambdaImpl, Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        int i4;
        Modifier modifier3;
        final String str2;
        final Modifier modifier4;
        RecomposeScopeImpl recomposeScopeImplV;
        int i5;
        int i6;
        int i7;
        ComposerImpl composerImplO = composer.o(2088733774);
        if ((i & 14) == 0) {
            i3 = (composerImplO.c(z) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i8 = i2 & 2;
        if (i8 == 0) {
            if ((i & 112) == 0) {
                modifier2 = modifier;
                i3 |= composerImplO.I(modifier2) ? 32 : 16;
            }
            if ((i & 896) == 0) {
                if (composerImplO.I(enterTransition)) {
                    i7 = 256;
                } else {
                    i7 = 128;
                }
                i3 |= i7;
            }
            if ((i & 7168) == 0) {
                if (composerImplO.I(exitTransition)) {
                    i6 = 2048;
                } else {
                    i6 = 1024;
                }
                i3 |= i6;
            }
            i4 = i3 | 24576;
            if ((i & 458752) == 0) {
                if (composerImplO.k(composableLambdaImpl)) {
                    i5 = 131072;
                } else {
                    i5 = 65536;
                }
                i4 |= i5;
            }
            if ((374491 & i4) == 74898 || !composerImplO.r()) {
                if (i8 != 0) {
                    modifier3 = Modifier.Companion.f;
                } else {
                    modifier3 = modifier2;
                }
                int i9 = i4 << 3;
                c(androidx.compose.animation.core.TransitionKt.e(Boolean.valueOf(z), "AnimatedVisibility", composerImplO, (i4 & 14) | ((i4 >> 9) & 112), 0), AnimatedVisibilityKt$AnimatedVisibility$1.g, modifier3, enterTransition, exitTransition, composableLambdaImpl, composerImplO, (i9 & 57344) | (i9 & 896) | 48 | (i9 & 7168) | (i4 & 458752));
                str2 = "AnimatedVisibility";
                modifier4 = modifier3;
            } else {
                composerImplO.v();
                str2 = str;
                modifier4 = modifier2;
            }
            recomposeScopeImplV = composerImplO.V();
            if (recomposeScopeImplV != null) {
                recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Number) obj2).intValue();
                        AnimatedVisibilityKt.b(z, modifier4, enterTransition, exitTransition, str2, composableLambdaImpl, (Composer) obj, RecomposeScopeImplKt.a(i | 1), i2);
                        return Unit.a;
                    }
                };
            }
        }
        i3 |= 48;
        modifier2 = modifier;
        if ((i & 896) == 0) {
            if (composerImplO.I(enterTransition)) {
                i7 = 256;
            } else {
                i7 = 128;
            }
            i3 |= i7;
        }
        if ((i & 7168) == 0) {
            if (composerImplO.I(exitTransition)) {
                i6 = 2048;
            } else {
                i6 = 1024;
            }
            i3 |= i6;
        }
        i4 = i3 | 24576;
        if ((i & 458752) == 0) {
            if (composerImplO.k(composableLambdaImpl)) {
                i5 = 131072;
            } else {
                i5 = 65536;
            }
            i4 |= i5;
        }
        if ((374491 & i4) == 74898) {
            if (i8 != 0) {
                modifier3 = Modifier.Companion.f;
            } else {
                modifier3 = modifier2;
            }
            int i10 = i4 << 3;
            c(androidx.compose.animation.core.TransitionKt.e(Boolean.valueOf(z), "AnimatedVisibility", composerImplO, (i4 & 14) | ((i4 >> 9) & 112), 0), AnimatedVisibilityKt$AnimatedVisibility$1.g, modifier3, enterTransition, exitTransition, composableLambdaImpl, composerImplO, (i10 & 57344) | (i10 & 896) | 48 | (i10 & 7168) | (i4 & 458752));
            str2 = "AnimatedVisibility";
            modifier4 = modifier3;
        } else {
            if (i8 != 0) {
                modifier3 = Modifier.Companion.f;
            } else {
                modifier3 = modifier2;
            }
            int i11 = i4 << 3;
            c(androidx.compose.animation.core.TransitionKt.e(Boolean.valueOf(z), "AnimatedVisibility", composerImplO, (i4 & 14) | ((i4 >> 9) & 112), 0), AnimatedVisibilityKt$AnimatedVisibility$1.g, modifier3, enterTransition, exitTransition, composableLambdaImpl, composerImplO, (i11 & 57344) | (i11 & 896) | 48 | (i11 & 7168) | (i4 & 458752));
            str2 = "AnimatedVisibility";
            modifier4 = modifier3;
        }
        recomposeScopeImplV = composerImplO.V();
        if (recomposeScopeImplV != null) {
            recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Number) obj2).intValue();
                    AnimatedVisibilityKt.b(z, modifier4, enterTransition, exitTransition, str2, composableLambdaImpl, (Composer) obj, RecomposeScopeImplKt.a(i | 1), i2);
                    return Unit.a;
                }
            };
        }
    }

    public static final void c(final Transition transition, final Function1 function1, final Modifier modifier, final EnterTransition enterTransition, final ExitTransition exitTransition, final Function3 function3, Composer composer, final int i) {
        int i2;
        Function3 function4;
        ComposerImpl composerImplO = composer.o(429978603);
        if ((i & 14) == 0) {
            i2 = (composerImplO.I(transition) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= composerImplO.k(function1) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= composerImplO.I(modifier) ? 256 : 128;
        }
        if ((i & 7168) == 0) {
            i2 |= composerImplO.I(enterTransition) ? 2048 : 1024;
        }
        if ((i & 57344) == 0) {
            i2 |= composerImplO.I(exitTransition) ? 16384 : 8192;
        }
        if ((458752 & i) == 0) {
            function4 = function3;
            i2 |= composerImplO.k(function4) ? 131072 : 65536;
        } else {
            function4 = function3;
        }
        if ((374491 & i2) == 74898 && composerImplO.r()) {
            composerImplO.v();
        } else {
            composerImplO.e(1276591712);
            boolean zK = composerImplO.k(function1) | composerImplO.I(transition);
            Object objF = composerImplO.f();
            if (zK || objF == Composer.Companion.a) {
                objF = new Function3<MeasureScope, Measurable, Constraints, MeasureResult>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibilityImpl$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(3);
                    }

                    /* JADX WARN: Code duplicated, block: B:7:0x002b  */
                    @Override // kotlin.jvm.functions.Function3
                    public final Object g(Object obj, Object obj2, Object obj3) {
                        long jA;
                        MeasureScope measureScope = (MeasureScope) obj;
                        final Placeable placeableV = ((Measurable) obj2).v(((Constraints) obj3).a);
                        if (measureScope.D0()) {
                            if (((Boolean) function1.i(transition.c.getF())).booleanValue()) {
                                jA = IntSizeKt.a(placeableV.f, placeableV.g);
                            } else {
                                jA = 0;
                            }
                        } else {
                            jA = IntSizeKt.a(placeableV.f, placeableV.g);
                        }
                        return measureScope.V((int) (jA >> 32), (int) (jA & 4294967295L), EmptyMap.f, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibilityImpl$1$1.1
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public final Object i(Object obj4) {
                                Placeable.PlacementScope.d((Placeable.PlacementScope) obj4, placeableV, 0, 0);
                                return Unit.a;
                            }
                        });
                    }
                };
                composerImplO.C(objF);
            }
            composerImplO.T(false);
            a(transition, function1, LayoutModifierKt.a(modifier, (Function3) objF), enterTransition, exitTransition, AnimatedVisibilityKt$AnimatedVisibilityImpl$2.g, function4, composerImplO, ((i2 << 6) & 29360128) | (57344 & i2) | 196608 | (i2 & 14) | (i2 & 112) | (i2 & 7168));
        }
        RecomposeScopeImpl recomposeScopeImplV = composerImplO.V();
        if (recomposeScopeImplV != null) {
            recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibilityImpl$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Number) obj2).intValue();
                    AnimatedVisibilityKt.c(transition, function1, modifier, enterTransition, exitTransition, function3, (Composer) obj, RecomposeScopeImplKt.a(i | 1));
                    return Unit.a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:6:0x0026  */
    /* JADX WARN: Code duplicated, block: B:9:0x0038  */
    public static final EnterExitState d(Transition transition, Function1 function1, Object obj, Composer composer) {
        composer.e(361571134);
        composer.p(-721835388, transition);
        boolean zC = transition.c();
        TransitionState transitionState = transition.a;
        EnterExitState enterExitState = EnterExitState.f;
        EnterExitState enterExitState2 = EnterExitState.h;
        EnterExitState enterExitState3 = EnterExitState.g;
        if (!zC) {
            composer.e(-492369756);
            Object objF = composer.f();
            if (objF == Composer.Companion.a) {
                objF = SnapshotStateKt.e(Boolean.FALSE, StructuralEqualityPolicy.a);
                composer.C(objF);
            }
            composer.G();
            MutableState mutableState = (MutableState) objF;
            if (((Boolean) function1.i(transitionState.a())).booleanValue()) {
                mutableState.setValue(Boolean.TRUE);
            }
            if (((Boolean) function1.i(obj)).booleanValue()) {
                enterExitState = enterExitState3;
            } else if (((Boolean) mutableState.getF()).booleanValue()) {
                enterExitState = enterExitState2;
            }
        } else if (((Boolean) function1.i(obj)).booleanValue()) {
            enterExitState = enterExitState3;
        } else if (((Boolean) function1.i(transitionState.a())).booleanValue()) {
            enterExitState = enterExitState2;
        }
        composer.F();
        composer.G();
        return enterExitState;
    }
}
