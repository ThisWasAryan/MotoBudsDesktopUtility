package androidx.compose.ui.text.input;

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

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Landroidx/compose/ui/text/input/EditingBuffer;", "", "Companion", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class EditingBuffer {
    public final PartialGapBuffer a;
    public int b;
    public int c;
    public int d;
    public int e;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0080\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Landroidx/compose/ui/text/input/EditingBuffer$Companion;", "", "", "NOWHERE", "I", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    public EditingBuffer(AnnotatedString annotatedString, long j) {
        String str = annotatedString.f;
        PartialGapBuffer partialGapBuffer = new PartialGapBuffer();
        partialGapBuffer.a = str;
        partialGapBuffer.c = -1;
        partialGapBuffer.d = -1;
        this.a = partialGapBuffer;
        this.b = TextRange.f(j);
        this.c = TextRange.e(j);
        this.d = -1;
        this.e = -1;
        int iF = TextRange.f(j);
        int iE = TextRange.e(j);
        if (iF < 0 || iF > str.length()) {
            h9.f(str.length(), e3.p("start (", iF, ") offset is outside of text region "));
            throw null;
        }
        if (iE < 0 || iE > str.length()) {
            h9.f(str.length(), e3.p("end (", iE, ") offset is outside of text region "));
            throw null;
        }
        if (iF <= iE) {
            return;
        }
        j.x(e3.e(iF, iE, "Do not set reversed range: ", " > "));
        throw null;
    }

    public final void a(int i, int i2) {
        long jA = TextRangeKt.a(i, i2);
        this.a.b("", i, i2);
        long jA2 = EditingBufferKt.a(TextRangeKt.a(this.b, this.c), jA);
        j(TextRange.f(jA2));
        i(TextRange.e(jA2));
        if (e()) {
            long jA3 = EditingBufferKt.a(TextRangeKt.a(this.d, this.e), jA);
            if (TextRange.c(jA3)) {
                this.d = -1;
                this.e = -1;
            } else {
                this.d = TextRange.f(jA3);
                this.e = TextRange.e(jA3);
            }
        }
    }

    public final char b(int i) {
        PartialGapBuffer partialGapBuffer = this.a;
        GapBuffer gapBuffer = partialGapBuffer.b;
        if (gapBuffer == null) {
            return partialGapBuffer.a.charAt(i);
        }
        if (i < partialGapBuffer.c) {
            return partialGapBuffer.a.charAt(i);
        }
        int iA = gapBuffer.a - gapBuffer.a();
        int i2 = partialGapBuffer.c;
        if (i >= iA + i2) {
            return partialGapBuffer.a.charAt(i - ((iA - partialGapBuffer.d) + i2));
        }
        int i3 = i - i2;
        int i4 = gapBuffer.c;
        char[] cArr = gapBuffer.b;
        return i3 < i4 ? cArr[i3] : cArr[(i3 - i4) + gapBuffer.d];
    }

    public final TextRange c() {
        if (e()) {
            return new TextRange(TextRangeKt.a(this.d, this.e));
        }
        return null;
    }

    public final int d() {
        int i = this.b;
        int i2 = this.c;
        if (i == i2) {
            return i2;
        }
        return -1;
    }

    public final boolean e() {
        return this.d != -1;
    }

    public final void f(String str, int i, int i2) {
        PartialGapBuffer partialGapBuffer = this.a;
        if (i < 0 || i > partialGapBuffer.a()) {
            h9.f(partialGapBuffer.a(), e3.p("start (", i, ") offset is outside of text region "));
            return;
        }
        if (i2 < 0 || i2 > partialGapBuffer.a()) {
            h9.f(partialGapBuffer.a(), e3.p("end (", i2, ") offset is outside of text region "));
        } else {
            if (i > i2) {
                j.x(e3.e(i, i2, "Do not set reversed range: ", " > "));
                return;
            }
            partialGapBuffer.b(str, i, i2);
            j(str.length() + i);
            i(str.length() + i);
            this.d = -1;
            this.e = -1;
        }
    }

    public final void g(int i, int i2) {
        PartialGapBuffer partialGapBuffer = this.a;
        if (i < 0 || i > partialGapBuffer.a()) {
            h9.f(partialGapBuffer.a(), e3.p("start (", i, ") offset is outside of text region "));
        } else if (i2 < 0 || i2 > partialGapBuffer.a()) {
            h9.f(partialGapBuffer.a(), e3.p("end (", i2, ") offset is outside of text region "));
        } else if (i >= i2) {
            j.x(e3.e(i, i2, "Do not set reversed or empty range: ", " > "));
        } else {
            this.d = i;
            this.e = i2;
        }
    }

    public final void h(int i, int i2) {
        PartialGapBuffer partialGapBuffer = this.a;
        if (i < 0 || i > partialGapBuffer.a()) {
            h9.f(partialGapBuffer.a(), e3.p("start (", i, ") offset is outside of text region "));
        } else if (i2 < 0 || i2 > partialGapBuffer.a()) {
            h9.f(partialGapBuffer.a(), e3.p("end (", i2, ") offset is outside of text region "));
        } else if (i > i2) {
            j.x(e3.e(i, i2, "Do not set reversed range: ", " > "));
        } else {
            j(i);
            i(i2);
        }
    }

    public final void i(int i) {
        if (i >= 0) {
            this.c = i;
        } else {
            j.v(wa.e(i, "Cannot set selectionEnd to a negative value: "));
        }
    }

    public final void j(int i) {
        if (i >= 0) {
            this.b = i;
        } else {
            j.v(wa.e(i, "Cannot set selectionStart to a negative value: "));
        }
    }

    public final String toString() {
        return this.a.toString();
    }
}
