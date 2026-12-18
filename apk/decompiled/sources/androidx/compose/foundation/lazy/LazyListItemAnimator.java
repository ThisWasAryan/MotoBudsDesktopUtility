package androidx.compose.foundation.lazy;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.foundation.lazy.layout.LazyLayoutAnimation;
import androidx.compose.foundation.lazy.layout.LazyLayoutAnimationSpecsNode;
import androidx.compose.foundation.lazy.layout.LazyLayoutKeyIndexMap;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntOffsetKt;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.internal.ContextScope;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/lazy/LazyListItemAnimator;", "", "ItemInfo", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class LazyListItemAnimator {
    public LazyLayoutKeyIndexMap b;
    public int c;
    public final LinkedHashMap a = new LinkedHashMap();
    public final LinkedHashSet d = new LinkedHashSet();
    public final ArrayList e = new ArrayList();
    public final ArrayList f = new ArrayList();
    public final ArrayList g = new ArrayList();
    public final ArrayList h = new ArrayList();

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/foundation/lazy/LazyListItemAnimator$ItemInfo;", "", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    public static final class ItemInfo {
        public LazyLayoutAnimation[] a;

        public final void a(LazyListMeasuredItem lazyListMeasuredItem, CoroutineScope coroutineScope) {
            LazyLayoutAnimation[] lazyLayoutAnimationArr;
            List list = lazyListMeasuredItem.b;
            int size = list.size();
            int length = this.a.length;
            while (true) {
                lazyLayoutAnimationArr = this.a;
                if (size >= length) {
                    break;
                }
                LazyLayoutAnimation lazyLayoutAnimation = lazyLayoutAnimationArr[size];
                if (lazyLayoutAnimation != null) {
                    lazyLayoutAnimation.f();
                }
                size++;
            }
            if (lazyLayoutAnimationArr.length != list.size()) {
                this.a = (LazyLayoutAnimation[]) Arrays.copyOf(this.a, list.size());
            }
            int size2 = list.size();
            for (int i = 0; i < size2; i++) {
                Object v = ((Placeable) list.get(i)).getV();
                LazyLayoutAnimationSpecsNode lazyLayoutAnimationSpecsNode = v instanceof LazyLayoutAnimationSpecsNode ? (LazyLayoutAnimationSpecsNode) v : null;
                LazyLayoutAnimation[] lazyLayoutAnimationArr2 = this.a;
                if (lazyLayoutAnimationSpecsNode == null) {
                    LazyLayoutAnimation lazyLayoutAnimation2 = lazyLayoutAnimationArr2[i];
                    if (lazyLayoutAnimation2 != null) {
                        lazyLayoutAnimation2.f();
                    }
                    this.a[i] = null;
                } else if (lazyLayoutAnimationArr2[i] == null) {
                    this.a[i] = new LazyLayoutAnimation(coroutineScope);
                }
            }
        }
    }

    public static void a(LazyListMeasuredItem lazyListMeasuredItem, int i, ItemInfo itemInfo) {
        int i2 = 0;
        long jC = lazyListMeasuredItem.c(0);
        long jA = lazyListMeasuredItem.c ? IntOffset.a(0, i, 1, jC) : IntOffset.a(i, 0, 2, jC);
        LazyLayoutAnimation[] lazyLayoutAnimationArr = itemInfo.a;
        int length = lazyLayoutAnimationArr.length;
        int i3 = 0;
        while (i2 < length) {
            LazyLayoutAnimation lazyLayoutAnimation = lazyLayoutAnimationArr[i2];
            int i4 = i3 + 1;
            if (lazyLayoutAnimation != null) {
                long jC2 = lazyListMeasuredItem.c(i3);
                int i5 = IntOffset.c;
                long jA2 = IntOffsetKt.a(((int) (jC2 >> 32)) - ((int) (jC >> 32)), ((int) (jC2 & 4294967295L)) - ((int) (jC & 4294967295L)));
                lazyLayoutAnimation.d = IntOffsetKt.a(((int) (jA >> 32)) + ((int) (jA2 >> 32)), ((int) (jA & 4294967295L)) + ((int) (jA2 & 4294967295L)));
            }
            i2++;
            i3 = i4;
        }
    }

    public final void b(int i, int i2, int i3, ArrayList arrayList, LazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$1 lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$1, boolean z, boolean z2, boolean z3, ContextScope contextScope) {
        LinkedHashMap linkedHashMap;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        ArrayList arrayList5;
        int i4;
        Iterator it;
        int i5;
        char c;
        long j;
        ArrayList arrayList6 = arrayList;
        LazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$1 lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$2 = lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$1;
        final LazyLayoutKeyIndexMap lazyLayoutKeyIndexMap = this.b;
        final LazyLayoutKeyIndexMap lazyLayoutKeyIndexMapA = lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$2.a.a();
        this.b = lazyLayoutKeyIndexMapA;
        int size = arrayList6.size();
        int i6 = 0;
        loop0: while (true) {
            linkedHashMap = this.a;
            if (i6 >= size) {
                if (!linkedHashMap.isEmpty()) {
                    break;
                }
                linkedHashMap.clear();
                this.b = LazyLayoutKeyIndexMap.Empty.a;
                this.c = -1;
                return;
            }
            LazyListMeasuredItem lazyListMeasuredItem = (LazyListMeasuredItem) arrayList6.get(i6);
            int size2 = lazyListMeasuredItem.b.size();
            int i7 = 0;
            while (i7 < size2) {
                Object v = ((Placeable) lazyListMeasuredItem.b.get(i7)).getV();
                int i8 = size;
                if ((v instanceof LazyLayoutAnimationSpecsNode ? (LazyLayoutAnimationSpecsNode) v : null) != null) {
                    break loop0;
                }
                i7++;
                size = i8;
            }
            i6++;
        }
        int i9 = this.c;
        LazyListMeasuredItem lazyListMeasuredItem2 = (LazyListMeasuredItem) CollectionsKt.y(arrayList6);
        this.c = lazyListMeasuredItem2 != null ? lazyListMeasuredItem2.a : 0;
        int i10 = z ? i3 : i2;
        long jA = z ? IntOffsetKt.a(0, i) : IntOffsetKt.a(i, 0);
        boolean z4 = z2 || !z3;
        Set setKeySet = linkedHashMap.keySet();
        LinkedHashSet linkedHashSet = this.d;
        linkedHashSet.addAll(setKeySet);
        int size3 = arrayList6.size();
        boolean z5 = z4;
        int i11 = i10;
        int i12 = 0;
        while (true) {
            arrayList2 = this.f;
            long j2 = jA;
            arrayList3 = this.e;
            if (i12 >= size3) {
                break;
            }
            LazyListMeasuredItem lazyListMeasuredItem3 = (LazyListMeasuredItem) arrayList6.get(i12);
            int i13 = i12;
            Object obj = lazyListMeasuredItem3.l;
            int i14 = size3;
            List list = lazyListMeasuredItem3.b;
            linkedHashSet.remove(obj);
            LinkedHashSet linkedHashSet2 = linkedHashSet;
            int size4 = list.size();
            int i15 = 0;
            while (true) {
                if (i15 >= size4) {
                    i5 = i9;
                    linkedHashMap.remove(obj);
                    break;
                }
                int i16 = i15;
                Object v2 = ((Placeable) list.get(i15)).getV();
                int i17 = size4;
                if ((v2 instanceof LazyLayoutAnimationSpecsNode ? (LazyLayoutAnimationSpecsNode) v2 : null) != null) {
                    ItemInfo itemInfo = (ItemInfo) linkedHashMap.get(obj);
                    char c2 = ' ';
                    if (itemInfo == null) {
                        ItemInfo itemInfo2 = new ItemInfo();
                        itemInfo2.a = LazyListItemAnimatorKt.a;
                        itemInfo2.a(lazyListMeasuredItem3, contextScope);
                        linkedHashMap.put(obj, itemInfo2);
                        int iC = lazyLayoutKeyIndexMap != null ? lazyLayoutKeyIndexMap.c(obj) : -1;
                        if (lazyListMeasuredItem3.a == iC || iC == -1) {
                            long jC = lazyListMeasuredItem3.c(0);
                            if (lazyListMeasuredItem3.c) {
                                int i18 = IntOffset.c;
                                j = jC & 4294967295L;
                            } else {
                                int i19 = IntOffset.c;
                                j = jC >> 32;
                            }
                            a(lazyListMeasuredItem3, (int) j, itemInfo2);
                            if (iC == -1 && lazyLayoutKeyIndexMap != null) {
                                for (LazyLayoutAnimation lazyLayoutAnimation : itemInfo2.a) {
                                    if (lazyLayoutAnimation != null) {
                                        ((Boolean) lazyLayoutAnimation.c.getF()).getClass();
                                    }
                                }
                            }
                        } else if (iC < i9) {
                            arrayList3.add(lazyListMeasuredItem3);
                        } else {
                            arrayList2.add(lazyListMeasuredItem3);
                        }
                    } else if (z5) {
                        itemInfo.a(lazyListMeasuredItem3, contextScope);
                        LazyLayoutAnimation[] lazyLayoutAnimationArr = itemInfo.a;
                        int length = lazyLayoutAnimationArr.length;
                        int i20 = 0;
                        while (i20 < length) {
                            LazyLayoutAnimation lazyLayoutAnimation2 = lazyLayoutAnimationArr[i20];
                            int i21 = i9;
                            int i22 = i20;
                            if (lazyLayoutAnimation2 != null) {
                                c = c2;
                                if (!IntOffset.b(lazyLayoutAnimation2.d, LazyLayoutAnimation.k)) {
                                    long j3 = lazyLayoutAnimation2.d;
                                    lazyLayoutAnimation2.d = IntOffsetKt.a(((int) (j3 >> c)) + ((int) (j2 >> c)), ((int) (j3 & 4294967295L)) + ((int) (j2 & 4294967295L)));
                                }
                            } else {
                                c = c2;
                            }
                            i20 = i22 + 1;
                            i9 = i21;
                            c2 = c;
                        }
                        i5 = i9;
                        c(lazyListMeasuredItem3);
                        break;
                    }
                    i5 = i9;
                    break;
                }
                i15 = i16 + 1;
                size4 = i17;
            }
            i12 = i13 + 1;
            arrayList6 = arrayList;
            jA = j2;
            size3 = i14;
            linkedHashSet = linkedHashSet2;
            i9 = i5;
        }
        LinkedHashSet linkedHashSet3 = linkedHashSet;
        if (z5 && lazyLayoutKeyIndexMap != null) {
            if (arrayList3.size() > 1) {
                CollectionsKt.Z(arrayList3, new Comparator() { // from class: androidx.compose.foundation.lazy.LazyListItemAnimator$onMeasured$$inlined$sortByDescending$1
                    @Override // java.util.Comparator
                    public final int compare(Object obj2, Object obj3) {
                        Object obj4 = ((LazyListMeasuredItem) obj3).l;
                        LazyLayoutKeyIndexMap lazyLayoutKeyIndexMap2 = lazyLayoutKeyIndexMap;
                        return ComparisonsKt.a(Integer.valueOf(lazyLayoutKeyIndexMap2.c(obj4)), Integer.valueOf(lazyLayoutKeyIndexMap2.c(((LazyListMeasuredItem) obj2).l)));
                    }
                });
            }
            int size5 = arrayList3.size();
            int i23 = 0;
            for (int i24 = 0; i24 < size5; i24++) {
                LazyListMeasuredItem lazyListMeasuredItem4 = (LazyListMeasuredItem) arrayList3.get(i24);
                i23 += lazyListMeasuredItem4.q;
                a(lazyListMeasuredItem4, 0 - i23, (ItemInfo) MapsKt.c(lazyListMeasuredItem4.l, linkedHashMap));
                c(lazyListMeasuredItem4);
            }
            if (arrayList2.size() > 1) {
                CollectionsKt.Z(arrayList2, new Comparator() { // from class: androidx.compose.foundation.lazy.LazyListItemAnimator$onMeasured$$inlined$sortBy$1
                    @Override // java.util.Comparator
                    public final int compare(Object obj2, Object obj3) {
                        Object obj4 = ((LazyListMeasuredItem) obj2).l;
                        LazyLayoutKeyIndexMap lazyLayoutKeyIndexMap2 = lazyLayoutKeyIndexMap;
                        return ComparisonsKt.a(Integer.valueOf(lazyLayoutKeyIndexMap2.c(obj4)), Integer.valueOf(lazyLayoutKeyIndexMap2.c(((LazyListMeasuredItem) obj3).l)));
                    }
                });
            }
            int size6 = arrayList2.size();
            int i25 = 0;
            for (int i26 = 0; i26 < size6; i26++) {
                LazyListMeasuredItem lazyListMeasuredItem5 = (LazyListMeasuredItem) arrayList2.get(i26);
                int i27 = i11 + i25;
                i25 += lazyListMeasuredItem5.q;
                a(lazyListMeasuredItem5, i27, (ItemInfo) MapsKt.c(lazyListMeasuredItem5.l, linkedHashMap));
                c(lazyListMeasuredItem5);
            }
        }
        Iterator it2 = linkedHashSet3.iterator();
        while (true) {
            boolean zHasNext = it2.hasNext();
            arrayList4 = this.h;
            arrayList5 = this.g;
            if (!zHasNext) {
                break;
            }
            Object next = it2.next();
            int iC2 = lazyLayoutKeyIndexMapA.c(next);
            if (iC2 == -1) {
                linkedHashMap.remove(next);
                it = it2;
            } else {
                LazyListMeasuredItem lazyListMeasuredItemB = lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$2.b(iC2);
                lazyListMeasuredItemB.s = true;
                LazyLayoutAnimation[] lazyLayoutAnimationArr2 = ((ItemInfo) MapsKt.c(next, linkedHashMap)).a;
                it = it2;
                int length2 = lazyLayoutAnimationArr2.length;
                int i28 = 0;
                while (true) {
                    if (i28 < length2) {
                        LazyLayoutAnimation lazyLayoutAnimation3 = lazyLayoutAnimationArr2[i28];
                        int i29 = length2;
                        if (lazyLayoutAnimation3 != null && lazyLayoutAnimation3.b()) {
                        }
                        i28++;
                        length2 = i29;
                    } else if (lazyLayoutKeyIndexMap != null && iC2 == lazyLayoutKeyIndexMap.c(next)) {
                        linkedHashMap.remove(next);
                    }
                    if (iC2 < this.c) {
                        arrayList5.add(lazyListMeasuredItemB);
                    } else {
                        arrayList4.add(lazyListMeasuredItemB);
                    }
                }
            }
            lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$2 = lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$1;
            it2 = it;
        }
        if (arrayList5.size() > 1) {
            CollectionsKt.Z(arrayList5, new Comparator() { // from class: androidx.compose.foundation.lazy.LazyListItemAnimator$onMeasured$$inlined$sortByDescending$2
                @Override // java.util.Comparator
                public final int compare(Object obj2, Object obj3) {
                    Object obj4 = ((LazyListMeasuredItem) obj3).l;
                    LazyLayoutKeyIndexMap lazyLayoutKeyIndexMap2 = lazyLayoutKeyIndexMapA;
                    return ComparisonsKt.a(Integer.valueOf(lazyLayoutKeyIndexMap2.c(obj4)), Integer.valueOf(lazyLayoutKeyIndexMap2.c(((LazyListMeasuredItem) obj2).l)));
                }
            });
        }
        int size7 = arrayList5.size();
        int i30 = 0;
        for (int i31 = 0; i31 < size7; i31++) {
            LazyListMeasuredItem lazyListMeasuredItem6 = (LazyListMeasuredItem) arrayList5.get(i31);
            i30 += lazyListMeasuredItem6.q;
            lazyListMeasuredItem6.e(z2 ? ((LazyListMeasuredItem) CollectionsKt.w(arrayList)).o - i30 : 0 - i30, i2, i3);
            if (z5) {
                c(lazyListMeasuredItem6);
            }
        }
        if (arrayList4.size() > 1) {
            CollectionsKt.Z(arrayList4, new Comparator() { // from class: androidx.compose.foundation.lazy.LazyListItemAnimator$onMeasured$$inlined$sortBy$2
                @Override // java.util.Comparator
                public final int compare(Object obj2, Object obj3) {
                    Object obj4 = ((LazyListMeasuredItem) obj2).l;
                    LazyLayoutKeyIndexMap lazyLayoutKeyIndexMap2 = lazyLayoutKeyIndexMapA;
                    return ComparisonsKt.a(Integer.valueOf(lazyLayoutKeyIndexMap2.c(obj4)), Integer.valueOf(lazyLayoutKeyIndexMap2.c(((LazyListMeasuredItem) obj3).l)));
                }
            });
        }
        int size8 = arrayList4.size();
        int i32 = 0;
        for (int i33 = 0; i33 < size8; i33++) {
            LazyListMeasuredItem lazyListMeasuredItem7 = (LazyListMeasuredItem) arrayList4.get(i33);
            if (z2) {
                LazyListMeasuredItem lazyListMeasuredItem8 = (LazyListMeasuredItem) CollectionsKt.E(arrayList);
                i4 = lazyListMeasuredItem8.o + lazyListMeasuredItem8.q + i32;
            } else {
                i4 = i11 + i32;
            }
            i32 += lazyListMeasuredItem7.q;
            lazyListMeasuredItem7.e(i4, i2, i3);
            if (z5) {
                c(lazyListMeasuredItem7);
            }
        }
        arrayList5.getClass();
        Collections.reverse(arrayList5);
        arrayList.addAll(0, arrayList5);
        arrayList.addAll(arrayList4);
        arrayList3.clear();
        arrayList2.clear();
        arrayList5.clear();
        arrayList4.clear();
        linkedHashSet3.clear();
    }

    public final void c(LazyListMeasuredItem lazyListMeasuredItem) {
        LazyLayoutAnimation[] lazyLayoutAnimationArr = ((ItemInfo) MapsKt.c(lazyListMeasuredItem.l, this.a)).a;
        int length = lazyLayoutAnimationArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            LazyLayoutAnimation lazyLayoutAnimation = lazyLayoutAnimationArr[i];
            int i3 = i2 + 1;
            if (lazyLayoutAnimation != null) {
                long jC = lazyListMeasuredItem.c(i2);
                long j = lazyLayoutAnimation.d;
                if (!IntOffset.b(j, LazyLayoutAnimation.k) && !IntOffset.b(j, jC)) {
                    IntOffsetKt.a(((int) (jC >> 32)) - ((int) (j >> 32)), ((int) (jC & 4294967295L)) - ((int) (j & 4294967295L)));
                }
                lazyLayoutAnimation.d = jC;
            }
            i++;
            i2 = i3;
        }
    }
}
