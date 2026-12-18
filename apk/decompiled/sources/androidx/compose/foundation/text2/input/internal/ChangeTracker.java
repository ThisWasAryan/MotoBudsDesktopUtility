package androidx.compose.foundation.text2.input.internal;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.foundation.text2.input.TextFieldBuffer;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.text.TextRangeKt;
import defpackage.j;
import defpackage.l;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/text2/input/internal/ChangeTracker;", "Landroidx/compose/foundation/text2/input/TextFieldBuffer$ChangeList;", "Change", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class ChangeTracker implements TextFieldBuffer.ChangeList {
    public MutableVector a = new MutableVector(new Change[16]);
    public MutableVector b = new MutableVector(new Change[16]);

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/foundation/text2/input/internal/ChangeTracker$Change;", "", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    public static final /* data */ class Change {
        public int a;
        public int b;
        public int c;
        public int d;

        public Change(int i, int i2, int i3, int i4) {
            this.a = i;
            this.b = i2;
            this.c = i3;
            this.d = i4;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Change)) {
                return false;
            }
            Change change = (Change) obj;
            return this.a == change.a && this.b == change.b && this.c == change.c && this.d == change.d;
        }

        public final int hashCode() {
            return Integer.hashCode(this.d) + l.a(this.c, l.a(this.b, Integer.hashCode(this.a) * 31, 31), 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("Change(preStart=");
            sb.append(this.a);
            sb.append(", preEnd=");
            sb.append(this.b);
            sb.append(", originalStart=");
            sb.append(this.c);
            sb.append(", originalEnd=");
            return l.n(sb, this.d, ')');
        }
    }

    public ChangeTracker(ChangeTracker changeTracker) {
        MutableVector mutableVector;
        int i;
        if (changeTracker == null || (mutableVector = changeTracker.a) == null || (i = mutableVector.h) <= 0) {
            return;
        }
        Object[] objArr = mutableVector.f;
        int i2 = 0;
        do {
            Change change = (Change) objArr[i2];
            this.a.c(new Change(change.a, change.b, change.c, change.d));
            i2++;
        } while (i2 < i);
    }

    @Override // androidx.compose.foundation.text2.input.TextFieldBuffer.ChangeList
    public final int a() {
        return this.a.h;
    }

    @Override // androidx.compose.foundation.text2.input.TextFieldBuffer.ChangeList
    public final long b(int i) {
        Change change = (Change) this.a.f[i];
        return TextRangeKt.a(change.c, change.d);
    }

    @Override // androidx.compose.foundation.text2.input.TextFieldBuffer.ChangeList
    public final long c(int i) {
        Change change = (Change) this.a.f[i];
        return TextRangeKt.a(change.a, change.b);
    }

    public final void d(Change change, int i, int i2, int i3) {
        int i4;
        if (this.b.m()) {
            i4 = 0;
        } else {
            MutableVector mutableVector = this.b;
            if (mutableVector.m()) {
                j.z("MutableVector is empty.");
                return;
            } else {
                Change change2 = (Change) mutableVector.f[mutableVector.h - 1];
                i4 = change2.b - change2.d;
            }
        }
        if (change == null) {
            int i5 = i - i4;
            change = new Change(i, i2 + i3, i5, (i2 - i) + i5);
        } else {
            if (change.a > i) {
                change.a = i;
                change.c = i;
            }
            int i6 = change.b;
            if (i2 > i6) {
                int i7 = i6 - change.d;
                change.b = i2;
                change.d = i2 - i7;
            }
            change.b += i3;
        }
        this.b.c(change);
    }

    public final void e() {
        this.a.h();
    }

    public final void f(int i, int i2, int i3) {
        int i4;
        if (i == i2 && i3 == 0) {
            return;
        }
        int iMin = Math.min(i, i2);
        int iMax = Math.max(i, i2);
        int i5 = i3 - (iMax - iMin);
        int i6 = 0;
        Change change = null;
        boolean z = false;
        while (true) {
            MutableVector mutableVector = this.a;
            if (i6 >= mutableVector.h) {
                break;
            }
            Change change2 = (Change) mutableVector.f[i6];
            int i7 = change2.a;
            if ((iMin > i7 || i7 > iMax) && (iMin > (i4 = change2.b) || i4 > iMax)) {
                if (i7 > iMax && !z) {
                    d(change, iMin, iMax, i5);
                    z = true;
                }
                if (z) {
                    change2.a += i5;
                    change2.b += i5;
                }
                this.b.c(change2);
            } else if (change == null) {
                change = change2;
            } else {
                change.b = change2.b;
                change.d = change2.d;
            }
            i6++;
        }
        if (!z) {
            d(change, iMin, iMax, i5);
        }
        MutableVector mutableVector2 = this.a;
        this.a = this.b;
        this.b = mutableVector2;
        mutableVector2.h();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ChangeList(changes=[");
        MutableVector mutableVector = this.a;
        int i = mutableVector.h;
        if (i > 0) {
            Object[] objArr = mutableVector.f;
            int i2 = 0;
            do {
                Change change = (Change) objArr[i2];
                sb.append("(" + change.c + ',' + change.d + ")->(" + change.a + ',' + change.b + ')');
                if (i2 < this.a.h - 1) {
                    sb.append(", ");
                }
                i2++;
            } while (i2 < i);
        }
        sb.append("])");
        return sb.toString();
    }
}
