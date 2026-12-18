package androidx.compose.foundation.text2.input.internal;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.foundation.text.StringHelpersKt;
import androidx.compose.foundation.text2.input.TextFieldCharSequence;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.runtime.snapshots.Snapshot;
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.text.MultiParagraph;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.TextRangeKt;
import androidx.compose.ui.text.style.ResolvedTextDirection;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/text2/input/internal/TextFieldPreparedSelection;", "", "Companion", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class TextFieldPreparedSelection {
    public final TextLayoutResult a;
    public final float b;
    public final TextFieldPreparedSelectionState c;
    public final TextFieldCharSequence d;
    public long e;
    public final String f;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Landroidx/compose/foundation/text2/input/internal/TextFieldPreparedSelection$Companion;", "", "", "NoCharacterFound", "I", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    public TextFieldPreparedSelection(TransformedTextFieldState transformedTextFieldState, TextLayoutResult textLayoutResult, float f, TextFieldPreparedSelectionState textFieldPreparedSelectionState) {
        this.a = textLayoutResult;
        this.b = f;
        this.c = textFieldPreparedSelectionState;
        Snapshot snapshotA = Snapshot.Companion.a();
        try {
            Snapshot snapshotJ = snapshotA.j();
            try {
                TextFieldCharSequence textFieldCharSequenceC = transformedTextFieldState.c();
                Snapshot.p(snapshotJ);
                snapshotA.c();
                this.d = textFieldCharSequenceC;
                this.e = textFieldCharSequenceC.getG();
                this.f = textFieldCharSequenceC.toString();
            } catch (Throwable th) {
                Snapshot.p(snapshotJ);
                throw th;
            }
        } catch (Throwable th2) {
            snapshotA.c();
            throw th2;
        }
    }

    public final int a() {
        long j = this.e;
        int i = TextRange.c;
        int i2 = (int) (j & 4294967295L);
        while (true) {
            TextFieldCharSequence textFieldCharSequence = this.d;
            if (i2 >= textFieldCharSequence.length()) {
                return textFieldCharSequence.length();
            }
            int length = this.f.length() - 1;
            if (i2 <= length) {
                length = i2;
            }
            long jO = this.a.o(length);
            int i3 = TextRange.c;
            int i4 = (int) (jO & 4294967295L);
            if (i4 > i2) {
                return i4;
            }
            i2++;
        }
    }

    public final int b() {
        long j = this.e;
        int i = TextRange.c;
        for (int i2 = (int) (j & 4294967295L); i2 > 0; i2--) {
            int length = this.f.length() - 1;
            if (i2 <= length) {
                length = i2;
            }
            long jO = this.a.o(length);
            int i3 = TextRange.c;
            int i4 = (int) (jO >> 32);
            if (i4 < i2) {
                return i4;
            }
        }
        return 0;
    }

    public final boolean c() {
        long j = this.e;
        int i = TextRange.c;
        return this.a.m((int) (j & 4294967295L)) == ResolvedTextDirection.f;
    }

    public final int d(TextLayoutResult textLayoutResult, int i) {
        long j = this.e;
        int i2 = TextRange.c;
        int i3 = (int) (j & 4294967295L);
        TextFieldPreparedSelectionState textFieldPreparedSelectionState = this.c;
        if (Float.isNaN(textFieldPreparedSelectionState.a)) {
            textFieldPreparedSelectionState.a = textLayoutResult.c(i3).a;
        }
        int iG = textLayoutResult.g(i3);
        MultiParagraph multiParagraph = textLayoutResult.b;
        int i4 = iG + i;
        if (i4 < 0) {
            return 0;
        }
        if (i4 >= multiParagraph.f) {
            return this.f.length();
        }
        float fE = textLayoutResult.e(i4) - 1.0f;
        float f = textFieldPreparedSelectionState.a;
        return ((!c() || f < textLayoutResult.j(i4)) && (c() || f > textLayoutResult.i(i4))) ? multiParagraph.b(OffsetKt.a(f, fE)) : textLayoutResult.f(i4, true);
    }

    public final int e(int i) {
        long g = this.d.getG();
        int i2 = TextRange.c;
        TextLayoutResult textLayoutResult = this.a;
        MultiParagraph multiParagraph = textLayoutResult.b;
        Rect rectJ = textLayoutResult.c((int) (g & 4294967295L)).j(0.0f, this.b * i);
        float f = rectJ.b;
        float fE = textLayoutResult.e(textLayoutResult.h(f));
        float fAbs = Math.abs(f - fE);
        float f2 = rectJ.d;
        return fAbs > Math.abs(f2 - fE) ? multiParagraph.b(rectJ.f()) : multiParagraph.b(OffsetKt.a(rectJ.a, f2));
    }

    public final void f() {
        this.c.a = Float.NaN;
        String str = this.f;
        if (str.length() > 0) {
            int iA = StringHelpersKt.a(str, TextRange.e(this.e));
            if (iA == TextRange.e(this.e) && iA != str.length()) {
                iA = StringHelpersKt.a(str, iA + 1);
            }
            k(iA);
        }
    }

    public final void g() {
        this.c.a = Float.NaN;
        String str = this.f;
        if (str.length() > 0) {
            int iB = StringHelpersKt.b(str, TextRange.f(this.e));
            if (iB == TextRange.f(this.e) && iB != 0) {
                iB = StringHelpersKt.b(str, iB - 1);
            }
            k(iB);
        }
    }

    public final void h() {
        this.c.a = Float.NaN;
        if (this.f.length() > 0) {
            int iE = TextRange.e(this.e);
            TextLayoutResult textLayoutResult = this.a;
            k(textLayoutResult.f(textLayoutResult.g(iE), true));
        }
    }

    public final void i() {
        this.c.a = Float.NaN;
        if (this.f.length() > 0) {
            int iF = TextRange.f(this.e);
            TextLayoutResult textLayoutResult = this.a;
            k(textLayoutResult.k(textLayoutResult.g(iF)));
        }
    }

    public final void j() {
        if (this.f.length() > 0) {
            long g = this.d.getG();
            int i = TextRange.c;
            this.e = TextRangeKt.a((int) (g >> 32), (int) (this.e & 4294967295L));
        }
    }

    public final void k(int i) {
        this.e = TextRangeKt.a(i, i);
    }
}
