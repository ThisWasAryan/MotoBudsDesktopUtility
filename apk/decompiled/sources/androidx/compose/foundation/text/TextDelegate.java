package androidx.compose.foundation.text;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.Stable;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.MultiParagraph;
import androidx.compose.ui.text.MultiParagraphIntrinsics;
import androidx.compose.ui.text.TextLayoutInput;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.TextStyleKt;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.IntSizeKt;
import androidx.compose.ui.unit.LayoutDirection;
import defpackage.j;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/text/TextDelegate;", "", "Companion", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@InternalFoundationTextApi
@Stable
@SourceDebugExtension
public final class TextDelegate {
    public final AnnotatedString a;
    public final TextStyle b;
    public final int c;
    public final int d;
    public final boolean e;
    public final int f;
    public final Density g;
    public final FontFamily.Resolver h;
    public final List i;
    public MultiParagraphIntrinsics j;
    public LayoutDirection k;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/foundation/text/TextDelegate$Companion;", "", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    public TextDelegate(AnnotatedString annotatedString, TextStyle textStyle, boolean z, Density density, FontFamily.Resolver resolver, List list) {
        this.a = annotatedString;
        this.b = textStyle;
        this.c = Integer.MAX_VALUE;
        this.d = 1;
        this.e = z;
        this.f = 1;
        this.g = density;
        this.h = resolver;
        this.i = list;
    }

    public final TextLayoutResult a(long j, LayoutDirection layoutDirection, TextLayoutResult textLayoutResult) {
        int i = this.f;
        boolean z = this.e;
        int i2 = this.c;
        if (textLayoutResult != null) {
            MultiParagraph multiParagraph = textLayoutResult.b;
            TextLayoutInput textLayoutInput = textLayoutResult.a;
            if (!multiParagraph.a.a()) {
                AnnotatedString annotatedString = textLayoutInput.a;
                long j2 = textLayoutInput.j;
                if (Intrinsics.a(annotatedString, this.a) && textLayoutInput.b.c(this.b) && Intrinsics.a(textLayoutInput.c, this.i) && textLayoutInput.d == i2 && textLayoutInput.e == z && textLayoutInput.f == i && Intrinsics.a(textLayoutInput.g, this.g) && textLayoutInput.h == layoutDirection && Intrinsics.a(textLayoutInput.i, this.h) && Constraints.k(j) == Constraints.k(j2) && ((!z && i != 2) || (Constraints.i(j) == Constraints.i(j2) && Constraints.h(j) == Constraints.h(j2)))) {
                    return new TextLayoutResult(new TextLayoutInput(textLayoutInput.a, this.b, textLayoutInput.c, textLayoutInput.d, textLayoutInput.e, textLayoutInput.f, textLayoutInput.g, textLayoutInput.h, textLayoutInput.i, j), multiParagraph, ConstraintsKt.c(j, IntSizeKt.a(TextDelegateKt.a(multiParagraph.d), TextDelegateKt.a(multiParagraph.e))));
                }
            }
        }
        b(layoutDirection);
        int iK = Constraints.k(j);
        int i3 = ((z || i == 2) && Constraints.e(j)) ? Constraints.i(j) : Integer.MAX_VALUE;
        int i4 = (z || i != 2) ? i2 : 1;
        if (iK != i3) {
            MultiParagraphIntrinsics multiParagraphIntrinsics = this.j;
            if (multiParagraphIntrinsics == null) {
                j.m("layoutIntrinsics must be called first");
                return null;
            }
            i3 = RangesKt.c(TextDelegateKt.a(multiParagraphIntrinsics.c()), iK, i3);
        }
        MultiParagraphIntrinsics multiParagraphIntrinsics2 = this.j;
        if (multiParagraphIntrinsics2 != null) {
            MultiParagraph multiParagraph2 = new MultiParagraph(multiParagraphIntrinsics2, ConstraintsKt.b(i3, Constraints.h(j), 5), i4, i == 2);
            return new TextLayoutResult(new TextLayoutInput(this.a, this.b, this.i, this.c, this.e, this.f, this.g, layoutDirection, this.h, j), multiParagraph2, ConstraintsKt.c(j, IntSizeKt.a(TextDelegateKt.a(multiParagraph2.d), TextDelegateKt.a(multiParagraph2.e))));
        }
        j.m("layoutIntrinsics must be called first");
        return null;
    }

    public final void b(LayoutDirection layoutDirection) {
        MultiParagraphIntrinsics multiParagraphIntrinsics = this.j;
        if (multiParagraphIntrinsics == null || layoutDirection != this.k || multiParagraphIntrinsics.a()) {
            this.k = layoutDirection;
            multiParagraphIntrinsics = new MultiParagraphIntrinsics(this.a, TextStyleKt.a(this.b, layoutDirection), this.i, this.g, this.h);
        }
        this.j = multiParagraphIntrinsics;
    }

    public /* synthetic */ TextDelegate(AnnotatedString annotatedString, TextStyle textStyle, boolean z, Density density, FontFamily.Resolver resolver, int i) {
        this(annotatedString, textStyle, z, density, resolver, EmptyList.f);
    }
}
