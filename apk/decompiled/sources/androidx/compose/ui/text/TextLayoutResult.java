package androidx.compose.ui.text;

import android.graphics.Path;
import android.graphics.RectF;
import android.text.Layout;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.graphics.AndroidPath;
import androidx.compose.ui.graphics.AndroidPath_androidKt;
import androidx.compose.ui.text.android.LayoutHelper;
import androidx.compose.ui.text.android.TextLayout;
import androidx.compose.ui.text.android.selection.WordBoundary;
import androidx.compose.ui.text.android.selection.WordIterator;
import androidx.compose.ui.text.style.ResolvedTextDirection;
import androidx.compose.ui.unit.IntSize;
import defpackage.e3;
import defpackage.l;
import defpackage.wa;
import defpackage.yb;
import java.text.BreakIterator;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/ui/text/TextLayoutResult;", "", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
public final class TextLayoutResult {
    public final TextLayoutInput a;
    public final MultiParagraph b;
    public final long c;
    public final float d;
    public final float e;
    public final ArrayList f;

    public TextLayoutResult(TextLayoutInput textLayoutInput, MultiParagraph multiParagraph, long j) {
        this.a = textLayoutInput;
        this.b = multiParagraph;
        this.c = j;
        ArrayList arrayList = multiParagraph.h;
        float f = 0.0f;
        this.d = arrayList.isEmpty() ? 0.0f : ((ParagraphInfo) arrayList.get(0)).a.c();
        if (!arrayList.isEmpty()) {
            ParagraphInfo paragraphInfo = (ParagraphInfo) CollectionsKt.E(arrayList);
            f = paragraphInfo.a.f() + paragraphInfo.f;
        }
        this.e = f;
        this.f = multiParagraph.g;
    }

    public final ResolvedTextDirection a(int i) {
        MultiParagraph multiParagraph = this.b;
        multiParagraph.f(i);
        int length = multiParagraph.a.a.f.length();
        ArrayList arrayList = multiParagraph.h;
        ParagraphInfo paragraphInfo = (ParagraphInfo) arrayList.get(i == length ? CollectionsKt.A(arrayList) : MultiParagraphKt.a(i, arrayList));
        return paragraphInfo.a.b(paragraphInfo.a(i));
    }

    public final Rect b(int i) {
        float fI;
        float fI2;
        float fH;
        float fH2;
        MultiParagraph multiParagraph = this.b;
        multiParagraph.e(i);
        ArrayList arrayList = multiParagraph.h;
        ParagraphInfo paragraphInfo = (ParagraphInfo) arrayList.get(MultiParagraphKt.a(i, arrayList));
        AndroidParagraph androidParagraph = paragraphInfo.a;
        int iA = paragraphInfo.a(i);
        CharSequence charSequence = androidParagraph.e;
        if (iA < 0 || iA >= charSequence.length()) {
            yb.p(e3.p("offset(", iA, ") is out of bounds [0,"), charSequence.length(), 41);
            return null;
        }
        TextLayout textLayout = androidParagraph.d;
        Layout layout = textLayout.c;
        int lineForOffset = layout.getLineForOffset(iA);
        float fG = textLayout.g(lineForOffset);
        float fE = textLayout.e(lineForOffset);
        boolean z = layout.getParagraphDirection(lineForOffset) == 1;
        boolean zIsRtlCharAt = layout.isRtlCharAt(iA);
        if (!z || zIsRtlCharAt) {
            if (z && zIsRtlCharAt) {
                fH = textLayout.i(iA, false);
                fH2 = textLayout.i(iA + 1, true);
            } else if (zIsRtlCharAt) {
                fH = textLayout.h(iA, false);
                fH2 = textLayout.h(iA + 1, true);
            } else {
                fI = textLayout.i(iA, false);
                fI2 = textLayout.i(iA + 1, true);
            }
            float f = fH;
            fI = fH2;
            fI2 = f;
        } else {
            fI = textLayout.h(iA, false);
            fI2 = textLayout.h(iA + 1, true);
        }
        RectF rectF = new RectF(fI, fG, fI2, fE);
        return new Rect(rectF.left, rectF.top, rectF.right, rectF.bottom).k(OffsetKt.a(0.0f, paragraphInfo.f));
    }

