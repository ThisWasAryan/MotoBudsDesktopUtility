package androidx.compose.foundation.text2.input;

import androidx.compose.foundation.ExperimentalFoundationApi;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.foundation.text2.input.internal.ChangeTracker;
import androidx.compose.foundation.text2.input.internal.PartialGapBuffer;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.TextRangeKt;
import defpackage.e3;
import defpackage.j;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00060\u0001j\u0002`\u0002:\u0001\u0003¨\u0006\u0004"}, d2 = {"Landroidx/compose/foundation/text2/input/TextFieldBuffer;", "Ljava/lang/Appendable;", "Lkotlin/text/Appendable;", "ChangeList", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@ExperimentalFoundationApi
@SourceDebugExtension
public final class TextFieldBuffer implements Appendable {
    public final TextFieldCharSequence f;
    public final PartialGapBuffer g;
    public ChangeTracker h;
    public long i;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @ExperimentalFoundationApi
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bg\u0018\u00002\u00020\u0001ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0002À\u0006\u0001"}, d2 = {"Landroidx/compose/foundation/text2/input/TextFieldBuffer$ChangeList;", "", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    public interface ChangeList {
        int a();

        long b(int i);

        long c(int i);
    }

    public TextFieldBuffer(TextFieldCharSequence textFieldCharSequence, ChangeTracker changeTracker, TextFieldCharSequence textFieldCharSequence2) {
        this.f = textFieldCharSequence2;
        this.g = new PartialGapBuffer(textFieldCharSequence);
        this.h = changeTracker != null ? new ChangeTracker(changeTracker) : null;
        this.i = textFieldCharSequence.getG();
    }

    public static TextFieldCharSequence d(TextFieldBuffer textFieldBuffer) {
        return new TextFieldCharSequenceWrapper(textFieldBuffer.g.toString(), textFieldBuffer.i, null);
    }

    public final ChangeList a() {
        ChangeTracker changeTracker = this.h;
        return changeTracker != null ? changeTracker : EmptyChangeList.a;
    }

    @Override // java.lang.Appendable
    public final Appendable append(CharSequence charSequence) {
        if (charSequence != null) {
            PartialGapBuffer partialGapBuffer = this.g;
            b(partialGapBuffer.length(), partialGapBuffer.length(), charSequence.length());
            partialGapBuffer.d(partialGapBuffer.length(), partialGapBuffer.length(), charSequence, 0, charSequence.length());
        }
        return this;
    }

    public final void b(int i, int i2, int i3) {
        int i4;
        ChangeTracker changeTracker = this.h;
        if (changeTracker == null) {
            changeTracker = new ChangeTracker(null);
            this.h = changeTracker;
        }
        changeTracker.f(i, i2, i3);
        int iMin = Math.min(i, i2);
        int iMax = Math.max(i, i2);
        int iF = TextRange.f(this.i);
        int iE = TextRange.e(this.i);
        if (iE < iMin) {
            return;
        }
        if (iF <= iMin && iMax <= iE) {
            i4 = i3 - (iMax - iMin);
            if (iF == iE) {
            }
            iMin = iE + i4;
            this.i = TextRangeKt.a(iF, iMin);
        }
        if (iF > iMin && iE < iMax) {
            iMin += i3;
            iF = iMin;
        } else if (iF >= iMax) {
            i4 = i3 - (iMax - iMin);
        } else if (iMin < iF) {
            iF = iMin + i3;
            iMin = (i3 - (iMax - iMin)) + iE;
        }
        this.i = TextRangeKt.a(iF, iMin);
        iF += i4;
        iMin = iE + i4;
        this.i = TextRangeKt.a(iF, iMin);
    }

    public final void c(int i, int i2, CharSequence charSequence, int i3, int i4) {
        if (i > i2) {
            j.v(e3.e(i, i2, "Expected start=", " <= end="));
        } else if (i3 > i4) {
            j.v(e3.e(i3, i4, "Expected textStart=", " <= textEnd="));
        } else {
            b(i, i2, i4 - i3);
            this.g.d(i, i2, charSequence, i3, i4);
        }
    }

    public final String toString() {
        return this.g.toString();
    }

    @Override // java.lang.Appendable
    public final Appendable append(char c) {
        PartialGapBuffer partialGapBuffer = this.g;
        b(partialGapBuffer.length(), partialGapBuffer.length(), 1);
        int length = partialGapBuffer.length();
        int length2 = partialGapBuffer.length();
        String strValueOf = String.valueOf(c);
        partialGapBuffer.d(length, length2, strValueOf, 0, strValueOf.length());
        return this;
    }

    @Override // java.lang.Appendable
    public final Appendable append(CharSequence charSequence, int i, int i2) {
        if (charSequence != null) {
            PartialGapBuffer partialGapBuffer = this.g;
            b(partialGapBuffer.length(), partialGapBuffer.length(), i2 - i);
            int length = partialGapBuffer.length();
            int length2 = partialGapBuffer.length();
            CharSequence charSequenceSubSequence = charSequence.subSequence(i, i2);
            partialGapBuffer.d(length, length2, charSequenceSubSequence, 0, charSequenceSubSequence.length());
        }
        return this;
    }
}
