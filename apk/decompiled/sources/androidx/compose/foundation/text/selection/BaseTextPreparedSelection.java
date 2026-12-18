package androidx.compose.foundation.text.selection;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.foundation.text.StringHelpersKt;
import androidx.compose.foundation.text.selection.BaseTextPreparedSelection;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.MultiParagraph;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.TextRangeKt;
import androidx.compose.ui.text.input.OffsetMapping;
import androidx.compose.ui.text.style.ResolvedTextDirection;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\b \u0018\u0000*\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00002\u00020\u0002:\u0001\u0003¨\u0006\u0004"}, d2 = {"Landroidx/compose/foundation/text/selection/BaseTextPreparedSelection;", "T", "", "Companion", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public abstract class BaseTextPreparedSelection<T extends BaseTextPreparedSelection<T>> {
    public final AnnotatedString a;
    public final long b;
    public final TextLayoutResult c;
    public final OffsetMapping d;
    public final TextPreparedSelectionState e;
    public long f;
    public final AnnotatedString g;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Landroidx/compose/foundation/text/selection/BaseTextPreparedSelection$Companion;", "", "", "NoCharacterFound", "I", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    public BaseTextPreparedSelection(AnnotatedString annotatedString, long j, TextLayoutResult textLayoutResult, OffsetMapping offsetMapping, TextPreparedSelectionState textPreparedSelectionState) {
        this.a = annotatedString;
        this.b = j;
        this.c = textLayoutResult;
        this.d = offsetMapping;
        this.e = textPreparedSelectionState;
        this.f = j;
        this.g = annotatedString;
    }

    public final Integer a() {
        TextLayoutResult textLayoutResult = this.c;
        if (textLayoutResult == null) {
            return null;
        }
        int iE = TextRange.e(this.f);
        OffsetMapping offsetMapping = this.d;
        return Integer.valueOf(offsetMapping.a(textLayoutResult.f(textLayoutResult.g(offsetMapping.b(iE)), true)));
    }

    public final Integer b() {
        int length;
        TextLayoutResult textLayoutResult = this.c;
        if (textLayoutResult == null) {
            return null;
        }
        int iL = l();
        while (true) {
            AnnotatedString annotatedString = this.a;
            if (iL < annotatedString.f.length()) {
                int length2 = this.g.f.length() - 1;
                if (iL <= length2) {
                    length2 = iL;
                }
                long jO = textLayoutResult.o(length2);
                int i = TextRange.c;
                int i2 = (int) (jO & 4294967295L);
                if (i2 > iL) {
                    length = this.d.a(i2);
                    break;
                }
                iL++;
            } else {
                length = annotatedString.f.length();
                break;
            }
        }
        return Integer.valueOf(length);
    }

    public final Integer c() {
        int iA;
        TextLayoutResult textLayoutResult = this.c;
        if (textLayoutResult == null) {
            return null;
        }
        for (int iL = l(); iL > 0; iL--) {
            int length = this.g.f.length() - 1;
            if (iL <= length) {
                length = iL;
            }
            long jO = textLayoutResult.o(length);
            int i = TextRange.c;
            int i2 = (int) (jO >> 32);
            if (i2 < iL) {
                iA = this.d.a(i2);
                return Integer.valueOf(iA);
            }
        }
        iA = 0;
        return Integer.valueOf(iA);
    }

    public final boolean d() {
        TextLayoutResult textLayoutResult = this.c;
        return (textLayoutResult != null ? textLayoutResult.m(l()) : null) != ResolvedTextDirection.g;
    }

    public final int e(TextLayoutResult textLayoutResult, int i) {
        int iL = l();
        TextPreparedSelectionState textPreparedSelectionState = this.e;
        if (textPreparedSelectionState.a == null) {
            textPreparedSelectionState.a = Float.valueOf(textLayoutResult.c(iL).a);
        }
        int iG = textLayoutResult.g(iL);
        MultiParagraph multiParagraph = textLayoutResult.b;
        int i2 = iG + i;
        if (i2 < 0) {
            return 0;
        }
        if (i2 >= multiParagraph.f) {
            return this.g.f.length();
        }
        float fE = textLayoutResult.e(i2) - 1.0f;
        Float f = textPreparedSelectionState.a;
        f.getClass();
        float fFloatValue = f.floatValue();
        if ((d() && fFloatValue >= textLayoutResult.j(i2)) || (!d() && fFloatValue <= textLayoutResult.i(i2))) {
            return textLayoutResult.f(i2, true);
        }
        return this.d.a(multiParagraph.b(OffsetKt.a(f.floatValue(), fE)));
    }

    public final void f() {
        this.e.a = null;
        AnnotatedString annotatedString = this.g;
        String str = annotatedString.f;
        String str2 = annotatedString.f;
        if (str.length() > 0) {
            int iA = StringHelpersKt.a(str2, TextRange.e(this.f));
            if (iA == TextRange.e(this.f) && iA != str2.length()) {
                iA = StringHelpersKt.a(str2, iA + 1);
            }
            k(iA, iA);
        }
    }

    public final void g() {
        this.e.a = null;
        AnnotatedString annotatedString = this.g;
        String str = annotatedString.f;
        String str2 = annotatedString.f;
        if (str.length() > 0) {
            int iB = StringHelpersKt.b(str2, TextRange.f(this.f));
            if (iB == TextRange.f(this.f) && iB != 0) {
                iB = StringHelpersKt.b(str2, iB - 1);
            }
            k(iB, iB);
        }
    }

    public final void h() {
        Integer numA;
        this.e.a = null;
        if (this.g.f.length() <= 0 || (numA = a()) == null) {
            return;
        }
        int iIntValue = numA.intValue();
        k(iIntValue, iIntValue);
    }

    public final void i() {
        Integer numValueOf = null;
        this.e.a = null;
        if (this.g.f.length() > 0) {
            TextLayoutResult textLayoutResult = this.c;
            if (textLayoutResult != null) {
                int iF = TextRange.f(this.f);
                OffsetMapping offsetMapping = this.d;
                numValueOf = Integer.valueOf(offsetMapping.a(textLayoutResult.k(textLayoutResult.g(offsetMapping.b(iF)))));
            }
            if (numValueOf != null) {
                int iIntValue = numValueOf.intValue();
                k(iIntValue, iIntValue);
            }
        }
    }

    public final void j() {
        if (this.g.f.length() > 0) {
            int i = TextRange.c;
            this.f = TextRangeKt.a((int) (this.b >> 32), (int) (this.f & 4294967295L));
        }
    }

    public final void k(int i, int i2) {
        this.f = TextRangeKt.a(i, i2);
    }

    public final int l() {
        long j = this.f;
        int i = TextRange.c;
        return this.d.b((int) (j & 4294967295L));
    }
}
