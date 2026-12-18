package androidx.compose.foundation.lazy.layout;

import androidx.collection.MutableObjectIntMap;
import androidx.collection.ObjectIntMapKt;
import androidx.compose.foundation.ExperimentalFoundationApi;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.runtime.internal.StabilityInferred;
import defpackage.j;
import defpackage.yb;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/foundation/lazy/layout/NearestRangeKeyIndexMap;", "Landroidx/compose/foundation/lazy/layout/LazyLayoutKeyIndexMap;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@ExperimentalFoundationApi
@SourceDebugExtension
public final class NearestRangeKeyIndexMap implements LazyLayoutKeyIndexMap {
    public final MutableObjectIntMap a;
    public final Object[] b;
    public final int c;

    public NearestRangeKeyIndexMap(IntRange intRange, LazyLayoutIntervalContent lazyLayoutIntervalContent) {
        MutableIntervalList b = lazyLayoutIntervalContent.getA();
        final int i = intRange.f;
        if (i < 0) {
            j.m("negative nearestRange.first");
            throw null;
        }
        final int iMin = Math.min(intRange.g, b.b - 1);
        if (iMin < i) {
            MutableObjectIntMap mutableObjectIntMap = ObjectIntMapKt.a;
            mutableObjectIntMap.getClass();
            this.a = mutableObjectIntMap;
            this.b = new Object[0];
            this.c = 0;
            return;
        }
        int i2 = (iMin - i) + 1;
        this.b = new Object[i2];
        this.c = i;
        final MutableObjectIntMap mutableObjectIntMap2 = new MutableObjectIntMap(i2);
        Function1<IntervalList.Interval<? extends LazyLayoutIntervalContent.Interval>, Unit> function1 = new Function1<IntervalList.Interval<? extends LazyLayoutIntervalContent.Interval>, Unit>() { // from class: androidx.compose.foundation.lazy.layout.NearestRangeKeyIndexMap$2$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX WARN: Code duplicated, block: B:7:0x002b  */
            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj) {
                Object defaultLazyKey;
                IntervalList.Interval interval = (IntervalList.Interval) obj;
                Function1 a = interval.c.getA();
                int i3 = interval.a;
                int iMax = Math.max(i, i3);
                int iMin2 = Math.min(iMin, (interval.b + i3) - 1);
                if (iMax <= iMin2) {
                    while (true) {
                        if (a == null) {
                            defaultLazyKey = new DefaultLazyKey(iMax);
                        } else {
                            defaultLazyKey = a.i(Integer.valueOf(iMax - i3));
                            if (defaultLazyKey == null) {
                                defaultLazyKey = new DefaultLazyKey(iMax);
                            }
                        }
                        MutableObjectIntMap mutableObjectIntMap3 = mutableObjectIntMap2;
                        int iC = mutableObjectIntMap3.c(defaultLazyKey);
                        if (iC < 0) {
                            iC = ~iC;
                        }
                        mutableObjectIntMap3.b[iC] = defaultLazyKey;
                        mutableObjectIntMap3.c[iC] = iMax;
                        NearestRangeKeyIndexMap nearestRangeKeyIndexMap = this;
                        nearestRangeKeyIndexMap.b[iMax - nearestRangeKeyIndexMap.c] = defaultLazyKey;
                        if (iMax == iMin2) {
                            break;
                        }
                        iMax++;
                    }
                }
                return Unit.a;
            }
        };
        MutableVector mutableVector = b.a;
        b.b(i);
        b.b(iMin);
        if (iMin < i) {
            yb.m("toIndex (", iMin, ") should be not smaller than fromIndex (", i, 41);
            throw null;
        }
        int iA = IntervalListKt.a(i, mutableVector);
        int i3 = ((IntervalList.Interval) mutableVector.f[iA]).a;
        while (i3 <= iMin) {
            IntervalList.Interval interval = (IntervalList.Interval) mutableVector.f[iA];
            function1.i(interval);
            i3 += interval.b;
            iA++;
        }
        this.a = mutableObjectIntMap2;
    }

    public final Object a(int i) {
        int i2 = i - this.c;
        if (i2 < 0) {
            return null;
        }
        Object[] objArr = this.b;
        objArr.getClass();
        if (i2 <= objArr.length - 1) {
            return objArr[i2];
        }
        return null;
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutKeyIndexMap
    public final int c(Object obj) {
        MutableObjectIntMap mutableObjectIntMap = this.a;
        int iA = mutableObjectIntMap.a(obj);
        if (iA >= 0) {
            return mutableObjectIntMap.c[iA];
        }
        return -1;
    }
}
