package androidx.compose.foundation.text.modifiers;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.foundation.text.TextDelegateKt;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.text.AndroidParagraph;
import androidx.compose.ui.text.ParagraphIntrinsics;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.TextStyleKt;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.platform.AndroidParagraphIntrinsics;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.IntSizeKt;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/foundation/text/modifiers/ParagraphLayoutCache;", "", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class ParagraphLayoutCache {
    public String a;
    public TextStyle b;
    public FontFamily.Resolver c;
    public int d;
    public boolean e;
    public int f;
    public int g;
    public Density i;
    public AndroidParagraph j;
    public boolean k;
    public MinLinesConstrainer m;
    public ParagraphIntrinsics n;
    public LayoutDirection o;
    public long h = InlineDensity.a;
    public long l = IntSizeKt.a(0, 0);
    public long p = Constraints.Companion.c(0, 0);
    public int q = -1;
    public int r = -1;

    public ParagraphLayoutCache(String str, TextStyle textStyle, FontFamily.Resolver resolver, int i, boolean z, int i2, int i3) {
        this.a = str;
        this.b = textStyle;
        this.c = resolver;
        this.d = i;
        this.e = z;
        this.f = i2;
        this.g = i3;
    }

    public final int a(int i, LayoutDirection layoutDirection) {
        int i2 = this.q;
        int i3 = this.r;
        if (i == i2 && i2 != -1) {
            return i3;
        }
        int iA = TextDelegateKt.a(b(ConstraintsKt.a(0, i, 0, Integer.MAX_VALUE), layoutDirection).d());
        this.q = i;
        this.r = iA;
        return iA;
    }

    public final AndroidParagraph b(long j, LayoutDirection layoutDirection) {
        ParagraphIntrinsics paragraphIntrinsicsD = d(layoutDirection);
        long jA = LayoutUtilsKt.a(j, this.e, this.d, paragraphIntrinsicsD.c());
        boolean z = this.e;
        int i = this.d;
        int i2 = this.f;
        return new AndroidParagraph((AndroidParagraphIntrinsics) paragraphIntrinsicsD, ((z || i != 2) && i2 >= 1) ? i2 : 1, i == 2, jA);
    }

    public final void c(Density density) {
        long jA;
        Density density2 = this.i;
        if (density != null) {
            int i = InlineDensity.b;
            jA = InlineDensity.a(density.getG(), density.getH());
        } else {
            jA = InlineDensity.a;
        }
        if (density2 == null) {
            this.i = density;
            this.h = jA;
            return;
        }
        if (density == null || this.h != jA) {
            this.i = density;
            this.h = jA;
            this.j = null;
            this.n = null;
            this.o = null;
            this.q = -1;
            this.r = -1;
            this.p = Constraints.Companion.c(0, 0);
            this.l = IntSizeKt.a(0, 0);
            this.k = false;
        }
    }

    public final ParagraphIntrinsics d(LayoutDirection layoutDirection) {
        ParagraphIntrinsics androidParagraphIntrinsics = this.n;
        if (androidParagraphIntrinsics == null || layoutDirection != this.o || androidParagraphIntrinsics.a()) {
            this.o = layoutDirection;
            String str = this.a;
            TextStyle textStyleA = TextStyleKt.a(this.b, layoutDirection);
            Density density = this.i;
            density.getClass();
            FontFamily.Resolver resolver = this.c;
            EmptyList emptyList = EmptyList.f;
            androidParagraphIntrinsics = new AndroidParagraphIntrinsics(str, textStyleA, emptyList, emptyList, resolver, density);
        }
        this.n = androidParagraphIntrinsics;
        return androidParagraphIntrinsics;
    }
}
