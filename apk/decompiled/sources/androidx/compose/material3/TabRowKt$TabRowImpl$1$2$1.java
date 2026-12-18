package androidx.compose.material3;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.MultiContentMeasurePolicy;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.Dp;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00042\u0006\u0010\u0006\u001a\u00020\u0007H\n¢\u0006\u0004\b\b\u0010\t"}, d2 = {"<anonymous>", "Landroidx/compose/ui/layout/MeasureResult;", "Landroidx/compose/ui/layout/MeasureScope;", "<name for destructuring parameter 0>", "", "Landroidx/compose/ui/layout/Measurable;", "constraints", "Landroidx/compose/ui/unit/Constraints;", "measure-3p2s80s", "(Landroidx/compose/ui/layout/MeasureScope;Ljava/util/List;J)Landroidx/compose/ui/layout/MeasureResult;"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
final class TabRowKt$TabRowImpl$1$2$1 implements MultiContentMeasurePolicy {

    /* JADX INFO: renamed from: androidx.compose.material3.TabRowKt$TabRowImpl$1$2$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "Landroidx/compose/ui/layout/Placeable$PlacementScope;", "invoke"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    @SourceDebugExtension
    final class AnonymousClass2 extends Lambda implements Function1<Placeable.PlacementScope, Unit> {
        public final /* synthetic */ ArrayList g;
        public final /* synthetic */ ArrayList h;
        public final /* synthetic */ ArrayList i;
        public final /* synthetic */ Ref.IntRef j;
        public final /* synthetic */ int k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, Ref.IntRef intRef, int i) {
            super(1);
            this.g = arrayList;
            this.h = arrayList2;
            this.i = arrayList3;
            this.j = intRef;
            this.k = i;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object i(Object obj) {
            int i;
            Placeable.PlacementScope placementScope = (Placeable.PlacementScope) obj;
            ArrayList arrayList = this.g;
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                Placeable.PlacementScope.g(placementScope, (Placeable) arrayList.get(i2), this.j.f * i2, 0);
            }
            ArrayList arrayList2 = this.h;
            int size2 = arrayList2.size();
            int i3 = 0;
            while (true) {
                i = this.k;
                if (i3 >= size2) {
                    break;
                }
                Placeable placeable = (Placeable) arrayList2.get(i3);
                Placeable.PlacementScope.g(placementScope, placeable, 0, i - placeable.g);
                i3++;
            }
            ArrayList arrayList3 = this.i;
            int size3 = arrayList3.size();
            for (int i4 = 0; i4 < size3; i4++) {
                Placeable placeable2 = (Placeable) arrayList3.get(i4);
                Placeable.PlacementScope.g(placementScope, placeable2, 0, i - placeable2.g);
            }
            return Unit.a;
        }
    }

    @Override // androidx.compose.ui.layout.MultiContentMeasurePolicy
    public final MeasureResult c(MeasureScope measureScope, ArrayList arrayList, long j) {
        List list = (List) arrayList.get(0);
        int i = Constraints.i(j);
        int size = list.size();
        Ref.IntRef intRef = new Ref.IntRef();
        if (size > 0) {
            intRef.f = i / size;
        }
        Integer numValueOf = 0;
        int size2 = list.size();
        for (int i2 = 0; i2 < size2; i2++) {
            numValueOf = Integer.valueOf(Math.max(((Measurable) list.get(i2)).c(intRef.f), numValueOf.intValue()));
        }
        int iIntValue = numValueOf.intValue();
        ArrayList arrayList2 = new ArrayList(size);
        for (int i3 = 0; i3 < size; i3++) {
            Dp dp = new Dp(measureScope.n(Math.min(((Measurable) list.get(i3)).u(iIntValue), intRef.f)) - (TabKt.c * 2.0f));
            Dp dp2 = new Dp(24.0f);
            if (dp.compareTo(dp2) < 0) {
                dp = dp2;
            }
            arrayList2.add(new TabPosition(measureScope.n(intRef.f) * i3, measureScope.n(intRef.f), dp.f));
        }
        throw null;
    }
}
