package androidx.compose.runtime;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import defpackage.j;
import defpackage.l;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/runtime/SlotReader;", "", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class SlotReader {
    public final SlotTable a;
    public final int[] b;
    public final int c;
    public final Object[] d;
    public final int e;
    public boolean f;
    public int g;
    public int h;
    public int i;
    public int j;
    public int k;
    public int l;

    public SlotReader(SlotTable slotTable) {
        this.a = slotTable;
        this.b = slotTable.f;
        int i = slotTable.g;
        this.c = i;
        this.d = slotTable.h;
        this.e = slotTable.i;
        this.h = i;
        this.i = -1;
    }

    public final Anchor a(int i) {
        ArrayList arrayList = this.a.m;
        int iJ = SlotTableKt.j(arrayList, i, this.c);
        if (iJ >= 0) {
            return (Anchor) arrayList.get(iJ);
        }
        Anchor anchor = new Anchor(i);
        arrayList.add(-(iJ + 1), anchor);
        return anchor;
    }

    public final Object b(int[] iArr, int i) {
        int length;
        if (!SlotTableKt.b(iArr, i)) {
            return Composer.Companion.a;
        }
        int i2 = i * 5;
        if (i2 >= iArr.length) {
            length = iArr.length;
        } else {
            int i3 = iArr[i2 + 4];
            int i4 = 1;
            switch (iArr[i2 + 1] >> 29) {
                case 0:
                    i4 = 0;
                    break;
                case 1:
                case 2:
                case 4:
                    break;
                case 3:
                case 5:
                case 6:
                    i4 = 2;
                    break;
                default:
                    i4 = 3;
                    break;
            }
            length = i4 + i3;
        }
        return this.d[length];
    }

    public final void c() {
        this.f = true;
        SlotTable slotTable = this.a;
        int i = slotTable.j;
        if (i > 0) {
            slotTable.j = i - 1;
        } else {
            ComposerKt.c("Unexpected reader close()");
            throw null;
        }
    }

    public final void d() {
        if (this.j == 0) {
            if (this.g != this.h) {
                ComposerKt.c("endGroup() not called at the end of a group");
                throw null;
            }
            int i = (this.i * 5) + 2;
            int[] iArr = this.b;
            int i2 = iArr[i];
            this.i = i2;
            this.h = i2 < 0 ? this.c : i2 + iArr[(i2 * 5) + 3];
        }
    }

    public final Object e() {
        int i = this.g;
        if (i < this.h) {
            return b(this.b, i);
        }
        return 0;
    }

    public final int f() {
        int i = this.g;
        if (i >= this.h) {
            return 0;
        }
        return this.b[i * 5];
    }

    public final Object g(int i, int i2) {
        int[] iArr = this.b;
        int iG = SlotTableKt.g(iArr, i);
        int i3 = i + 1;
        int i4 = iG + i2;
        return i4 < (i3 < this.c ? iArr[(i3 * 5) + 4] : this.e) ? this.d[i4] : Composer.Companion.a;
    }

    public final Object h() {
        int i;
        if (this.j > 0 || (i = this.k) >= this.l) {
            return Composer.Companion.a;
        }
        this.k = i + 1;
        return this.d[i];
    }

    public final Object i(int i) {
        int[] iArr = this.b;
        if (!SlotTableKt.d(iArr, i)) {
            return null;
        }
        if (!SlotTableKt.d(iArr, i)) {
            return Composer.Companion.a;
        }
        return this.d[iArr[(i * 5) + 4]];
    }

    public final Object j(int[] iArr, int i) {
        if (!SlotTableKt.c(iArr, i)) {
            return null;
        }
        int i2 = i * 5;
        int i3 = iArr[i2 + 4];
        int i4 = 1;
        switch (iArr[i2 + 1] >> 30) {
            case 0:
                i4 = 0;
                break;
            case 1:
            case 2:
            case 4:
                break;
            case 3:
            case 5:
            case 6:
                i4 = 2;
                break;
            default:
                i4 = 3;
                break;
        }
        return this.d[i4 + i3];
    }

    public final void k(int i) {
        if (this.j != 0) {
            ComposerKt.c("Cannot reposition while in an empty region");
            throw null;
        }
        this.g = i;
        int[] iArr = this.b;
        int i2 = this.c;
        int i3 = i < i2 ? iArr[(i * 5) + 2] : -1;
        this.i = i3;
        if (i3 < 0) {
            this.h = i2;
        } else {
            this.h = iArr[(i3 * 5) + 3] + i3;
        }
        this.k = 0;
        this.l = 0;
    }

    public final int l() {
        if (this.j != 0) {
            ComposerKt.c("Cannot skip while in an empty region");
            throw null;
        }
        int i = this.g;
        int[] iArr = this.b;
        int iF = SlotTableKt.d(iArr, i) ? 1 : SlotTableKt.f(iArr, this.g);
        int i2 = this.g;
        this.g = iArr[(i2 * 5) + 3] + i2;
        return iF;
    }

    public final void m() {
        if (this.j == 0) {
            this.g = this.h;
        } else {
            ComposerKt.c("Cannot skip the enclosing group while in an empty region");
            throw null;
        }
    }

    public final void n() {
        if (this.j <= 0) {
            int i = this.i;
            int i2 = this.g;
            int i3 = i2 * 5;
            int[] iArr = this.b;
            if (iArr[i3 + 2] != i) {
                j.x("Invalid slot table detected");
                return;
            }
            this.i = i2;
            this.h = iArr[i3 + 3] + i2;
            int i4 = i2 + 1;
            this.g = i4;
            this.k = SlotTableKt.g(iArr, i2);
            this.l = i2 >= this.c + (-1) ? this.e : iArr[(i4 * 5) + 4];
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SlotReader(current=");
        sb.append(this.g);
        sb.append(", key=");
        sb.append(f());
        sb.append(", parent=");
        sb.append(this.i);
        sb.append(", end=");
        return l.n(sb, this.h, ')');
    }
}