    public final Rect c(int i) {
        MultiParagraph multiParagraph = this.b;
        multiParagraph.f(i);
        int length = multiParagraph.a.a.f.length();
        ArrayList arrayList = multiParagraph.h;
        ParagraphInfo paragraphInfo = (ParagraphInfo) arrayList.get(i == length ? CollectionsKt.A(arrayList) : MultiParagraphKt.a(i, arrayList));
        AndroidParagraph androidParagraph = paragraphInfo.a;
        int iA = paragraphInfo.a(i);
        CharSequence charSequence = androidParagraph.e;
        TextLayout textLayout = androidParagraph.d;
        if (iA < 0 || iA > charSequence.length()) {
            yb.p(e3.p("offset(", iA, ") is out of bounds [0,"), charSequence.length(), 93);
            return null;
        }
        float fH = textLayout.h(iA, false);
        int lineForOffset = textLayout.c.getLineForOffset(iA);
        return new Rect(fH, textLayout.g(lineForOffset), fH, textLayout.e(lineForOffset)).k(OffsetKt.a(0.0f, paragraphInfo.f));
    }

    public final boolean d() {
        long j = this.c;
        float f = (int) (j >> 32);
        MultiParagraph multiParagraph = this.b;
        return f < multiParagraph.d || multiParagraph.c || ((float) ((int) (j & 4294967295L))) < multiParagraph.e;
    }

