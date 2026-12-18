package androidx.compose.foundation.lazy.layout;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.layout.BeyondBoundsLayout;
import androidx.compose.ui.layout.BeyondBoundsLayoutKt;
import androidx.compose.ui.modifier.ModifierLocalProvider;
import androidx.compose.ui.modifier.ProvidableModifierLocal;
import androidx.compose.ui.unit.LayoutDirection;
import defpackage.j;
import defpackage.y5;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00012\u00020\u0002:\u0001\u0003¨\u0006\u0004"}, d2 = {"Landroidx/compose/foundation/lazy/layout/LazyLayoutBeyondBoundsModifierLocal;", "Landroidx/compose/ui/modifier/ModifierLocalProvider;", "Landroidx/compose/ui/layout/BeyondBoundsLayout;", "Companion", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
public final class LazyLayoutBeyondBoundsModifierLocal implements ModifierLocalProvider<BeyondBoundsLayout>, BeyondBoundsLayout {
    public static final LazyLayoutBeyondBoundsModifierLocal$Companion$emptyBeyondBoundsScope$1 k = new LazyLayoutBeyondBoundsModifierLocal$Companion$emptyBeyondBoundsScope$1();
    public final LazyLayoutBeyondBoundsState f;
    public final LazyLayoutBeyondBoundsInfo g;
    public final boolean h;
    public final LayoutDirection i;
    public final Orientation j;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004*\u0001\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Landroidx/compose/foundation/lazy/layout/LazyLayoutBeyondBoundsModifierLocal$Companion;", "", "androidx/compose/foundation/lazy/layout/LazyLayoutBeyondBoundsModifierLocal$Companion$emptyBeyondBoundsScope$1", "emptyBeyondBoundsScope", "Landroidx/compose/foundation/lazy/layout/LazyLayoutBeyondBoundsModifierLocal$Companion$emptyBeyondBoundsScope$1;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    public /* synthetic */ class WhenMappings {
        static {
            int[] iArr = new int[LayoutDirection.values().length];
            try {
                iArr[0] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[1] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public LazyLayoutBeyondBoundsModifierLocal(LazyLayoutBeyondBoundsState lazyLayoutBeyondBoundsState, LazyLayoutBeyondBoundsInfo lazyLayoutBeyondBoundsInfo, boolean z, LayoutDirection layoutDirection, Orientation orientation) {
        this.f = lazyLayoutBeyondBoundsState;
        this.g = lazyLayoutBeyondBoundsInfo;
        this.h = z;
        this.i = layoutDirection;
        this.j = orientation;
    }

    @Override // androidx.compose.ui.layout.BeyondBoundsLayout
    public final Object a(final int i, Function1 function1) {
        LazyLayoutBeyondBoundsState lazyLayoutBeyondBoundsState = this.f;
        if (lazyLayoutBeyondBoundsState.b() <= 0 || !lazyLayoutBeyondBoundsState.d()) {
            return function1.i(k);
        }
        int iA = f(i) ? lazyLayoutBeyondBoundsState.a() : lazyLayoutBeyondBoundsState.e();
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        LazyLayoutBeyondBoundsInfo lazyLayoutBeyondBoundsInfo = this.g;
        lazyLayoutBeyondBoundsInfo.getClass();
        MutableVector mutableVector = lazyLayoutBeyondBoundsInfo.a;
        LazyLayoutBeyondBoundsInfo.Interval interval = new LazyLayoutBeyondBoundsInfo.Interval(iA, iA);
        mutableVector.c(interval);
        objectRef.f = interval;
        Object objI = null;
        while (objI == null && d((LazyLayoutBeyondBoundsInfo.Interval) objectRef.f, i)) {
            LazyLayoutBeyondBoundsInfo.Interval interval2 = (LazyLayoutBeyondBoundsInfo.Interval) objectRef.f;
            int i2 = interval2.a;
            int i3 = interval2.b;
            if (f(i)) {
                i3++;
            } else {
                i2--;
            }
            LazyLayoutBeyondBoundsInfo.Interval interval3 = new LazyLayoutBeyondBoundsInfo.Interval(i2, i3);
            mutableVector.c(interval3);
            mutableVector.o((LazyLayoutBeyondBoundsInfo.Interval) objectRef.f);
            objectRef.f = interval3;
            lazyLayoutBeyondBoundsState.c();
            objI = function1.i(new BeyondBoundsLayout.BeyondBoundsScope() { // from class: androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsModifierLocal$layout$2
                @Override // androidx.compose.ui.layout.BeyondBoundsLayout.BeyondBoundsScope
                public final boolean a() {
                    return this.a.d((LazyLayoutBeyondBoundsInfo.Interval) objectRef.f, i);
                }
            });
        }
        mutableVector.o((LazyLayoutBeyondBoundsInfo.Interval) objectRef.f);
        lazyLayoutBeyondBoundsState.c();
        return objI;
    }

    public final boolean d(LazyLayoutBeyondBoundsInfo.Interval interval, int i) {
        Orientation orientation = this.j;
        if (i != 5 && i != 6) {
            if (i == 3 || i == 4) {
                if (orientation != Orientation.f) {
                }
            } else if (i != 1 && i != 2) {
                j.m("Lazy list does not support beyond bounds layout for the specified direction");
                return false;
            }
            if (f(i) ? interval.a > 0 : interval.b < this.f.b() - 1) {
                return true;
            }
        } else if (orientation != Orientation.g) {
            if (f(i)) {
            }
        }
        return false;
    }

    public final boolean f(int i) {
        if (i == 1) {
            return false;
        }
        if (i != 2) {
            boolean z = this.h;
            if (i != 5) {
                if (i != 6) {
                    LayoutDirection layoutDirection = this.i;
                    if (i == 3) {
                        int iOrdinal = layoutDirection.ordinal();
                        if (iOrdinal != 0) {
                            if (iOrdinal != 1) {
                                y5.d();
                                return false;
                            }
                            if (z) {
                                return false;
                            }
                        }
                    } else {
                        if (i != 4) {
                            j.m("Lazy list does not support beyond bounds layout for the specified direction");
                            return false;
                        }
                        int iOrdinal2 = layoutDirection.ordinal();
                        if (iOrdinal2 != 0) {
                            if (iOrdinal2 != 1) {
                                y5.d();
                                return false;
                            }
                        } else if (z) {
                            return false;
                        }
                    }
                } else if (z) {
                    return false;
                }
            }
            return z;
        }
        return true;
    }

    @Override // androidx.compose.ui.modifier.ModifierLocalProvider
    public final ProvidableModifierLocal getKey() {
        return BeyondBoundsLayoutKt.a;
    }

    @Override // androidx.compose.ui.modifier.ModifierLocalProvider
    public final Object getValue() {
        return this;
    }
}
