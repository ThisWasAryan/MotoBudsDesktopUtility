package androidx.compose.foundation.text2.input.internal;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.TextRangeKt;
import defpackage.e3;
import defpackage.h9;
import defpackage.j;
import defpackage.wa;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/text2/input/internal/EditingBuffer;", "", "Companion", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class EditingBuffer {
    public final PartialGapBuffer a;
    public final ChangeTracker b;
    public int c;
    public int d;
    public int e;
    public int f;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0080\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Landroidx/compose/foundation/text2/input/internal/EditingBuffer$Companion;", "", "", "NOWHERE", "I", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    public EditingBuffer(String str, long j) {
        new AnnotatedString(6, str, null);
        this.a = new PartialGapBuffer(str);
        this.b = new ChangeTracker(null);
        int i = TextRange.c;
        int i2 = (int) (j >> 32);
        this.c = i2;
        int i3 = (int) (j & 4294967295L);
        this.d = i3;
        this.e = -1;
        this.f = -1;
        a(i2, i3);
    }

    public final void a(int i, int i2) {
        PartialGapBuffer partialGapBuffer = this.a;
        if (i < 0 || i > partialGapBuffer.length()) {
            h9.f(partialGapBuffer.length(), e3.p("start (", i, ") offset is outside of text region "));
        } else if (i2 < 0 || i2 > partialGapBuffer.length()) {
            h9.f(partialGapBuffer.length(), e3.p("end (", i2, ") offset is outside of text region "));
        }
    }

    public final void b() {
        this.e = -1;
        this.f = -1;
    }

    public final void c(int i, int i2) {
        a(i, i2);
        long jA = TextRangeKt.a(i, i2);
        this.b.f(i, i2, 0);
        this.a.d(TextRange.f(jA), TextRange.e(jA), "", 0, 0);
        long jA2 = EditingBufferKt.a(TextRangeKt.a(this.c, this.d), jA);
        j((int) (jA2 >> 32));
        i((int) (jA2 & 4294967295L));
        int i3 = this.e;
        if (i3 != -1) {
            long jA3 = EditingBufferKt.a(TextRangeKt.a(i3, this.f), jA);
            if (TextRange.c(jA3)) {
                b();
            } else {
                this.e = TextRange.f(jA3);
                this.f = TextRange.e(jA3);
            }
        }
    }

    public final TextRange d() {
        int i = this.e;
        if (i != -1) {
            return new TextRange(TextRangeKt.a(i, this.f));
        }
        return null;
    }

    public final long e() {
        return TextRangeKt.a(this.c, this.d);
    }

    public final void f(int i, int i2, CharSequence charSequence) {
        PartialGapBuffer partialGapBuffer;
        a(i, i2);
        int iMin = Math.min(i, i2);
        int iMax = Math.max(i, i2);
        int i3 = 0;
        int i4 = iMin;
        while (true) {
            partialGapBuffer = this.a;
            if (i4 >= iMax || i3 >= charSequence.length() || charSequence.charAt(i3) != partialGapBuffer.charAt(i4)) {
                break;
            }
            i3++;
            i4++;
        }
        int length = charSequence.length();
        int i5 = iMax;
        while (i5 > iMin && length > i3 && charSequence.charAt(length - 1) == partialGapBuffer.charAt(i5 - 1)) {
            length--;
            i5--;
        }
        this.b.f(i4, i5, length - i3);
        this.a.d(iMin, iMax, charSequence, 0, charSequence.length());
        j(charSequence.length() + iMin);
        i(charSequence.length() + iMin);
        this.e = -1;
        this.f = -1;
    }

    public final void g(int i, int i2) {
        PartialGapBuffer partialGapBuffer = this.a;
        if (i < 0 || i > partialGapBuffer.length()) {
            h9.f(partialGapBuffer.length(), e3.p("start (", i, ") offset is outside of text region "));
        } else if (i2 < 0 || i2 > partialGapBuffer.length()) {
            h9.f(partialGapBuffer.length(), e3.p("end (", i2, ") offset is outside of text region "));
        } else if (i >= i2) {
            j.x(e3.e(i, i2, "Do not set reversed or empty range: ", " > "));
        } else {
            this.e = i;
            this.f = i2;
        }
    }

    public final void h(int i, int i2) {
        PartialGapBuffer partialGapBuffer = this.a;
        int iC = RangesKt.c(i, 0, partialGapBuffer.length());
        int iC2 = RangesKt.c(i2, 0, partialGapBuffer.length());
        j(iC);
        i(iC2);
    }

    public final void i(int i) {
        if (i >= 0) {
            this.d = i;
        } else {
            j.v(wa.e(i, "Cannot set selectionEnd to a negative value: "));
        }
    }

    public final void j(int i) {
        if (i >= 0) {
            this.c = i;
        } else {
            j.v(wa.e(i, "Cannot set selectionStart to a negative value: "));
        }
    }

    public final String toString() {
        return this.a.toString();
    }
}