    public final float e(int i) {
        MultiParagraph multiParagraph = this.b;
        multiParagraph.g(i);
        ArrayList arrayList = multiParagraph.h;
        ParagraphInfo paragraphInfo = (ParagraphInfo) arrayList.get(MultiParagraphKt.b(i, arrayList));
        AndroidParagraph androidParagraph = paragraphInfo.a;
        return androidParagraph.d.e(i - paragraphInfo.d) + paragraphInfo.f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof TextLayoutResult) {
            TextLayoutResult textLayoutResult = (TextLayoutResult) obj;
            if (this.a.equals(textLayoutResult.a) && this.b == textLayoutResult.b && IntSize.a(this.c, textLayoutResult.c) && this.d == textLayoutResult.d && this.e == textLayoutResult.e && Intrinsics.a(this.f, textLayoutResult.f)) {
                return true;
            }
        }
        return false;
    }

    public final int f(int i, boolean z) {
        int iF;
        MultiParagraph multiParagraph = this.b;
        multiParagraph.g(i);
        ArrayList arrayList = multiParagraph.h;
        ParagraphInfo paragraphInfo = (ParagraphInfo) arrayList.get(MultiParagraphKt.b(i, arrayList));
        AndroidParagraph androidParagraph = paragraphInfo.a;
        int i2 = i - paragraphInfo.d;
        TextLayout textLayout = androidParagraph.d;
        if (z) {
            Layout layout = textLayout.c;
            if (layout.getEllipsisStart(i2) == 0) {
                LayoutHelper layoutHelper = (LayoutHelper) textLayout.n.getValue();
                Layout layout2 = layoutHelper.a;
                iF = layoutHelper.c(layout2.getLineEnd(i2), layout2.getLineStart(i2));
            } else {
                iF = layout.getEllipsisStart(i2) + layout.getLineStart(i2);
            }
        } else {
            iF = textLayout.f(i2);
        }
        return iF + paragraphInfo.b;
    }

    public final int g(int i) {
        int iA;
        MultiParagraph multiParagraph = this.b;
        ArrayList arrayList = multiParagraph.h;
        if (i >= multiParagraph.a.a.f.length()) {
            iA = CollectionsKt.A(arrayList);
        } else {
            iA = i < 0 ? 0 : MultiParagraphKt.a(i, arrayList);
        }
        ParagraphInfo paragraphInfo = (ParagraphInfo) arrayList.get(iA);
        return paragraphInfo.a.d.c.getLineForOffset(paragraphInfo.a(i)) + paragraphInfo.d;
    }

    public final int h(float f) {
        int iA;
        MultiParagraph multiParagraph = this.b;
        ArrayList arrayList = multiParagraph.h;
        if (f <= 0.0f) {
            iA = 0;
        } else {
            iA = f >= multiParagraph.e ? CollectionsKt.A(arrayList) : MultiParagraphKt.c(arrayList, f);
        }
        ParagraphInfo paragraphInfo = (ParagraphInfo) arrayList.get(iA);
        int i = paragraphInfo.c - paragraphInfo.b;
        int i2 = paragraphInfo.d;
        if (i == 0) {
            return i2;
        }
        AndroidParagraph androidParagraph = paragraphInfo.a;
        float f2 = f - paragraphInfo.f;
        TextLayout textLayout = androidParagraph.d;
        return textLayout.c.getLineForVertical(((int) f2) - textLayout.e) + i2;
    }

    public final int hashCode() {
        return this.f.hashCode() + e3.b(this.e, e3.b(this.d, l.b((this.b.hashCode() + (this.a.hashCode() * 31)) * 31, 31, this.c), 31), 31);
    }

    public final float i(int i) {
        MultiParagraph multiParagraph = this.b;
        multiParagraph.g(i);
        ArrayList arrayList = multiParagraph.h;
        ParagraphInfo paragraphInfo = (ParagraphInfo) arrayList.get(MultiParagraphKt.b(i, arrayList));
        AndroidParagraph androidParagraph = paragraphInfo.a;
        int i2 = i - paragraphInfo.d;
        TextLayout textLayout = androidParagraph.d;
        return textLayout.c.getLineLeft(i2) + (i2 == textLayout.d + (-1) ? textLayout.g : 0.0f);
    }

    public final float j(int i) {
        MultiParagraph multiParagraph = this.b;
        multiParagraph.g(i);
        ArrayList arrayList = multiParagraph.h;
        ParagraphInfo paragraphInfo = (ParagraphInfo) arrayList.get(MultiParagraphKt.b(i, arrayList));
        AndroidParagraph androidParagraph = paragraphInfo.a;
        int i2 = i - paragraphInfo.d;
        TextLayout textLayout = androidParagraph.d;
        return textLayout.c.getLineRight(i2) + (i2 == textLayout.d + (-1) ? textLayout.h : 0.0f);
    }

    public final int k(int i) {
        MultiParagraph multiParagraph = this.b;
        multiParagraph.g(i);
        ArrayList arrayList = multiParagraph.h;
        ParagraphInfo paragraphInfo = (ParagraphInfo) arrayList.get(MultiParagraphKt.b(i, arrayList));
        AndroidParagraph androidParagraph = paragraphInfo.a;
        return androidParagraph.d.c.getLineStart(i - paragraphInfo.d) + paragraphInfo.b;
    }

    public final float l(int i) {
        MultiParagraph multiParagraph = this.b;
        multiParagraph.g(i);
        ArrayList arrayList = multiParagraph.h;
        ParagraphInfo paragraphInfo = (ParagraphInfo) arrayList.get(MultiParagraphKt.b(i, arrayList));
        AndroidParagraph androidParagraph = paragraphInfo.a;
        return androidParagraph.d.g(i - paragraphInfo.d) + paragraphInfo.f;
    }

    public final ResolvedTextDirection m(int i) {
        MultiParagraph multiParagraph = this.b;
        multiParagraph.f(i);
        int length = multiParagraph.a.a.f.length();
        ArrayList arrayList = multiParagraph.h;
        ParagraphInfo paragraphInfo = (ParagraphInfo) arrayList.get(i == length ? CollectionsKt.A(arrayList) : MultiParagraphKt.a(i, arrayList));
        AndroidParagraph androidParagraph = paragraphInfo.a;
        int iA = paragraphInfo.a(i);
        TextLayout textLayout = androidParagraph.d;
        return textLayout.c.getParagraphDirection(textLayout.c.getLineForOffset(iA)) == 1 ? ResolvedTextDirection.f : ResolvedTextDirection.g;
    }

    public final AndroidPath n(final int i, final int i2) {
        MultiParagraph multiParagraph = this.b;
        AnnotatedString annotatedString = multiParagraph.a.a;
        if (i < 0 || i > i2 || i2 > annotatedString.f.length()) {
            StringBuilder sbH = wa.h(i, i2, "Start(", ") or End(", ") is out of range [0..");
            sbH.append(annotatedString.f.length());
            sbH.append("), or start > end!");
            throw new IllegalArgumentException(sbH.toString().toString());
        }
        if (i == i2) {
            return AndroidPath_androidKt.a();
        }
        final AndroidPath androidPathA = AndroidPath_androidKt.a();
        MultiParagraphKt.d(multiParagraph.h, TextRangeKt.a(i, i2), new Function1<ParagraphInfo, Unit>() { // from class: androidx.compose.ui.text.MultiParagraph$getPathForRange$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj) {
                ParagraphInfo paragraphInfo = (ParagraphInfo) obj;
                AndroidParagraph androidParagraph = paragraphInfo.a;
                int iA = paragraphInfo.a(i);
                int iA2 = paragraphInfo.a(i2);
                CharSequence charSequence = androidParagraph.e;
                if (iA < 0 || iA > iA2 || iA2 > charSequence.length()) {
                    StringBuilder sbH2 = wa.h(iA, iA2, "start(", ") or end(", ") is out of range [0..");
                    sbH2.append(charSequence.length());
                    sbH2.append("], or start > end!");
                    throw new IllegalArgumentException(sbH2.toString().toString());
                }
                Path path = new Path();
                TextLayout textLayout = androidParagraph.d;
                textLayout.c.getSelectionPath(iA, iA2, path);
                int i3 = textLayout.e;
                if (i3 != 0 && !path.isEmpty()) {
                    path.offset(0.0f, i3);
                }
                new AndroidPath(path).l(OffsetKt.a(0.0f, paragraphInfo.f));
                long j = Offset.b;
                androidPathA.a.addPath(path, Offset.d(j), Offset.e(j));
                return Unit.a;
            }
        });
        return androidPathA;
    }

    public final long o(int i) {
        int iPreceding;
        int iPreceding2;
        int iFollowing;
        int iFollowing2;
        MultiParagraph multiParagraph = this.b;
        multiParagraph.f(i);
        int length = multiParagraph.a.a.f.length();
        ArrayList arrayList = multiParagraph.h;
        ParagraphInfo paragraphInfo = (ParagraphInfo) arrayList.get(i == length ? CollectionsKt.A(arrayList) : MultiParagraphKt.a(i, arrayList));
        AndroidParagraph androidParagraph = paragraphInfo.a;
        int iA = paragraphInfo.a(i);
        Lazy lazy = androidParagraph.g;
        WordIterator wordIterator = ((WordBoundary) lazy.getValue()).a;
        wordIterator.a(iA);
        BreakIterator breakIterator = wordIterator.d;
        if (wordIterator.e(breakIterator.preceding(iA))) {
            wordIterator.a(iA);
            iPreceding = iA;
            while (iPreceding != -1 && (!wordIterator.e(iPreceding) || wordIterator.c(iPreceding))) {
                wordIterator.a(iPreceding);
                iPreceding = breakIterator.preceding(iPreceding);
            }
        } else {
            wordIterator.a(iA);
            if (wordIterator.d(iA)) {
                if (!breakIterator.isBoundary(iA) || wordIterator.b(iA)) {
                    iPreceding2 = breakIterator.preceding(iA);
                    iPreceding = iPreceding2;
                } else {
                    iPreceding = iA;
                }
            } else if (wordIterator.b(iA)) {
                iPreceding2 = breakIterator.preceding(iA);
                iPreceding = iPreceding2;
            } else {
                iPreceding = -1;
            }
        }
        if (iPreceding == -1) {
            iPreceding = iA;
        }
        WordIterator wordIterator2 = ((WordBoundary) lazy.getValue()).a;
        wordIterator2.a(iA);
        BreakIterator breakIterator2 = wordIterator2.d;
        if (wordIterator2.c(breakIterator2.following(iA))) {
            wordIterator2.a(iA);
            iFollowing = iA;
            while (iFollowing != -1 && (wordIterator2.e(iFollowing) || !wordIterator2.c(iFollowing))) {
                wordIterator2.a(iFollowing);
                iFollowing = breakIterator2.following(iFollowing);
            }
        } else {
            wordIterator2.a(iA);
            if (wordIterator2.b(iA)) {
                if (!breakIterator2.isBoundary(iA) || wordIterator2.d(iA)) {
                    iFollowing2 = breakIterator2.following(iA);
                    iFollowing = iFollowing2;
                } else {
                    iFollowing = iA;
                }
            } else if (wordIterator2.d(iA)) {
                iFollowing2 = breakIterator2.following(iA);
                iFollowing = iFollowing2;
            } else {
                iFollowing = -1;
            }
        }
        if (iFollowing != -1) {
            iA = iFollowing;
        }
        long jA = TextRangeKt.a(iPreceding, iA);
        int i2 = TextRange.c;
        int i3 = paragraphInfo.b;
        return TextRangeKt.a(((int) (jA >> 32)) + i3, ((int) (jA & 4294967295L)) + i3);
    }

    public final String toString() {
        return "TextLayoutResult(layoutInput=" + this.a + ", multiParagraph=" + this.b + ", size=" + ((Object) IntSize.b(this.c)) + ", firstBaseline=" + this.d + ", lastBaseline=" + this.e + ", placeholderRects=" + this.f + ')';
    }
}
