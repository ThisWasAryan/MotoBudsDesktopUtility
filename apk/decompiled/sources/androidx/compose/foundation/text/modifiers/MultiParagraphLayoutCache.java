package androidx.compose.foundation.text.modifiers;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.foundation.text.TextDelegateKt;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.MultiParagraph;
import androidx.compose.ui.text.MultiParagraphIntrinsics;
import androidx.compose.ui.text.TextLayoutInput;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.TextStyleKt;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.IntSizeKt;
import androidx.compose.ui.unit.LayoutDirection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/foundation/text/modifiers/MultiParagraphLayoutCache;", "", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class MultiParagraphLayoutCache {
    public AnnotatedString a;
    public TextStyle b;
    public FontFamily.Resolver c;
    public int d;
    public boolean e;
    public int f;
    public int g;
    public List h;
    public MinLinesConstrainer i;
    public Density k;
    public MultiParagraphIntrinsics l;
    public LayoutDirection m;
    public TextLayoutResult n;
    public long j = InlineDensity.a;
    public int o = -1;
    public int p = -1;

    public MultiParagraphLayoutCache(AnnotatedString annotatedString, TextStyle textStyle, FontFamily.Resolver resolver, int i, boolean z, int i2, int i3, List list) {
        this.a = annotatedString;
        this.b = textStyle;
        this.c = resolver;
        this.d = i;
        this.e = z;
        this.f = i2;
        this.g = i3;
        this.h = list;
    }

    public final int a(int i, LayoutDirection layoutDirection) {
        int i2 = this.o;
        int i3 = this.p;
        if (i == i2 && i2 != -1) {
            return i3;
        }
        int iA = TextDelegateKt.a(b(ConstraintsKt.a(0, i, 0, Integer.MAX_VALUE), layoutDirection).e);
        this.o = i;
        this.p = iA;
        return iA;
    }

    public final MultiParagraph b(long j, LayoutDirection layoutDirection) {
        MultiParagraphIntrinsics multiParagraphIntrinsicsD = d(layoutDirection);
        long jA = LayoutUtilsKt.a(j, this.e, this.d, multiParagraphIntrinsicsD.c());
        boolean z = this.e;
        int i = this.d;
        int i2 = this.f;
        if ((!z && i == 2) || i2 < 1) {
            i2 = 1;
        }
        return new MultiParagraph(multiParagraphIntrinsicsD, jA, i2, i == 2);
    }

    public final void c(Density density) {
        long jA;
        Density density2 = this.k;
        if (density != null) {
            int i = InlineDensity.b;
            jA = InlineDensity.a(density.getG(), density.getH());
        } else {
            jA = InlineDensity.a;
        }
        if (density2 == null) {
            this.k = density;
            this.j = jA;
        } else if (density == null || this.j != jA) {
            this.k = density;
            this.j = jA;
            this.l = null;
            this.n = null;
        }
    }

    public final MultiParagraphIntrinsics d(LayoutDirection layoutDirection) {
        MultiParagraphIntrinsics multiParagraphIntrinsics = this.l;
        if (multiParagraphIntrinsics == null || layoutDirection != this.m || multiParagraphIntrinsics.a()) {
            this.m = layoutDirection;
            AnnotatedString annotatedString = this.a;
            TextStyle textStyleA = TextStyleKt.a(this.b, layoutDirection);
            Density density = this.k;
            density.getClass();
            FontFamily.Resolver resolver = this.c;
            List list = this.h;
            if (list == null) {
                list = EmptyList.f;
            }
            multiParagraphIntrinsics = new MultiParagraphIntrinsics(annotatedString, textStyleA, list, density, resolver);
        }
        this.l = multiParagraphIntrinsics;
        return multiParagraphIntrinsics;
    }

    public final TextLayoutResult e(LayoutDirection layoutDirection, long j, MultiParagraph multiParagraph) {
        float fMin = Math.min(multiParagraph.a.c(), multiParagraph.d);
        AnnotatedString annotatedString = this.a;
        TextStyle textStyle = this.b;
        List list = this.h;
        if (list == null) {
            list = EmptyList.f;
        }
        int i = this.f;
        boolean z = this.e;
        int i2 = this.d;
        Density density = this.k;
        density.getClass();
        return new TextLayoutResult(new TextLayoutInput(annotatedString, textStyle, list, i, z, i2, density, layoutDirection, this.c, j), multiParagraph, ConstraintsKt.c(j, IntSizeKt.a(TextDelegateKt.a(fMin), TextDelegateKt.a(multiParagraph.e))));
    }
}
