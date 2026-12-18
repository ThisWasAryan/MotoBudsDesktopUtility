package androidx.compose.foundation.layout;

import androidx.compose.ui.BiasAlignment;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import defpackage.l;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.EmptyMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/foundation/layout/BoxMeasurePolicy;", "Landroidx/compose/ui/layout/MeasurePolicy;", "foundation-layout_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
final /* data */ class BoxMeasurePolicy implements MeasurePolicy {
    public final BiasAlignment a;
    public final boolean b;

    public BoxMeasurePolicy(BiasAlignment biasAlignment, boolean z) {
        this.a = biasAlignment;
        this.b = z;
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    public final MeasureResult a(final MeasureScope measureScope, final List list, long j) {
        int iK;
        int iJ;
        Placeable placeableV;
        if (list.isEmpty()) {
            return measureScope.V(Constraints.k(j), Constraints.j(j), EmptyMap.f, BoxMeasurePolicy$measure$1.g);
        }
        long jB = this.b ? j : Constraints.b(j, 0, 0, 0, 0, 10);
        if (list.size() == 1) {
            final Measurable measurable = (Measurable) list.get(0);
            MeasurePolicy measurePolicy = BoxKt.a;
            Object v = measurable.getV();
            BoxChildDataNode boxChildDataNode = v instanceof BoxChildDataNode ? (BoxChildDataNode) v : null;
            if (boxChildDataNode != null ? boxChildDataNode.t : false) {
                iK = Constraints.k(j);
                iJ = Constraints.j(j);
                placeableV = measurable.v(Constraints.Companion.c(Constraints.k(j), Constraints.j(j)));
            } else {
                placeableV = measurable.v(jB);
                iK = Math.max(Constraints.k(j), placeableV.f);
                iJ = Math.max(Constraints.j(j), placeableV.g);
            }
            final int i = iJ;
            final int i2 = iK;
            final Placeable placeable = placeableV;
            return measureScope.V(i2, i, EmptyMap.f, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.foundation.layout.BoxMeasurePolicy$measure$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object i(Object obj) {
                    BoxKt.b((Placeable.PlacementScope) obj, placeable, measurable, measureScope.getF(), i2, i, this.a);
                    return Unit.a;
                }
            });
        }
        final Placeable[] placeableArr = new Placeable[list.size()];
        final Ref.IntRef intRef = new Ref.IntRef();
        intRef.f = Constraints.k(j);
        final Ref.IntRef intRef2 = new Ref.IntRef();
        intRef2.f = Constraints.j(j);
        int size = list.size();
        boolean z = false;
        for (int i3 = 0; i3 < size; i3++) {
            Measurable measurable2 = (Measurable) list.get(i3);
            MeasurePolicy measurePolicy2 = BoxKt.a;
            Object v2 = measurable2.getV();
            BoxChildDataNode boxChildDataNode2 = v2 instanceof BoxChildDataNode ? (BoxChildDataNode) v2 : null;
            if (boxChildDataNode2 != null ? boxChildDataNode2.t : false) {
                z = true;
            } else {
                Placeable placeableV2 = measurable2.v(jB);
                placeableArr[i3] = placeableV2;
                intRef.f = Math.max(intRef.f, placeableV2.f);
                intRef2.f = Math.max(intRef2.f, placeableV2.g);
            }
        }
        if (z) {
            int i4 = intRef.f;
            int i5 = i4 != Integer.MAX_VALUE ? i4 : 0;
            int i6 = intRef2.f;
            long jA = ConstraintsKt.a(i5, i4, i6 != Integer.MAX_VALUE ? i6 : 0, i6);
            int size2 = list.size();
            for (int i7 = 0; i7 < size2; i7++) {
                Measurable measurable3 = (Measurable) list.get(i7);
                MeasurePolicy measurePolicy3 = BoxKt.a;
                Object v3 = measurable3.getV();
                BoxChildDataNode boxChildDataNode3 = v3 instanceof BoxChildDataNode ? (BoxChildDataNode) v3 : null;
                if (boxChildDataNode3 != null ? boxChildDataNode3.t : false) {
                    placeableArr[i7] = measurable3.v(jA);
                }
            }
        }
        return measureScope.V(intRef.f, intRef2.f, EmptyMap.f, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.foundation.layout.BoxMeasurePolicy$measure$5
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj) {
                Placeable.PlacementScope placementScope = (Placeable.PlacementScope) obj;
                Placeable[] placeableArr2 = placeableArr;
                int length = placeableArr2.length;
                int i8 = 0;
                int i9 = 0;
                while (i9 < length) {
                    int i10 = i8;
                    Placeable placeable2 = placeableArr2[i9];
                    placeable2.getClass();
                    BoxKt.b(placementScope, placeable2, (Measurable) list.get(i10), measureScope.getF(), intRef.f, intRef2.f, this.a);
                    i9++;
                    i8 = i10 + 1;
                }
                return Unit.a;
            }
        });
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BoxMeasurePolicy)) {
            return false;
        }
        BoxMeasurePolicy boxMeasurePolicy = (BoxMeasurePolicy) obj;
        return this.a.equals(boxMeasurePolicy.a) && this.b == boxMeasurePolicy.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BoxMeasurePolicy(alignment=");
        sb.append(this.a);
        sb.append(", propagateMinConstraints=");
        return l.q(sb, this.b, ')');
    }
}
