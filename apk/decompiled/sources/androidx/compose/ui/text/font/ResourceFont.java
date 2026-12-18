package androidx.compose.ui.text.font;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import defpackage.l;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/ui/text/font/ResourceFont;", "Landroidx/compose/ui/text/font/Font;", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
public final class ResourceFont implements Font {
    public final int a;
    public final FontWeight b;
    public final FontVariation.Settings c;

    public ResourceFont(int i, FontWeight fontWeight, FontVariation.Settings settings) {
        this.a = i;
        this.b = fontWeight;
        this.c = settings;
    }

    @Override // androidx.compose.ui.text.font.Font
    /* JADX INFO: renamed from: b, reason: from getter */
    public final FontWeight getB() {
        return this.b;
    }

    @Override // androidx.compose.ui.text.font.Font
    public final int c() {
        return 0;
    }

    @Override // androidx.compose.ui.text.font.Font
    public final int d() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ResourceFont)) {
            return false;
        }
        ResourceFont resourceFont = (ResourceFont) obj;
        return this.a == resourceFont.a && Intrinsics.a(this.b, resourceFont.b) && this.c.equals(resourceFont.c);
    }

    public final int hashCode() {
        return this.c.a.hashCode() + l.a(0, l.a(0, ((this.a * 31) + this.b.f) * 31, 31), 31);
    }

    public final String toString() {
        return "ResourceFont(resId=" + this.a + ", weight=" + this.b + ", style=" + ((Object) FontStyle.a(0)) + ", loadingStrategy=Blocking)";
    }
}
