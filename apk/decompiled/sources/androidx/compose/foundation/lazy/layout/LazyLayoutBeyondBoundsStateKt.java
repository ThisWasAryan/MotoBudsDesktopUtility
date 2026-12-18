package androidx.compose.foundation.lazy.layout;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.collection.MutableVector;
import defpackage.j;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"foundation_release"}, k = 2, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class LazyLayoutBeyondBoundsStateKt {
    public static final List a(LazyLayoutItemProvider lazyLayoutItemProvider, LazyLayoutPinnedItemList lazyLayoutPinnedItemList, LazyLayoutBeyondBoundsInfo lazyLayoutBeyondBoundsInfo) {
        IntRange intRange;
        MutableVector mutableVector = lazyLayoutBeyondBoundsInfo.a;
        if (!mutableVector.n() && lazyLayoutPinnedItemList.f.isEmpty()) {
            return EmptyList.f;
        }
        ArrayList arrayList = new ArrayList();
        if (!mutableVector.n()) {
            intRange = IntRange.i;
        } else {
            if (mutableVector.m()) {
                j.z("MutableVector is empty.");
                return null;
            }
            Object[] objArr = mutableVector.f;
            int i = ((LazyLayoutBeyondBoundsInfo.Interval) objArr[0]).a;
            int i2 = mutableVector.h;
            if (i2 > 0) {
                int i3 = 0;
                do {
                    int i4 = ((LazyLayoutBeyondBoundsInfo.Interval) objArr[i3]).a;
                    if (i4 < i) {
                        i = i4;
                    }
                    i3++;
                } while (i3 < i2);
            }
            if (i < 0) {
                j.x("negative minIndex");
                return null;
            }
            if (mutableVector.m()) {
                j.z("MutableVector is empty.");
                return null;
            }
            Object[] objArr2 = mutableVector.f;
            int i5 = ((LazyLayoutBeyondBoundsInfo.Interval) objArr2[0]).b;
            int i6 = mutableVector.h;
            if (i6 > 0) {
                int i7 = 0;
                do {
                    int i8 = ((LazyLayoutBeyondBoundsInfo.Interval) objArr2[i7]).b;
                    if (i8 > i5) {
                        i5 = i8;
                    }
                    i7++;
                } while (i7 < i6);
            }
            intRange = new IntRange(i, Math.min(i5, lazyLayoutItemProvider.b() - 1), 1);
        }
        int size = lazyLayoutPinnedItemList.f.size();
        for (int i9 = 0; i9 < size; i9++) {
            LazyLayoutPinnedItemList.PinnedItem pinnedItem = (LazyLayoutPinnedItemList.PinnedItem) lazyLayoutPinnedItemList.get(i9);
            int iA = LazyLayoutItemProviderKt.a(pinnedItem.getIndex(), lazyLayoutItemProvider, pinnedItem.getKey());
            int i10 = intRange.f;
            if ((iA > intRange.g || i10 > iA) && iA >= 0 && iA < lazyLayoutItemProvider.b()) {
                arrayList.add(Integer.valueOf(iA));
            }
        }
        int i11 = intRange.f;
        int i12 = intRange.g;
        if (i11 <= i12) {
            while (true) {
                arrayList.add(Integer.valueOf(i11));
                if (i11 == i12) {
                    break;
                }
                i11++;
            }
        }
        return arrayList;
    }
}
