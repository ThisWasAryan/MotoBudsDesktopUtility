package androidx.compose.animation;

import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.animation.core.Transition;
import androidx.compose.animation.core.TransitionState;
import androidx.compose.animation.core.TwoWayConverter;
import androidx.compose.animation.core.VectorConvertersKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.Composer$Companion$Empty$1;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.PersistentCompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.GraphicsLayerModifierKt;
import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import defpackage.e3;
import defpackage.l;
import java.util.LinkedHashMap;
import java.util.ListIterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002¨\u0006\u0003²\u0006\u0012\u0010\u0002\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00008\nX\u008a\u0084\u0002"}, d2 = {"T", "", "alpha", "animation_release"}, k = 2, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class CrossfadeKt {
    public static final void a(final Transition transition, Modifier modifier, final FiniteAnimationSpec finiteAnimationSpec, Function1 function1, final ComposableLambdaImpl composableLambdaImpl, Composer composer, final int i) {
        Modifier modifier2;
        TransitionState transitionState = transition.a;
        ComposerImpl composerImplO = composer.o(679005231);
        if ((i & 14) == 0) {
            composerImplO.I(transition);
        }
        if ((i & 112) == 0) {
            modifier2 = modifier;
            composerImplO.I(modifier2);
        } else {
            modifier2 = modifier;
        }
        if ((i & 57344) == 0) {
            composerImplO.k(composableLambdaImpl);
        }
        composerImplO.e(-492369756);
        Object objF = composerImplO.f();
        Composer$Companion$Empty$1 composer$Companion$Empty$1 = Composer.Companion.a;
        Object obj = objF;
        if (objF == composer$Companion$Empty$1) {
            SnapshotStateList snapshotStateList = new SnapshotStateList();
            snapshotStateList.add(transitionState.a());
            composerImplO.C(snapshotStateList);
            obj = snapshotStateList;
        }
        composerImplO.T(false);
        SnapshotStateList snapshotStateList2 = (SnapshotStateList) obj;
        composerImplO.e(-492369756);
        Object objF2 = composerImplO.f();
        if (objF2 == composer$Companion$Empty$1) {
            objF2 = new LinkedHashMap();
            composerImplO.C(objF2);
        }
        composerImplO.T(false);
        Map map = (Map) objF2;
        ParcelableSnapshotMutableState parcelableSnapshotMutableState = transition.c;
        if (Intrinsics.a(transitionState.a(), parcelableSnapshotMutableState.getF()) && (snapshotStateList2.size() != 1 || !Intrinsics.a(snapshotStateList2.get(0), parcelableSnapshotMutableState.getF()))) {
            composerImplO.e(317053314);
            boolean zI = composerImplO.I(transition);
            Object objF3 = composerImplO.f();
            if (zI || objF3 == composer$Companion$Empty$1) {
                objF3 = new Function1<Object, Boolean>() { // from class: androidx.compose.animation.CrossfadeKt$Crossfade$4$1
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Object i(Object obj2) {
                        return Boolean.valueOf(!Intrinsics.a(obj2, transition.c.getF()));
                    }
                };
                composerImplO.C(objF3);
            }
            composerImplO.T(false);
            CollectionsKt.R(snapshotStateList2, (Function1) objF3);
            map.clear();
        }
        if (!map.containsKey(parcelableSnapshotMutableState.getF())) {
            ListIterator listIterator = snapshotStateList2.listIterator();
            int i2 = 0;
            while (true) {
                if (!listIterator.hasNext()) {
                    i2 = -1;
                    break;
                } else if (Intrinsics.a(listIterator.next(), parcelableSnapshotMutableState.getF())) {
                    break;
                } else {
                    i2++;
                }
            }
            if (i2 == -1) {
                snapshotStateList2.add(parcelableSnapshotMutableState.getF());
            } else {
                snapshotStateList2.set(i2, parcelableSnapshotMutableState.getF());
            }
            map.clear();
            int size = snapshotStateList2.size();
            for (int i3 = 0; i3 < size; i3++) {
                final Object obj2 = snapshotStateList2.get(i3);
                map.put(obj2, ComposableLambdaKt.b(composerImplO, -1426421288, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.animation.CrossfadeKt$Crossfade$5$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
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
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj3, Object obj4) {
                        Composer composer2 = (Composer) obj3;
                        if ((((Number) obj4).intValue() & 11) == 2 && composer2.r()) {
                            composer2.v();
                        } else {
                            final FiniteAnimationSpec finiteAnimationSpec2 = finiteAnimationSpec;
                            Function3<Transition.Segment<Object>, Composer, Integer, FiniteAnimationSpec<Float>> function3 = new Function3<Transition.Segment<Object>, Composer, Integer, FiniteAnimationSpec<Float>>() { // from class: androidx.compose.animation.CrossfadeKt$Crossfade$5$1$alpha$2
                                {
                                    super(3);
                                }

                                @Override // kotlin.jvm.functions.Function3
                                public final Object g(Object obj5, Object obj6, Object obj7) {
                                    Composer composer3 = (Composer) obj6;
                                    ((Number) obj7).intValue();
                                    composer3.e(438406499);
                                    composer3.G();
                                    return finiteAnimationSpec2;
                                }
                            };
                            composer2.e(-1338768149);
                            TwoWayConverter twoWayConverter = VectorConvertersKt.a;
                            composer2.e(-142660079);
                            Transition transition2 = transition;
                            Object objA = transition2.a.a();
                            composer2.e(-438678252);
                            Object obj5 = obj2;
                            float f = Intrinsics.a(objA, obj5) ? 1.0f : 0.0f;
                            composer2.G();
                            Float fValueOf = Float.valueOf(f);
                            Object f2 = transition2.c.getF();
                            composer2.e(-438678252);
                            float f3 = Intrinsics.a(f2, obj5) ? 1.0f : 0.0f;
                            composer2.G();
                            final Transition.TransitionAnimationState transitionAnimationStateC = androidx.compose.animation.core.TransitionKt.c(transition2, fValueOf, Float.valueOf(f3), (FiniteAnimationSpec) function3.g(transition2.b(), composer2, 0), twoWayConverter, composer2);
                            composer2.G();
                            composer2.G();
                            composer2.e(317054099);
                            boolean zI2 = composer2.I(transitionAnimationStateC);
                            Object objF4 = composer2.f();
                            if (zI2 || objF4 == Composer.Companion.a) {
                                objF4 = new Function1<GraphicsLayerScope, Unit>() { // from class: androidx.compose.animation.CrossfadeKt$Crossfade$5$1$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object i(Object obj6) {
                                        ((GraphicsLayerScope) obj6).q(((Number) transitionAnimationStateC.getF()).floatValue());
                                        return Unit.a;
                                    }
                                };
                                composer2.C(objF4);
                            }
                            composer2.G();
                            Modifier modifierA = GraphicsLayerModifierKt.a(Modifier.Companion.f, (Function1) objF4);
                            composer2.e(733328855);
                            MeasurePolicy measurePolicyC = BoxKt.c(Alignment.Companion.a, false, composer2);
                            composer2.e(-1323940314);
                            int p = composer2.getP();
                            PersistentCompositionLocalMap persistentCompositionLocalMapZ = composer2.z();
                            ComposeUiNode.b.getClass();
                            Function0 function0 = ComposeUiNode.Companion.b;
                            ComposableLambdaImpl composableLambdaImplC = LayoutKt.c(modifierA);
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
                            e3.w(composer2, composableLambdaImplC, composer2, 0, 2058660585);
                            composableLambdaImpl.g(obj5, composer2, 0);
                            composer2.G();
                            composer2.H();
                            composer2.G();
                            composer2.G();
                        }
                        return Unit.a;
                    }
                }));
            }
        }
        composerImplO.e(733328855);
        MeasurePolicy measurePolicyC = BoxKt.c(Alignment.Companion.a, false, composerImplO);
        composerImplO.e(-1323940314);
        int i4 = composerImplO.P;
        PersistentCompositionLocalMap persistentCompositionLocalMapO = composerImplO.O();
        ComposeUiNode.b.getClass();
        Function0 function0 = ComposeUiNode.Companion.b;
        ComposableLambdaImpl composableLambdaImplC = LayoutKt.c(modifier2);
        composerImplO.q();
        if (composerImplO.O) {
            composerImplO.t(function0);
        } else {
            composerImplO.A();
        }
        Updater.a(composerImplO, measurePolicyC, ComposeUiNode.Companion.g);
        Updater.a(composerImplO, persistentCompositionLocalMapO, ComposeUiNode.Companion.f);
        Function2 function2 = ComposeUiNode.Companion.j;
        if (composerImplO.O || !Intrinsics.a(composerImplO.f(), Integer.valueOf(i4))) {
            l.v(i4, composerImplO, i4, function2);
        }
        l.y(composerImplO, composableLambdaImplC, composerImplO, 0, 2058660585);
        composerImplO.e(-1621447954);
        int size2 = snapshotStateList2.size();
        for (int i5 = 0; i5 < size2; i5++) {
            Object obj3 = snapshotStateList2.get(i5);
            composerImplO.p(-450541366, obj3);
            Function2 function3 = (Function2) map.get(obj3);
            if (function3 != null) {
                function3.invoke(composerImplO, 0);
            }
            composerImplO.T(false);
        }
        l.z(composerImplO, false, false, true, false);
        composerImplO.T(false);
        RecomposeScopeImpl recomposeScopeImplV = composerImplO.V();
        if (recomposeScopeImplV != null) {
            final CrossfadeKt$Crossfade$3 crossfadeKt$Crossfade$3 = CrossfadeKt$Crossfade$3.g;
            final Modifier modifier3 = modifier2;
            recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.animation.CrossfadeKt$Crossfade$7
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj4, Object obj5) {
                    ((Number) obj5).intValue();
                    CrossfadeKt.a(transition, modifier3, finiteAnimationSpec, crossfadeKt$Crossfade$3, composableLambdaImpl, (Composer) obj4, RecomposeScopeImplKt.a(i | 1));
                    return Unit.a;
                }
            };
        }
    }

    public static final void b(final Object obj, Modifier modifier, FiniteAnimationSpec finiteAnimationSpec, String str, final ComposableLambdaImpl composableLambdaImpl, Composer composer, final int i, final int i2) {
        int i3;
        final Modifier modifier2;
        final FiniteAnimationSpec finiteAnimationSpec2;
        final String str2;
        ComposerImpl composerImplO = composer.o(-310686752);
        if ((i & 14) == 0) {
            i3 = i | (composerImplO.I(obj) ? 4 : 2);
        } else {
            i3 = i;
        }
        int i4 = i2 & 2;
        if (i4 != 0) {
            i3 |= 48;
        } else if ((i & 112) == 0) {
            i3 |= composerImplO.I(modifier) ? 32 : 16;
        }
        int i5 = i2 & 4;
        if (i5 != 0) {
            i3 |= 128;
        }
        int i6 = i3 | 3072;
        if ((i & 57344) == 0) {
            i6 |= composerImplO.k(composableLambdaImpl) ? 16384 : 8192;
        }
        if (i5 == 4 && (46811 & i6) == 9362 && composerImplO.r()) {
            composerImplO.v();
            modifier2 = modifier;
            finiteAnimationSpec2 = finiteAnimationSpec;
            str2 = str;
        } else {
            Modifier modifier3 = i4 != 0 ? Modifier.Companion.f : modifier;
            FiniteAnimationSpec finiteAnimationSpecD = i5 != 0 ? AnimationSpecKt.d(0, 0, null, 7) : finiteAnimationSpec;
            a(androidx.compose.animation.core.TransitionKt.e(obj, "Crossfade", composerImplO, (i6 & 14) | ((i6 >> 6) & 112), 0), modifier3, finiteAnimationSpecD, null, composableLambdaImpl, composerImplO, (i6 & 57344) | (i6 & 112) | 512);
            modifier2 = modifier3;
            finiteAnimationSpec2 = finiteAnimationSpecD;
            str2 = "Crossfade";
        }
        RecomposeScopeImpl recomposeScopeImplV = composerImplO.V();
        if (recomposeScopeImplV != null) {
            recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.animation.CrossfadeKt$Crossfade$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    ((Number) obj3).intValue();
                    CrossfadeKt.b(obj, modifier2, finiteAnimationSpec2, str2, composableLambdaImpl, (Composer) obj2, RecomposeScopeImplKt.a(i | 1), i2);
                    return Unit.a;
                }
            };
        }
    }
}
