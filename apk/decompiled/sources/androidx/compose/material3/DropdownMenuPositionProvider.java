package androidx.compose.material3;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.Immutable;
import androidx.compose.ui.unit.DpOffset;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntOffsetKt;
import androidx.compose.ui.unit.IntRect;
import androidx.compose.ui.unit.IntRectKt;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.compose.ui.window.PopupPositionProvider;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Immutable
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/material3/DropdownMenuPositionProvider;", "Landroidx/compose/ui/window/PopupPositionProvider;", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final /* data */ class DropdownMenuPositionProvider implements PopupPositionProvider {

    /* JADX INFO: renamed from: androidx.compose.material3.DropdownMenuPositionProvider$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "<anonymous parameter 0>", "Landroidx/compose/ui/unit/IntRect;", "<anonymous parameter 1>", "invoke"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    final class AnonymousClass2 extends Lambda implements Function2<IntRect, IntRect, Unit> {
        static {
            new AnonymousClass2(2);
        }

        @Override // kotlin.jvm.functions.Function2
        public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return Unit.a;
        }
    }

    @Override // androidx.compose.ui.window.PopupPositionProvider
    public final long a(IntRect intRect, long j, LayoutDirection layoutDirection, long j2) {
        Object obj;
        Object obj2;
        int iB = (intRect.b() / 2) + intRect.a;
        int i = intRect.b;
        IntOffsetKt.a(iB, (intRect.a() / 2) + i);
        int i2 = IntOffset.c;
        int i3 = (int) (j >> 32);
        List listH = CollectionsKt.H(null, null, null);
        ArrayList arrayList = new ArrayList(listH.size());
        int size = listH.size();
        for (int i4 = 0; i4 < size; i4++) {
            arrayList.add(Integer.valueOf(((MenuPosition.Horizontal) listH.get(i4)).a(intRect, j, (int) (j2 >> 32), layoutDirection)));
        }
        int size2 = arrayList.size();
        int i5 = 0;
        while (true) {
            if (i5 >= size2) {
                obj = null;
                break;
            }
            obj = arrayList.get(i5);
            int iIntValue = ((Number) obj).intValue();
            if (iIntValue >= 0 && iIntValue + ((int) (j2 >> 32)) <= i3) {
                break;
            }
            i5++;
        }
        Integer num = (Integer) obj;
        int iIntValue2 = num != null ? num.intValue() : ((Number) CollectionsKt.E(arrayList)).intValue();
        IntOffsetKt.a((intRect.b() / 2) + intRect.a, (intRect.a() / 2) + i);
        long j3 = 4294967295L;
        int i6 = (int) (j & 4294967295L);
        List listH2 = CollectionsKt.H(null, null, null, null);
        ArrayList arrayList2 = new ArrayList(listH2.size());
        int size3 = listH2.size();
        int i7 = 0;
        while (i7 < size3) {
            long j4 = j3;
            arrayList2.add(Integer.valueOf(((MenuPosition.Vertical) listH2.get(i7)).a(intRect, j, (int) (j2 & j4))));
            i7++;
            j3 = j4;
        }
        long j5 = j3;
        int size4 = arrayList2.size();
        int i8 = 0;
        while (true) {
            if (i8 >= size4) {
                obj2 = null;
                break;
            }
            obj2 = arrayList2.get(i8);
            int iIntValue3 = ((Number) obj2).intValue();
            if (iIntValue3 >= 0 && iIntValue3 + ((int) (j2 & j5)) <= i6 + 0) {
                break;
            }
            i8++;
        }
        Integer num2 = (Integer) obj2;
        IntRectKt.a(IntOffsetKt.a(iIntValue2, num2 != null ? num2.intValue() : ((Number) CollectionsKt.E(arrayList2)).intValue()), j2);
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DropdownMenuPositionProvider)) {
            return false;
        }
        int i = DpOffset.c;
        return 0 == 0 && Intrinsics.a(null, null) && Intrinsics.a(null, null);
    }

    public final int hashCode() {
        int i = DpOffset.c;
        Long.hashCode(0L);
        throw null;
    }

    public final String toString() {
        return "DropdownMenuPositionProvider(contentOffset=" + ((Object) DpOffset.c(0L)) + ", density=" + ((Object) null) + ", verticalMargin=0, onPositionCalculated=" + ((Object) null) + ')';
    }
}
