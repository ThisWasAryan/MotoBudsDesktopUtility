package com.tbuonomo.viewpagerdotsindicator;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntProgressionIterator;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b'\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/tbuonomo/viewpagerdotsindicator/OnPageChangeListenerHelper;", "", "viewpagerdotsindicator_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public abstract class OnPageChangeListenerHelper {
    public int a = -1;
    public int b = -1;

    public abstract int a();

    public final void b(int i, float f) {
        float f2 = i + f;
        float fA = a() - 1;
        if (f2 == fA) {
            f2 = fA - 1.0E-4f;
        }
        int i2 = (int) f2;
        int i3 = i2 + 1;
        if (i3 > fA || i2 < 0) {
            return;
        }
        c(f2 % 1.0f, i2, i3);
        int i4 = this.a;
        if (i4 != -1) {
            if (i2 > i4) {
                IntProgressionIterator it = RangesKt.i(i4, i2).iterator();
                while (it.h) {
                    d(it.nextInt());
                }
            }
            int i5 = this.b;
            if (i3 < i5) {
                d(i5);
                IntProgressionIterator it2 = new IntRange(i2 + 2, this.b, 1).iterator();
                while (it2.h) {
                    d(it2.nextInt());
                }
            }
        }
        this.a = i2;
        this.b = i3;
    }

    public abstract void c(float f, int i, int i2);

    public abstract void d(int i);
}
