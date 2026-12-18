package androidx.compose.material3;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.PersistentCompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.SkippableUpdater;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.LayoutIdKt;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.unit.Constraints;
import defpackage.l;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.EmptyMap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.math.MathKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
final class TimePickerKt$CircularLayout$2 extends Lambda implements Function2<Composer, Integer, Unit> {
    public final /* synthetic */ Modifier g;
    public final /* synthetic */ float h;
    public final /* synthetic */ ComposableLambdaImpl i;
    public final /* synthetic */ int j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TimePickerKt$CircularLayout$2(Modifier modifier, float f, ComposableLambdaImpl composableLambdaImpl, int i) {
        super(2);
        this.g = modifier;
        this.h = f;
        this.i = composableLambdaImpl;
        this.j = i;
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
    public final Object invoke(Object obj, Object obj2) {
        int i;
        ((Number) obj2).intValue();
        int iA = RecomposeScopeImplKt.a(this.j | 1);
        List list = TimePickerKt.a;
        ComposerImpl composerImplO = ((Composer) obj).o(1548175696);
        int i2 = iA & 6;
        Modifier modifier = this.g;
        if (i2 == 0) {
            i = (composerImplO.I(modifier) ? 4 : 2) | iA;
        } else {
            i = iA;
        }
        int i3 = iA & 48;
        final float f = this.h;
        if (i3 == 0) {
            i |= composerImplO.g(f) ? 32 : 16;
        }
        int i4 = iA & 384;
        ComposableLambdaImpl composableLambdaImpl = this.i;
        if (i4 == 0) {
            i |= composerImplO.k(composableLambdaImpl) ? 256 : 128;
        }
        if ((i & 147) == 146 && composerImplO.r()) {
            composerImplO.v();
        } else {
            composerImplO.e(1651957759);
            boolean z = (i & 112) == 32;
            Object objF = composerImplO.f();
            if (z || objF == Composer.Companion.a) {
                objF = new MeasurePolicy() { // from class: androidx.compose.material3.TimePickerKt$CircularLayout$1$1
                    @Override // androidx.compose.ui.layout.MeasurePolicy
                    public final MeasureResult a(MeasureScope measureScope, List list2, final long j) {
                        LayoutId layoutId;
                        LayoutId layoutId2;
                        Object obj3;
                        Object obj4;
                        final float fG0 = measureScope.G0(f);
                        int i5 = 0;
                        long jB = Constraints.b(j, 0, 0, 0, 0, 10);
                        ArrayList arrayList = new ArrayList(list2.size());
                        int size = list2.size();
                        int i6 = 0;
                        while (true) {
                            layoutId = LayoutId.g;
                            layoutId2 = LayoutId.f;
                            if (i6 >= size) {
                                break;
                            }
                            Object obj5 = list2.get(i6);
                            Measurable measurable = (Measurable) obj5;
                            if (LayoutIdKt.a(measurable) != layoutId2 && LayoutIdKt.a(measurable) != layoutId) {
                                arrayList.add(obj5);
                            }
                            i6++;
                        }
                        final ArrayList arrayList2 = new ArrayList(arrayList.size());
                        int size2 = arrayList.size();
                        for (int iD = 0; iD < size2; iD = l.d((Measurable) arrayList.get(iD), jB, arrayList2, iD, 1)) {
                        }
                        int size3 = list2.size();
                        int i7 = 0;
                        while (true) {
                            if (i7 >= size3) {
                                obj3 = null;
                                break;
                            }
                            obj3 = list2.get(i7);
                            if (LayoutIdKt.a((Measurable) obj3) == layoutId2) {
                                break;
                            }
                            i7++;
                        }
                        Measurable measurable2 = (Measurable) obj3;
                        int size4 = list2.size();
                        while (true) {
                            if (i5 >= size4) {
                                obj4 = null;
                                break;
                            }
                            obj4 = list2.get(i5);
                            if (LayoutIdKt.a((Measurable) obj4) == layoutId) {
                                break;
                            }
                            i5++;
                        }
                        Measurable measurable3 = (Measurable) obj4;
                        final float size5 = 6.2831855f / arrayList2.size();
                        final Placeable placeableV = measurable2 != null ? measurable2.v(jB) : null;
                        final Placeable placeableV2 = measurable3 != null ? measurable3.v(jB) : null;
                        return measureScope.V(Constraints.k(j), Constraints.j(j), EmptyMap.f, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.material3.TimePickerKt$CircularLayout$1$1.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public final Object i(Object obj6) {
                                long j2;
                                Placeable.PlacementScope placementScope = (Placeable.PlacementScope) obj6;
                                int i8 = 0;
                                Placeable placeable = placeableV;
                                if (placeable != null) {
                                    Placeable.PlacementScope.d(placementScope, placeable, 0, 0);
                                }
                                ArrayList arrayList3 = arrayList2;
                                int size6 = arrayList3.size();
                                while (true) {
                                    j2 = j;
                                    if (i8 >= size6) {
                                        break;
                                    }
                                    Placeable placeable2 = (Placeable) arrayList3.get(i8);
                                    int i9 = (Constraints.i(j2) / 2) - (placeable2.f / 2);
                                    int iH = (Constraints.h(j2) / 2) - (placeable2.g / 2);
                                    double d = fG0;
                                    double d2 = ((double) (size5 * i8)) - 1.5707963267948966d;
                                    Placeable.PlacementScope.d(placementScope, placeable2, MathKt.a((Math.cos(d2) * d) + ((double) i9)), MathKt.a((Math.sin(d2) * d) + ((double) iH)));
                                    i8++;
                                    arrayList3 = arrayList3;
                                }
                                Placeable placeable3 = placeableV2;
                                if (placeable3 != null) {
                                    Placeable.PlacementScope.d(placementScope, placeable3, (Constraints.k(j2) - placeable3.f) / 2, (Constraints.j(j2) - placeable3.g) / 2);
                                }
                                return Unit.a;
                            }
                        });
                    }
                };
                composerImplO.C(objF);
            }
            MeasurePolicy measurePolicy = (MeasurePolicy) objF;
            composerImplO.T(false);
            composerImplO.e(-1323940314);
            int i5 = composerImplO.P;
            PersistentCompositionLocalMap persistentCompositionLocalMapO = composerImplO.O();
            ComposeUiNode.b.getClass();
            Function0 function0 = ComposeUiNode.Companion.b;
            ComposableLambdaImpl composableLambdaImplC = LayoutKt.c(modifier);
            int i6 = (((((i << 3) & 112) | ((i >> 6) & 14)) << 9) & 7168) | 6;
            composerImplO.q();
            if (composerImplO.O) {
                composerImplO.t(function0);
            } else {
                composerImplO.A();
            }
            Updater.a(composerImplO, measurePolicy, ComposeUiNode.Companion.g);
            Updater.a(composerImplO, persistentCompositionLocalMapO, ComposeUiNode.Companion.f);
            Function2 function2 = ComposeUiNode.Companion.j;
            if (composerImplO.O || !Intrinsics.a(composerImplO.f(), Integer.valueOf(i5))) {
                l.v(i5, composerImplO, i5, function2);
            }
            l.x(0, composableLambdaImplC, new SkippableUpdater(composerImplO), composerImplO, 2058660585);
            composableLambdaImpl.invoke(composerImplO, Integer.valueOf((i6 >> 9) & 14));
            composerImplO.T(false);
            composerImplO.T(true);
            composerImplO.T(false);
        }
        RecomposeScopeImpl recomposeScopeImplV = composerImplO.V();
        if (recomposeScopeImplV != null) {
            recomposeScopeImplV.d = new TimePickerKt$CircularLayout$2(modifier, f, composableLambdaImpl, iA);
        }
        return Unit.a;
    }
}
