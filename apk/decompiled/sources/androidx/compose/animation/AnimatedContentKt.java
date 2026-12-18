package androidx.compose.animation;

import androidx.compose.animation.core.Transition;
import androidx.compose.animation.core.TransitionState;
import androidx.compose.animation.core.VectorConvertersKt;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.material3.DisplayMode;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.Composer$Companion$Empty$1;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.PersistentCompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.StructuralEqualityPolicy;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.LayoutModifierKt;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.unit.Constraints;
import defpackage.l;
import java.util.LinkedHashMap;
import java.util.ListIterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.EmptyMap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"animation_release"}, k = 2, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class AnimatedContentKt {
    public static final void a(final Transition transition, final Modifier modifier, final Function1 function1, final Function1 function2, final ComposableLambdaImpl composableLambdaImpl, Composer composer, final int i) {
        TransitionState transitionState;
        boolean z;
        TransitionState transitionState2 = transition.a;
        ComposerImpl composerImplO = composer.o(-114689412);
        int i2 = (i & 14) == 0 ? (composerImplO.I(transition) ? 4 : 2) | i : i;
        if ((i & 112) == 0) {
            i2 |= composerImplO.I(modifier) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= composerImplO.k(function1) ? 256 : 128;
        }
        if ((i & 7168) == 0) {
            i2 |= composerImplO.I(Alignment.Companion.a) ? 2048 : 1024;
        }
        if ((57344 & i) == 0) {
            i2 |= composerImplO.k(function2) ? 16384 : 8192;
        }
        ComposableLambdaImpl composableLambdaImpl2 = composableLambdaImpl;
        if ((458752 & i) == 0) {
            i2 |= composerImplO.k(composableLambdaImpl2) ? 131072 : 65536;
        }
        if ((i2 & 374491) == 74898 && composerImplO.r()) {
            composerImplO.v();
        } else {
            composerImplO.e(1157296644);
            boolean zI = composerImplO.I(transition);
            Object objF = composerImplO.f();
            Composer$Companion$Empty$1 composer$Companion$Empty$1 = Composer.Companion.a;
            if (zI || objF == composer$Companion$Empty$1) {
                objF = new AnimatedContentTransitionScopeImpl(transition);
                composerImplO.C(objF);
            }
            composerImplO.T(false);
            final AnimatedContentTransitionScopeImpl animatedContentTransitionScopeImpl = (AnimatedContentTransitionScopeImpl) objF;
            composerImplO.e(1157296644);
            boolean zI2 = composerImplO.I(transition);
            Object objF2 = composerImplO.f();
            Object obj = objF2;
            if (zI2 || objF2 == composer$Companion$Empty$1) {
                Object[] objArr = {transitionState2.a()};
                SnapshotStateList snapshotStateList = new SnapshotStateList();
                snapshotStateList.addAll(ArraysKt.V(objArr));
                composerImplO.C(snapshotStateList);
                obj = snapshotStateList;
            }
            composerImplO.T(false);
            SnapshotStateList snapshotStateList2 = (SnapshotStateList) obj;
            composerImplO.e(1157296644);
            boolean zI3 = composerImplO.I(transition);
            Object objF3 = composerImplO.f();
            if (zI3 || objF3 == composer$Companion$Empty$1) {
                objF3 = new LinkedHashMap();
                composerImplO.C(objF3);
            }
            composerImplO.T(false);
            Map map = (Map) objF3;
            ParcelableSnapshotMutableState parcelableSnapshotMutableState = transition.c;
            if (!snapshotStateList2.contains(transitionState2.a())) {
                snapshotStateList2.clear();
                snapshotStateList2.add(transitionState2.a());
            }
            if (Intrinsics.a(transitionState2.a(), parcelableSnapshotMutableState.getF())) {
                if (snapshotStateList2.size() != 1 || !Intrinsics.a(snapshotStateList2.get(0), transitionState2.a())) {
                    snapshotStateList2.clear();
                    snapshotStateList2.add(transitionState2.a());
                }
                if (map.size() != 1 || map.containsKey(transitionState2.a())) {
                    map.clear();
                }
                animatedContentTransitionScopeImpl.getClass();
            }
            if (Intrinsics.a(transitionState2.a(), parcelableSnapshotMutableState.getF()) || snapshotStateList2.contains(parcelableSnapshotMutableState.getF())) {
                transitionState = transitionState2;
            } else {
                ListIterator listIterator = snapshotStateList2.listIterator();
                int i3 = 0;
                while (true) {
                    transitionState = transitionState2;
                    if (!listIterator.hasNext()) {
                        i3 = -1;
                        break;
                    } else {
                        if (Intrinsics.a(function2.i(listIterator.next()), function2.i(parcelableSnapshotMutableState.getF()))) {
                            break;
                        }
                        i3++;
                        transitionState2 = transitionState;
                    }
                }
                if (i3 == -1) {
                    snapshotStateList2.add(parcelableSnapshotMutableState.getF());
                } else {
                    snapshotStateList2.set(i3, parcelableSnapshotMutableState.getF());
                }
            }
            if (!map.containsKey(parcelableSnapshotMutableState.getF()) || !map.containsKey(transitionState.a())) {
                map.clear();
                int size = snapshotStateList2.size();
                int i4 = 0;
                while (i4 < size) {
                    final Object obj2 = snapshotStateList2.get(i4);
                    final SnapshotStateList snapshotStateList3 = snapshotStateList2;
                    final ComposableLambdaImpl composableLambdaImpl3 = composableLambdaImpl2;
                    map.put(obj2, ComposableLambdaKt.b(composerImplO, 885640742, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.animation.AnimatedContentKt$AnimatedContent$6$1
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
                                composer2.e(-492369756);
                                Object objF4 = composer2.f();
                                Function1 function3 = function1;
                                final AnimatedContentTransitionScopeImpl animatedContentTransitionScopeImpl2 = animatedContentTransitionScopeImpl;
                                Composer$Companion$Empty$1 composer$Companion$Empty$2 = Composer.Companion.a;
                                if (objF4 == composer$Companion$Empty$2) {
                                    objF4 = (ContentTransform) function3.i(animatedContentTransitionScopeImpl2);
                                    composer2.C(objF4);
                                }
                                composer2.G();
                                final ContentTransform contentTransform = (ContentTransform) objF4;
                                Transition transition2 = transition;
                                Transition.Segment segmentB = transition2.b();
                                ParcelableSnapshotMutableState parcelableSnapshotMutableState2 = transition2.c;
                                Object b = segmentB.getB();
                                final Object obj5 = obj2;
                                Boolean boolValueOf = Boolean.valueOf(Intrinsics.a(b, obj5));
                                composer2.e(1157296644);
                                boolean zI4 = composer2.I(boolValueOf);
                                Object objF5 = composer2.f();
                                if (zI4 || objF5 == composer$Companion$Empty$2) {
                                    objF5 = Intrinsics.a(transition2.b().getB(), obj5) ? ExitTransition.a : ((ContentTransform) function3.i(animatedContentTransitionScopeImpl2)).b;
                                    composer2.C(objF5);
                                }
                                composer2.G();
                                final ExitTransition exitTransition = (ExitTransition) objF5;
                                composer2.e(-492369756);
                                Object objF6 = composer2.f();
                                Object obj6 = objF6;
                                if (objF6 == composer$Companion$Empty$2) {
                                    boolean zA = Intrinsics.a(obj5, parcelableSnapshotMutableState2.getF());
                                    AnimatedContentTransitionScopeImpl.ChildData childData = new AnimatedContentTransitionScopeImpl.ChildData();
                                    childData.f = zA;
                                    composer2.C(childData);
                                    obj6 = childData;
                                }
                                composer2.G();
                                AnimatedContentTransitionScopeImpl.ChildData childData2 = (AnimatedContentTransitionScopeImpl.ChildData) obj6;
                                EnterTransition enterTransition = contentTransform.a;
                                Modifier modifierA = LayoutModifierKt.a(Modifier.Companion.f, new Function3<MeasureScope, Measurable, Constraints, MeasureResult>() { // from class: androidx.compose.animation.AnimatedContentKt$AnimatedContent$6$1.1
                                    {
                                        super(3);
                                    }

                                    @Override // kotlin.jvm.functions.Function3
                                    public final Object g(Object obj7, Object obj8, Object obj9) {
                                        final Placeable placeableV = ((Measurable) obj8).v(((Constraints) obj9).a);
                                        int i5 = placeableV.f;
                                        int i6 = placeableV.g;
                                        final ContentTransform contentTransform2 = contentTransform;
                                        return ((MeasureScope) obj7).V(i5, i6, EmptyMap.f, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.animation.AnimatedContentKt.AnimatedContent.6.1.1.1
                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            {
                                                super(1);
                                            }

                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object i(Object obj10) {
                                                float fD = contentTransform2.c.d();
                                                ((Placeable.PlacementScope) obj10).getClass();
                                                Placeable.PlacementScope.c(placeableV, 0, 0, fD);
                                                return Unit.a;
                                            }
                                        });
                                    }
                                });
                                childData2.f = Intrinsics.a(obj5, parcelableSnapshotMutableState2.getF());
                                Modifier modifierK = modifierA.K(childData2);
                                Function1<Object, Boolean> function4 = new Function1<Object, Boolean>() { // from class: androidx.compose.animation.AnimatedContentKt$AnimatedContent$6$1.3
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object i(Object obj7) {
                                        return Boolean.valueOf(Intrinsics.a(obj7, obj5));
                                    }
                                };
                                composer2.e(664245165);
                                boolean zI5 = composer2.I(exitTransition);
                                Object objF7 = composer2.f();
                                if (zI5 || objF7 == composer$Companion$Empty$2) {
                                    objF7 = new Function2<EnterExitState, EnterExitState, Boolean>() { // from class: androidx.compose.animation.AnimatedContentKt$AnimatedContent$6$1$4$1
                                        {
                                            super(2);
                                        }

                                        @Override // kotlin.jvm.functions.Function2
                                        public final Object invoke(Object obj7, Object obj8) {
                                            EnterExitState enterExitState = (EnterExitState) obj7;
                                            EnterExitState enterExitState2 = (EnterExitState) obj8;
                                            EnterExitState enterExitState3 = EnterExitState.h;
                                            return Boolean.valueOf(enterExitState == enterExitState3 && enterExitState2 == enterExitState3 && !exitTransition.getC().e);
                                        }
                                    };
                                    composer2.C(objF7);
                                }
                                Function2 function5 = (Function2) objF7;
                                composer2.G();
                                final SnapshotStateList snapshotStateList4 = snapshotStateList3;
                                final ComposableLambdaImpl composableLambdaImpl4 = composableLambdaImpl3;
                                AnimatedVisibilityKt.a(transition2, function4, modifierK, enterTransition, exitTransition, function5, ComposableLambdaKt.b(composer2, -616195562, new Function3<AnimatedVisibilityScope, Composer, Integer, Unit>() { // from class: androidx.compose.animation.AnimatedContentKt$AnimatedContent$6$1.5
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(3);
                                    }

                                    @Override // kotlin.jvm.functions.Function3
                                    public final Object g(Object obj7, Object obj8, Object obj9) {
                                        AnimatedVisibilityScope animatedVisibilityScope = (AnimatedVisibilityScope) obj7;
                                        Composer composer3 = (Composer) obj8;
                                        int iIntValue = ((Number) obj9).intValue();
                                        if ((iIntValue & 14) == 0) {
                                            iIntValue |= composer3.I(animatedVisibilityScope) ? 4 : 2;
                                        }
                                        if ((iIntValue & 91) == 18 && composer3.r()) {
                                            composer3.v();
                                        } else {
                                            final SnapshotStateList snapshotStateList5 = snapshotStateList4;
                                            final Object obj10 = obj5;
                                            final AnimatedContentTransitionScopeImpl animatedContentTransitionScopeImpl3 = animatedContentTransitionScopeImpl2;
                                            EffectsKt.b(animatedVisibilityScope, new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.compose.animation.AnimatedContentKt.AnimatedContent.6.1.5.1
                                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                {
                                                    super(1);
                                                }

                                                @Override // kotlin.jvm.functions.Function1
                                                public final Object i(Object obj11) {
                                                    final SnapshotStateList snapshotStateList6 = snapshotStateList5;
                                                    final Object obj12 = obj10;
                                                    final AnimatedContentTransitionScopeImpl animatedContentTransitionScopeImpl4 = animatedContentTransitionScopeImpl3;
                                                    return new DisposableEffectResult() { // from class: androidx.compose.animation.AnimatedContentKt$AnimatedContent$6$1$5$1$invoke$$inlined$onDispose$1
                                                        @Override // androidx.compose.runtime.DisposableEffectResult
                                                        public final void b() {
                                                            SnapshotStateList snapshotStateList7 = snapshotStateList6;
                                                            Object obj13 = obj12;
                                                            snapshotStateList7.remove(obj13);
                                                            animatedContentTransitionScopeImpl4.c.remove(obj13);
                                                        }
                                                    };
                                                }
                                            }, composer3);
                                            LinkedHashMap linkedHashMap = animatedContentTransitionScopeImpl3.c;
                                            animatedVisibilityScope.getClass();
                                            linkedHashMap.put(obj10, ((AnimatedVisibilityScopeImpl) animatedVisibilityScope).a);
                                            composer3.e(-492369756);
                                            Object objF8 = composer3.f();
                                            if (objF8 == Composer.Companion.a) {
                                                objF8 = new AnimatedContentScopeImpl(animatedVisibilityScope);
                                                composer3.C(objF8);
                                            }
                                            composer3.G();
                                            composableLambdaImpl4.k((AnimatedContentScopeImpl) objF8, obj10, composer3, 0);
                                        }
                                        return Unit.a;
                                    }
                                }), composer2, 12582912);
                            }
                            return Unit.a;
                        }
                    }));
                    i4++;
                    snapshotStateList2 = snapshotStateList3;
                    composableLambdaImpl2 = composableLambdaImpl;
                }
            }
            SnapshotStateList snapshotStateList4 = snapshotStateList2;
            Transition.Segment segmentB = transition.b();
            composerImplO.e(511388516);
            boolean zI4 = composerImplO.I(segmentB) | composerImplO.I(animatedContentTransitionScopeImpl);
            Object objF4 = composerImplO.f();
            if (zI4 || objF4 == composer$Companion$Empty$1) {
                objF4 = (ContentTransform) function1.i(animatedContentTransitionScopeImpl);
                composerImplO.C(objF4);
            }
            composerImplO.T(false);
            ContentTransform contentTransform = (ContentTransform) objF4;
            Transition transition2 = animatedContentTransitionScopeImpl.a;
            composerImplO.e(93755870);
            composerImplO.e(1157296644);
            boolean zI5 = composerImplO.I(animatedContentTransitionScopeImpl);
            Object objF5 = composerImplO.f();
            if (zI5 || objF5 == composer$Companion$Empty$1) {
                objF5 = SnapshotStateKt.e(Boolean.FALSE, StructuralEqualityPolicy.a);
                composerImplO.C(objF5);
            }
            composerImplO.T(false);
            MutableState mutableState = (MutableState) objF5;
            MutableState mutableStateJ = SnapshotStateKt.j(contentTransform.d, composerImplO);
            if (Intrinsics.a(transition2.a.a(), transition2.c.getF())) {
                mutableState.setValue(Boolean.FALSE);
            } else if (mutableStateJ.getF() != null) {
                mutableState.setValue(Boolean.TRUE);
            }
            boolean zBooleanValue = ((Boolean) mutableState.getF()).booleanValue();
            Modifier modifierB = Modifier.Companion.f;
            if (zBooleanValue) {
                Transition.DeferredAnimation deferredAnimationB = androidx.compose.animation.core.TransitionKt.b(animatedContentTransitionScopeImpl.a, VectorConvertersKt.h, null, composerImplO, 2);
                composerImplO.e(1157296644);
                boolean zI6 = composerImplO.I(deferredAnimationB);
                Object objF6 = composerImplO.f();
                if (zI6 || objF6 == composer$Companion$Empty$1) {
                    SizeTransform sizeTransform = (SizeTransform) mutableStateJ.getF();
                    if (sizeTransform == null || sizeTransform.a()) {
                        modifierB = ClipKt.b(modifierB);
                    }
                    objF6 = modifierB.K(new AnimatedContentTransitionScopeImpl.SizeModifier(deferredAnimationB, mutableStateJ));
                    composerImplO.C(objF6);
                }
                z = false;
                composerImplO.T(false);
                modifierB = (Modifier) objF6;
            } else {
                z = false;
            }
            composerImplO.T(z);
            Modifier modifierK = modifier.K(modifierB);
            composerImplO.e(-492369756);
            Object objF7 = composerImplO.f();
            if (objF7 == composer$Companion$Empty$1) {
                objF7 = new AnimatedContentMeasurePolicy(animatedContentTransitionScopeImpl);
                composerImplO.C(objF7);
            }
            composerImplO.T(z);
            AnimatedContentMeasurePolicy animatedContentMeasurePolicy = (AnimatedContentMeasurePolicy) objF7;
            composerImplO.e(-1323940314);
            int i5 = composerImplO.P;
            PersistentCompositionLocalMap persistentCompositionLocalMapO = composerImplO.O();
            ComposeUiNode.b.getClass();
            Function0 function0 = ComposeUiNode.Companion.b;
            ComposableLambdaImpl composableLambdaImplC = LayoutKt.c(modifierK);
            composerImplO.q();
            if (composerImplO.O) {
                composerImplO.t(function0);
            } else {
                composerImplO.A();
            }
            Updater.a(composerImplO, animatedContentMeasurePolicy, ComposeUiNode.Companion.g);
            Updater.a(composerImplO, persistentCompositionLocalMapO, ComposeUiNode.Companion.f);
            Function2 function3 = ComposeUiNode.Companion.j;
            if (composerImplO.O || !Intrinsics.a(composerImplO.f(), Integer.valueOf(i5))) {
                l.v(i5, composerImplO, i5, function3);
            }
            l.y(composerImplO, composableLambdaImplC, composerImplO, 0, 2058660585);
            composerImplO.e(-441506448);
            int size2 = snapshotStateList4.size();
            for (int i6 = 0; i6 < size2; i6++) {
                Object obj3 = snapshotStateList4.get(i6);
                composerImplO.p(-1739558576, function2.i(obj3));
                Function2 function4 = (Function2) map.get(obj3);
                if (function4 != null) {
                    function4.invoke(composerImplO, 0);
                }
                composerImplO.T(false);
            }
            l.z(composerImplO, false, false, true, false);
        }
        RecomposeScopeImpl recomposeScopeImplV = composerImplO.V();
        if (recomposeScopeImplV != null) {
            recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.animation.AnimatedContentKt$AnimatedContent$9
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj4, Object obj5) {
                    ((Number) obj5).intValue();
                    AnimatedContentKt.a(transition, modifier, function1, function2, composableLambdaImpl, (Composer) obj4, RecomposeScopeImplKt.a(i | 1));
                    return Unit.a;
                }
            };
        }
    }

    public static final void b(final DisplayMode displayMode, final Modifier modifier, final Function1 function1, Alignment alignment, final String str, Function1 function2, final ComposableLambdaImpl composableLambdaImpl, Composer composer, final int i) {
        int i2;
        final Alignment alignment2;
        final Function1 function3;
        ComposerImpl composerImplO = composer.o(2132720749);
        if ((i & 14) == 0) {
            i2 = (composerImplO.I(displayMode) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= composerImplO.I(modifier) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= composerImplO.k(function1) ? 256 : 128;
        }
        int i3 = i2 | 3072;
        if ((i & 57344) == 0) {
            i3 |= composerImplO.I(str) ? 16384 : 8192;
        }
        int i4 = i3 | 196608;
        if ((3670016 & i) == 0) {
            i4 |= composerImplO.k(composableLambdaImpl) ? 1048576 : 524288;
        }
        if ((2995931 & i4) == 599186 && composerImplO.r()) {
            composerImplO.v();
            alignment2 = alignment;
            function3 = function2;
        } else {
            Transition transitionE = androidx.compose.animation.core.TransitionKt.e(displayMode, str, composerImplO, (i4 & 14) | ((i4 >> 9) & 112), 0);
            int i5 = i4 & 8176;
            int i6 = i4 >> 3;
            AnimatedContentKt$AnimatedContent$2 animatedContentKt$AnimatedContent$2 = AnimatedContentKt$AnimatedContent$2.g;
            a(transitionE, modifier, function1, animatedContentKt$AnimatedContent$2, composableLambdaImpl, composerImplO, (57344 & i6) | i5 | (i6 & 458752));
            alignment2 = Alignment.Companion.a;
            function3 = animatedContentKt$AnimatedContent$2;
        }
        RecomposeScopeImpl recomposeScopeImplV = composerImplO.V();
        if (recomposeScopeImplV != null) {
            recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.animation.AnimatedContentKt$AnimatedContent$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Number) obj2).intValue();
                    AnimatedContentKt.b(displayMode, modifier, function1, alignment2, str, function3, composableLambdaImpl, (Composer) obj, RecomposeScopeImplKt.a(i | 1));
                    return Unit.a;
                }
            };
        }
    }

    public static final SizeTransform c(Function2 function2) {
        return new SizeTransformImpl(function2);
    }
}
