package androidx.compose.ui.text.android;

import android.text.Layout;
import android.text.TextUtils;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import defpackage.l;
import java.text.Bidi;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Landroidx/compose/ui/text/android/LayoutHelper;", "", "BidiRun", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class LayoutHelper {
    public final Layout a;
    public final ArrayList b;
    public final ArrayList c;
    public final boolean[] d;
    public char[] e;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/ui/text/android/LayoutHelper$BidiRun;", "", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    public static final /* data */ class BidiRun {
        public final int a;
        public final int b;
        public final boolean c;

        public BidiRun(int i, int i2, boolean z) {
            this.a = i;
            this.b = i2;
            this.c = z;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof BidiRun)) {
                return false;
            }
            BidiRun bidiRun = (BidiRun) obj;
            return this.a == bidiRun.a && this.b == bidiRun.b && this.c == bidiRun.c;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.c) + l.a(this.b, Integer.hashCode(this.a) * 31, 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("BidiRun(start=");
            sb.append(this.a);
            sb.append(", end=");
            sb.append(this.b);
            sb.append(", isRtl=");
            return l.q(sb, this.c, ')');
        }
    }

    public LayoutHelper(Layout layout) {
        this.a = layout;
        ArrayList arrayList = new ArrayList();
        int length = 0;
        do {
            int iY = StringsKt.y(this.a.getText(), '\n', length, 4);
            length = iY < 0 ? this.a.getText().length() : iY + 1;
            arrayList.add(Integer.valueOf(length));
        } while (length < this.a.getText().length());
        this.b = arrayList;
        int size = arrayList.size();
        ArrayList arrayList2 = new ArrayList(size);
        for (int i = 0; i < size; i++) {
            arrayList2.add(null);
        }
        this.c = arrayList2;
        this.d = new boolean[this.b.size()];
        this.b.size();
    }

    public final float a(int i, boolean z) {
        Layout layout = this.a;
        int lineEnd = layout.getLineEnd(layout.getLineForOffset(i));
        if (i > lineEnd) {
            i = lineEnd;
        }
        return z ? layout.getPrimaryHorizontal(i) : layout.getSecondaryHorizontal(i);
    }

    /* JADX WARN: Code duplicated, block: B:62:0x0122  */
    /* JADX WARN: Code duplicated, block: B:64:0x0126  */
    /* JADX WARN: Code duplicated, block: B:65:0x0129  */
    public final float b(int i, boolean z, boolean z2) {
        boolean z3;
        int i2;
        Bidi bidi;
        Bidi bidi2;
        char[] cArr;
        boolean z4;
        if (!z2) {
            return a(i, z);
        }
        Layout layout = this.a;
        int iA = LayoutCompatKt.a(layout, i, z2);
        int lineStart = layout.getLineStart(iA);
        int lineEnd = layout.getLineEnd(iA);
        if (i != lineStart && i != lineEnd) {
            return a(i, z);
        }
        if (i == 0 || i == layout.getText().length()) {
            return a(i, z);
        }
        Integer numValueOf = Integer.valueOf(i);
        ArrayList arrayList = this.b;
        int iM = CollectionsKt.m(arrayList, numValueOf);
        int i3 = iM < 0 ? -(iM + 1) : iM + 1;
        if (z2 && i3 > 0) {
            int i4 = i3 - 1;
            if (i == ((Number) arrayList.get(i4)).intValue()) {
                i3 = i4;
            }
        }
        boolean z5 = layout.getParagraphDirection(layout.getLineForOffset(i3 == 0 ? 0 : ((Number) arrayList.get(i3 + (-1))).intValue())) == -1;
        int iC = c(lineEnd, lineStart);
        int iIntValue = i3 == 0 ? 0 : ((Number) arrayList.get(i3 - 1)).intValue();
        int i5 = lineStart - iIntValue;
        int i6 = iC - iIntValue;
        boolean[] zArr = this.d;
        boolean z6 = zArr[i3];
        ArrayList arrayList2 = this.c;
        if (z6) {
            bidi2 = (Bidi) arrayList2.get(i3);
            i2 = -1;
        } else {
            int iIntValue2 = i3 == 0 ? 0 : ((Number) arrayList.get(i3 - 1)).intValue();
            int iIntValue3 = ((Number) arrayList.get(i3)).intValue();
            int i7 = iIntValue3 - iIntValue2;
            char[] cArr2 = this.e;
            if (cArr2 == null || cArr2.length < i7) {
                cArr2 = new char[i7];
            }
            TextUtils.getChars(layout.getText(), iIntValue2, iIntValue3, cArr2, 0);
            if (Bidi.requiresBidi(cArr2, 0, i7)) {
                i2 = -1;
                Bidi bidi3 = new Bidi(cArr2, 0, null, 0, i7, layout.getParagraphDirection(layout.getLineForOffset(i3 == 0 ? 0 : ((Number) arrayList.get(i3 + (-1))).intValue())) == -1 ? 1 : 0);
                z3 = true;
                if (bidi3.getRunCount() != 1) {
                    bidi = bidi3;
                }
                arrayList2.set(i3, bidi);
                zArr[i3] = z3;
                if (bidi != null) {
                    cArr = this.e;
                    if (cArr2 == cArr) {
                        cArr2 = null;
                    } else {
                        cArr2 = cArr;
                    }
                }
                this.e = cArr2;
                bidi2 = bidi;
            } else {
                z3 = true;
                i2 = -1;
            }
            bidi = null;
            arrayList2.set(i3, bidi);
            zArr[i3] = z3;
            if (bidi != null) {
                cArr = this.e;
                if (cArr2 == cArr) {
                    cArr2 = null;
                } else {
                    cArr2 = cArr;
                }
            }
            this.e = cArr2;
            bidi2 = bidi;
        }
        Bidi bidiCreateLineBidi = bidi2 != null ? bidi2.createLineBidi(i5, i6) : null;
        if (bidiCreateLineBidi == null) {
            z4 = true;
        } else {
            if (bidiCreateLineBidi.getRunCount() != 1) {
                int runCount = bidiCreateLineBidi.getRunCount();
                BidiRun[] bidiRunArr = new BidiRun[runCount];
                for (int i8 = 0; i8 < runCount; i8++) {
                    bidiRunArr[i8] = new BidiRun(bidiCreateLineBidi.getRunStart(i8) + lineStart, bidiCreateLineBidi.getRunLimit(i8) + lineStart, bidiCreateLineBidi.getRunLevel(i8) % 2 == 1);
                }
                int runCount2 = bidiCreateLineBidi.getRunCount();
                byte[] bArr = new byte[runCount2];
                for (int i9 = 0; i9 < runCount2; i9++) {
                    bArr[i9] = (byte) bidiCreateLineBidi.getRunLevel(i9);
                }
                Bidi.reorderVisually(bArr, 0, bidiRunArr, 0, runCount);
                if (i == lineStart) {
                    int i10 = 0;
                    while (true) {
                        if (i10 >= runCount) {
                            i10 = i2;
                            break;
                        }
                        if (bidiRunArr[i10].a == i) {
                            break;
                        }
                        i10++;
                    }
                    boolean z7 = (z || z5 == bidiRunArr[i10].c) ? !z5 : z5;
                    if (i10 == 0 && z7) {
                        return layout.getLineLeft(iA);
                    }
                    if (i10 != runCount - 1 || z7) {
                        return z7 ? layout.getPrimaryHorizontal(bidiRunArr[i10 - 1].a) : layout.getPrimaryHorizontal(bidiRunArr[i10 + 1].a);
                    }
                    return layout.getLineRight(iA);
                }
                int iC2 = i > iC ? c(i, lineStart) : i;
                int i11 = 0;
                while (true) {
                    if (i11 >= runCount) {
                        i11 = i2;
                        break;
                    }
                    if (bidiRunArr[i11].b == iC2) {
                        break;
                    }
                    i11++;
                }
                boolean z8 = (z || z5 == bidiRunArr[i11].c) ? z5 : !z5;
                if (i11 == 0 && z8) {
                    return layout.getLineLeft(iA);
                }
                if (i11 != runCount - 1 || z8) {
                    return z8 ? layout.getPrimaryHorizontal(bidiRunArr[i11 - 1].b) : layout.getPrimaryHorizontal(bidiRunArr[i11 + 1].b);
                }
                return layout.getLineRight(iA);
            }
            z4 = true;
        }
        boolean zIsRtlCharAt = layout.isRtlCharAt(lineStart);
        if (z || z5 == zIsRtlCharAt) {
            z5 = !z5 ? z4 : false;
        }
        return i == lineStart ? z5 : !z5 ? z4 : false ? layout.getLineLeft(iA) : layout.getLineRight(iA);
    }

    public final int c(int i, int i2) {
        while (i > i2) {
            char cCharAt = this.a.getText().charAt(i - 1);
            if (cCharAt != ' ' && cCharAt != '\n' && cCharAt != 5760 && ((Intrinsics.b(cCharAt, 8192) < 0 || Intrinsics.b(cCharAt, 8202) > 0 || cCharAt == 8199) && cCharAt != 8287 && cCharAt != 12288)) {
                return i;
            }
            i--;
        }
        return i;
    }
}
