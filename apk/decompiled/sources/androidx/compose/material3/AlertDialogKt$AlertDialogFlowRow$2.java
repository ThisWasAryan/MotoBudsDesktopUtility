package androidx.compose.material3;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.PaddingValuesImpl;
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
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyMap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
final class AlertDialogKt$AlertDialogFlowRow$2 extends Lambda implements Function2<Composer, Integer, Unit> {
    public final /* synthetic */ float g;
    public final /* synthetic */ float h;
    public final /* synthetic */ ComposableLambdaImpl i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AlertDialogKt$AlertDialogFlowRow$2(float f, float f2, ComposableLambdaImpl composableLambdaImpl, int i) {
        super(2);
        this.g = f;
        this.h = f2;
        this.i = composableLambdaImpl;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int iA = RecomposeScopeImplKt.a(439);
        PaddingValuesImpl paddingValuesImpl = AlertDialogKt.a;
        ComposerImpl composerImplO = ((Composer) obj).o(586821353);
        int i = iA & 147;
        final float f = this.g;
        final float f2 = this.h;
        ComposableLambdaImpl composableLambdaImpl = this.i;
        if (i == 146 && composerImplO.r()) {
            composerImplO.v();
        } else {
            composerImplO.e(-1133133582);
            Object objF = composerImplO.f();
            if (objF == Composer.Companion.a) {
                objF = new MeasurePolicy() { // from class: androidx.compose.material3.AlertDialogKt$AlertDialogFlowRow$1$1
                    public static final void f(ArrayList arrayList, Ref.IntRef intRef, MeasureScope measureScope, float f3, ArrayList arrayList2, ArrayList arrayList3, Ref.IntRef intRef2, ArrayList arrayList4, Ref.IntRef intRef3, Ref.IntRef intRef4) {
                        if (!arrayList.isEmpty()) {
                            intRef.f = measureScope.b1(f3) + intRef.f;
                        }
                        arrayList.add(0, CollectionsKt.k0(arrayList2));
                        arrayList3.add(Integer.valueOf(intRef2.f));
                        arrayList4.add(Integer.valueOf(intRef.f));
                        intRef.f += intRef2.f;
                        intRef3.f = Math.max(intRef3.f, intRef4.f);
                        arrayList2.clear();
                        intRef4.f = 0;
                        intRef2.f = 0;
                    }

                    @Override // androidx.compose.ui.layout.MeasurePolicy
                    public final MeasureResult a(final MeasureScope measureScope, List list, long j) {
                        Placeable placeable;
                        final ArrayList arrayList = new ArrayList();
                        ArrayList arrayList2 = new ArrayList();
                        final ArrayList arrayList3 = new ArrayList();
                        Ref.IntRef intRef = new Ref.IntRef();
                        Ref.IntRef intRef2 = new Ref.IntRef();
                        ArrayList arrayList4 = new ArrayList();
                        Ref.IntRef intRef3 = new Ref.IntRef();
                        Ref.IntRef intRef4 = new Ref.IntRef();
                        int size = list.size();
                        int i2 = 0;
                        while (i2 < size) {
                            Placeable placeableV = ((Measurable) list.get(i2)).v(j);
                            boolean zIsEmpty = arrayList4.isEmpty();
                            int i3 = size;
                            float f3 = f;
                            if (zIsEmpty) {
                                placeable = placeableV;
                            } else {
                                ArrayList arrayList5 = arrayList;
                                Ref.IntRef intRef5 = intRef2;
                                if (measureScope.b1(f3) + intRef3.f + placeableV.f <= Constraints.i(j)) {
                                    arrayList = arrayList5;
                                    intRef2 = intRef5;
                                    placeable = placeableV;
                                } else {
                                    intRef2 = intRef5;
                                    placeable = placeableV;
                                    arrayList = arrayList5;
                                    f(arrayList, intRef2, measureScope, f2, arrayList4, arrayList2, intRef4, arrayList3, intRef, intRef3);
                                }
                            }
                            if (!arrayList4.isEmpty()) {
                                intRef3.f = measureScope.b1(f3) + intRef3.f;
                            }
                            arrayList4.add(placeable);
                            intRef3.f += placeable.f;
                            intRef4.f = Math.max(intRef4.f, placeable.g);
                            i2++;
                            size = i3;
                        }
                        if (!arrayList4.isEmpty()) {
                            f(arrayList, intRef2, measureScope, f2, arrayList4, arrayList2, intRef4, arrayList3, intRef, intRef3);
                        }
                        final int iMax = Math.max(intRef.f, Constraints.k(j));
                        int iMax2 = Math.max(intRef2.f, Constraints.j(j));
                        final float f4 = f;
                        return measureScope.V(iMax, iMax2, EmptyMap.f, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.material3.AlertDialogKt$AlertDialogFlowRow$1$1.2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public final Object i(Object obj3) {
                                MeasureScope measureScope2;
                                Placeable.PlacementScope placementScope = (Placeable.PlacementScope) obj3;
                                ArrayList arrayList6 = arrayList;
                                int size2 = arrayList6.size();
                                for (int i4 = 0; i4 < size2; i4++) {
                                    List list2 = (List) arrayList6.get(i4);
                                    int size3 = list2.size();
                                    int[] iArr = new int[size3];
                                    int i5 = 0;
                                    while (true) {
                                        measureScope2 = measureScope;
                                        if (i5 >= size3) {
                                            break;
                                        }
                                        iArr[i5] = ((Placeable) list2.get(i5)).f + (i5 < list2.size() + (-1) ? measureScope2.b1(f4) : 0);
                                        i5++;
                                    }
                                    int[] iArr2 = new int[size3];
                                    for (int i6 = 0; i6 < size3; i6++) {
                                        iArr2[i6] = 0;
                                    }
                                    Arrangement.b.c(measureScope2, iMax, iArr, measureScope2.getF(), iArr2);
                                    int size4 = list2.size();
                                    for (int i7 = 0; i7 < size4; i7++) {
                                        Placeable.PlacementScope.d(placementScope, (Placeable) list2.get(i7), iArr2[i7], ((Number) arrayList3.get(i4)).intValue());
                                    }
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
            int i2 = composerImplO.P;
            PersistentCompositionLocalMap persistentCompositionLocalMapO = composerImplO.O();
            ComposeUiNode.b.getClass();
            Function0 function0 = ComposeUiNode.Companion.b;
            ComposableLambdaImpl composableLambdaImplC = LayoutKt.c(Modifier.Companion.f);
            composerImplO.q();
            if (composerImplO.O) {
                composerImplO.t(function0);
            } else {
                composerImplO.A();
            }
            Updater.a(composerImplO, measurePolicy, ComposeUiNode.Companion.g);
            Updater.a(composerImplO, persistentCompositionLocalMapO, ComposeUiNode.Companion.f);
            Function2 function2 = ComposeUiNode.Companion.j;
            if (composerImplO.O || !Intrinsics.a(composerImplO.f(), Integer.valueOf(i2))) {
                l.v(i2, composerImplO, i2, function2);
            }
            l.x(0, composableLambdaImplC, new SkippableUpdater(composerImplO), composerImplO, 2058660585);
            composableLambdaImpl.invoke(composerImplO, 6);
            composerImplO.T(false);
            composerImplO.T(true);
            composerImplO.T(false);
        }
        RecomposeScopeImpl recomposeScopeImplV = composerImplO.V();
        if (recomposeScopeImplV != null) {
            recomposeScopeImplV.d = new AlertDialogKt$AlertDialogFlowRow$2(f, f2, composableLambdaImpl, iA);
        }
        return Unit.a;
    }
}
