package androidx.compose.material3;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.VectorConvertersKt;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.MultiContentMeasurePolicy;
import androidx.compose.ui.layout.Placeable;
import defpackage.l;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.EmptyMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.internal.ContextScope;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/material3/SegmentedButtonContentMeasurePolicy;", "Landroidx/compose/ui/layout/MultiContentMeasurePolicy;", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class SegmentedButtonContentMeasurePolicy implements MultiContentMeasurePolicy {
    public final ContextScope a;
    public Animatable b;
    public Integer c;

    public SegmentedButtonContentMeasurePolicy(ContextScope contextScope) {
        this.a = contextScope;
    }

    @Override // androidx.compose.ui.layout.MultiContentMeasurePolicy
    public final MeasureResult c(final MeasureScope measureScope, ArrayList arrayList, long j) {
        Object obj;
        Object obj2;
        Object obj3;
        int i = 0;
        List list = (List) arrayList.get(0);
        int i2 = 1;
        List list2 = (List) arrayList.get(1);
        final ArrayList arrayList2 = new ArrayList(list.size());
        int size = list.size();
        int iD = 0;
        while (iD < size) {
            iD = l.d((Measurable) list.get(iD), j, arrayList2, iD, 1);
        }
        if (!arrayList2.isEmpty()) {
            obj = arrayList2.get(0);
            int i3 = ((Placeable) obj).f;
            int size2 = arrayList2.size() - 1;
            if (1 <= size2) {
                int i4 = 1;
                while (true) {
                    Object obj4 = arrayList2.get(i4);
                    int i5 = ((Placeable) obj4).f;
                    if (i3 < i5) {
                        obj = obj4;
                        i3 = i5;
                    }
                    if (i4 == size2) {
                        break;
                    }
                    i4++;
                }
            }
        } else {
            obj = null;
        }
        Placeable placeable = (Placeable) obj;
        int i6 = placeable != null ? placeable.f : 0;
        final ArrayList arrayList3 = new ArrayList(list2.size());
        int size3 = list2.size();
        int iD2 = 0;
        while (iD2 < size3) {
            ArrayList arrayList4 = arrayList3;
            iD2 = l.d((Measurable) list2.get(iD2), j, arrayList4, iD2, 1);
            arrayList3 = arrayList4;
        }
        if (!arrayList3.isEmpty()) {
            obj2 = arrayList3.get(0);
            int i7 = ((Placeable) obj2).f;
            int size4 = arrayList3.size() - 1;
            if (1 <= size4) {
                int i8 = 1;
                while (true) {
                    Object obj5 = arrayList3.get(i8);
                    int i9 = ((Placeable) obj5).f;
                    if (i7 < i9) {
                        obj2 = obj5;
                        i7 = i9;
                    }
                    if (i8 == size4) {
                        break;
                    }
                    i8++;
                }
            }
        } else {
            obj2 = null;
        }
        Placeable placeable2 = (Placeable) obj2;
        Integer numValueOf = placeable2 != null ? Integer.valueOf(placeable2.f) : null;
        if (!arrayList3.isEmpty()) {
            obj3 = arrayList3.get(0);
            int i10 = ((Placeable) obj3).g;
            int size5 = arrayList3.size() - 1;
            if (1 <= size5) {
                while (true) {
                    Object obj6 = arrayList3.get(i2);
                    int i11 = ((Placeable) obj6).g;
                    if (i10 < i11) {
                        obj3 = obj6;
                        i10 = i11;
                    }
                    if (i2 == size5) {
                        break;
                    }
                    i2++;
                }
            }
        } else {
            obj3 = null;
        }
        Placeable placeable3 = (Placeable) obj3;
        final int i12 = placeable3 != null ? placeable3.g : 0;
        int iB1 = measureScope.b1(8.0f) + Math.max(measureScope.b1(18.0f), i6) + (numValueOf != null ? numValueOf.intValue() : 0);
        if (i6 == 0) {
            i = (-(measureScope.b1(8.0f) + measureScope.b1(18.0f))) / 2;
        }
        final int i13 = i;
        Integer num = this.c;
        if (num == null) {
            this.c = Integer.valueOf(i13);
        } else {
            Animatable animatable = this.b;
            if (animatable == null) {
                animatable = new Animatable(num, VectorConvertersKt.b, null, 12);
                this.b = animatable;
            }
            if (((Number) animatable.e.getF()).intValue() != i13) {
                BuildersKt.c(this.a, null, null, new SegmentedButtonContentMeasurePolicy$measure$1(animatable, i13, null), 3);
            }
        }
        return measureScope.V(iB1, i12, EmptyMap.f, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.material3.SegmentedButtonContentMeasurePolicy$measure$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj7) {
                int i14;
                Placeable.PlacementScope placementScope = (Placeable.PlacementScope) obj7;
                ArrayList arrayList5 = arrayList2;
                int size6 = arrayList5.size();
                int i15 = 0;
                while (true) {
                    i14 = i12;
                    if (i15 >= size6) {
                        break;
                    }
                    Placeable placeable4 = (Placeable) arrayList5.get(i15);
                    Placeable.PlacementScope.d(placementScope, placeable4, 0, (i14 - placeable4.g) / 2);
                    i15++;
                }
                MeasureScope measureScope2 = measureScope;
                int iB2 = measureScope2.b1(8.0f) + measureScope2.b1(18.0f);
                Animatable animatable2 = this.b;
                int iIntValue = iB2 + (animatable2 != null ? ((Number) animatable2.d()).intValue() : i13);
                ArrayList arrayList6 = arrayList3;
                int size7 = arrayList6.size();
                for (int i16 = 0; i16 < size7; i16++) {
                    Placeable placeable5 = (Placeable) arrayList6.get(i16);
                    Placeable.PlacementScope.d(placementScope, placeable5, iIntValue, (i14 - placeable5.g) / 2);
                }
                return Unit.a;
            }
        });
    }
}
