package androidx.compose.foundation.text.modifiers;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.DelegatableNodeKt;
import androidx.compose.ui.node.DrawModifierNodeKt;
import androidx.compose.ui.node.ModifierNodeElement;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.IntSizeKt;
import defpackage.l;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/text/modifiers/TextStringSimpleElement;", "Landroidx/compose/ui/node/ModifierNodeElement;", "Landroidx/compose/foundation/text/modifiers/TextStringSimpleNode;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
public final class TextStringSimpleElement extends ModifierNodeElement<TextStringSimpleNode> {
    public final String f;
    public final TextStyle g;
    public final FontFamily.Resolver h;
    public final int i;
    public final boolean j;
    public final int k;
    public final int l;

    public TextStringSimpleElement(String str, TextStyle textStyle, FontFamily.Resolver resolver, int i, boolean z, int i2, int i3) {
        this.f = str;
        this.g = textStyle;
        this.h = resolver;
        this.i = i;
        this.j = z;
        this.k = i2;
        this.l = i3;
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final Modifier.Node a() {
        return new TextStringSimpleNode(this.f, this.g, this.h, this.i, this.j, this.k, this.l);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0029  */
    /* JADX WARN: Code duplicated, block: B:13:0x002b  */
    /* JADX WARN: Code duplicated, block: B:16:0x0042  */
    /* JADX WARN: Code duplicated, block: B:19:0x004b  */
    /* JADX WARN: Code duplicated, block: B:22:0x0054  */
    /* JADX WARN: Code duplicated, block: B:25:0x0061  */
    /* JADX WARN: Code duplicated, block: B:28:0x006a  */
    /* JADX WARN: Code duplicated, block: B:29:0x006c  */
    /* JADX WARN: Code duplicated, block: B:33:0x0073  */
    /* JADX WARN: Code duplicated, block: B:37:0x007b  */
    /* JADX WARN: Code duplicated, block: B:40:0x0086  */
    /* JADX WARN: Code duplicated, block: B:42:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:44:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:45:? A[RETURN, SYNTHETIC] */
    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final void d(Modifier.Node node) {
        boolean z;
        String str;
        String str2;
        boolean z2;
        boolean z3;
        int i;
        int i2;
        int i3;
        int i4;
        boolean z4;
        boolean z5;
        FontFamily.Resolver resolver;
        FontFamily.Resolver resolver2;
        int i5;
        int i6;
        TextStringSimpleNode textStringSimpleNode = (TextStringSimpleNode) node;
        textStringSimpleNode.getClass();
        TextStyle textStyle = textStringSimpleNode.t;
        boolean z6 = true;
        TextStyle textStyle2 = this.g;
        if (textStyle2 != textStyle) {
            if (!textStyle2.a.b(textStyle.a)) {
                z = true;
            }
            str = textStringSimpleNode.s;
            str2 = this.f;
            if (Intrinsics.a(str, str2)) {
                z2 = false;
            } else {
                textStringSimpleNode.s = str2;
                textStringSimpleNode.C.setValue(null);
                z2 = true;
            }
            z3 = !textStringSimpleNode.t.c(textStyle2);
            textStringSimpleNode.t = textStyle2;
            i = textStringSimpleNode.y;
            i2 = this.l;
            if (i != i2) {
                textStringSimpleNode.y = i2;
                z3 = true;
            }
            i3 = textStringSimpleNode.x;
            i4 = this.k;
            if (i3 != i4) {
                textStringSimpleNode.x = i4;
                z3 = true;
            }
            z4 = textStringSimpleNode.w;
            z5 = this.j;
            if (z4 != z5) {
                textStringSimpleNode.w = z5;
                z3 = true;
            }
            resolver = textStringSimpleNode.u;
            resolver2 = this.h;
            if (!Intrinsics.a(resolver, resolver2)) {
                textStringSimpleNode.u = resolver2;
                z3 = true;
            }
            i5 = textStringSimpleNode.v;
            i6 = this.i;
            if (i5 == i6) {
                z6 = z3;
            } else {
                textStringSimpleNode.v = i6;
            }
            if (textStringSimpleNode.r) {
                if (z2 || (z && textStringSimpleNode.B != null)) {
                    DelegatableNodeKt.e(textStringSimpleNode).I();
                }
                if (z2 || z6) {
                    ParagraphLayoutCache paragraphLayoutCacheN1 = textStringSimpleNode.N1();
                    String str3 = textStringSimpleNode.s;
                    TextStyle textStyle3 = textStringSimpleNode.t;
                    FontFamily.Resolver resolver3 = textStringSimpleNode.u;
                    int i7 = textStringSimpleNode.v;
                    boolean z7 = textStringSimpleNode.w;
                    int i8 = textStringSimpleNode.x;
                    int i9 = textStringSimpleNode.y;
                    paragraphLayoutCacheN1.a = str3;
                    paragraphLayoutCacheN1.b = textStyle3;
                    paragraphLayoutCacheN1.c = resolver3;
                    paragraphLayoutCacheN1.d = i7;
                    paragraphLayoutCacheN1.e = z7;
                    paragraphLayoutCacheN1.f = i8;
                    paragraphLayoutCacheN1.g = i9;
                    paragraphLayoutCacheN1.j = null;
                    paragraphLayoutCacheN1.n = null;
                    paragraphLayoutCacheN1.o = null;
                    paragraphLayoutCacheN1.q = -1;
                    paragraphLayoutCacheN1.r = -1;
                    paragraphLayoutCacheN1.p = Constraints.Companion.c(0, 0);
                    paragraphLayoutCacheN1.l = IntSizeKt.a(0, 0);
                    paragraphLayoutCacheN1.k = false;
                    DelegatableNodeKt.e(textStringSimpleNode).H();
                    DrawModifierNodeKt.a(textStringSimpleNode);
                }
                if (z) {
                    DrawModifierNodeKt.a(textStringSimpleNode);
                }
            }
            return;
        }
        textStyle2.getClass();
        z = false;
        str = textStringSimpleNode.s;
        str2 = this.f;
        if (Intrinsics.a(str, str2)) {
            z2 = false;
        } else {
            textStringSimpleNode.s = str2;
            textStringSimpleNode.C.setValue(null);
            z2 = true;
        }
        z3 = !textStringSimpleNode.t.c(textStyle2);
        textStringSimpleNode.t = textStyle2;
        i = textStringSimpleNode.y;
        i2 = this.l;
        if (i != i2) {
            textStringSimpleNode.y = i2;
            z3 = true;
        }
        i3 = textStringSimpleNode.x;
        i4 = this.k;
        if (i3 != i4) {
            textStringSimpleNode.x = i4;
            z3 = true;
        }
        z4 = textStringSimpleNode.w;
        z5 = this.j;
        if (z4 != z5) {
            textStringSimpleNode.w = z5;
            z3 = true;
        }
        resolver = textStringSimpleNode.u;
        resolver2 = this.h;
        if (!Intrinsics.a(resolver, resolver2)) {
            textStringSimpleNode.u = resolver2;
            z3 = true;
        }
        i5 = textStringSimpleNode.v;
        i6 = this.i;
        if (i5 == i6) {
            z6 = z3;
        } else {
            textStringSimpleNode.v = i6;
        }
        if (textStringSimpleNode.r) {
            return;
        }
        if (z2) {
            DelegatableNodeKt.e(textStringSimpleNode).I();
        } else {
            DelegatableNodeKt.e(textStringSimpleNode).I();
        }
        if (z2) {
            ParagraphLayoutCache paragraphLayoutCacheN2 = textStringSimpleNode.N1();
            String str4 = textStringSimpleNode.s;
            TextStyle textStyle4 = textStringSimpleNode.t;
            FontFamily.Resolver resolver4 = textStringSimpleNode.u;
            int i10 = textStringSimpleNode.v;
            boolean z8 = textStringSimpleNode.w;
            int i11 = textStringSimpleNode.x;
            int i12 = textStringSimpleNode.y;
            paragraphLayoutCacheN2.a = str4;
            paragraphLayoutCacheN2.b = textStyle4;
            paragraphLayoutCacheN2.c = resolver4;
            paragraphLayoutCacheN2.d = i10;
            paragraphLayoutCacheN2.e = z8;
            paragraphLayoutCacheN2.f = i11;
            paragraphLayoutCacheN2.g = i12;
            paragraphLayoutCacheN2.j = null;
            paragraphLayoutCacheN2.n = null;
            paragraphLayoutCacheN2.o = null;
            paragraphLayoutCacheN2.q = -1;
            paragraphLayoutCacheN2.r = -1;
            paragraphLayoutCacheN2.p = Constraints.Companion.c(0, 0);
            paragraphLayoutCacheN2.l = IntSizeKt.a(0, 0);
            paragraphLayoutCacheN2.k = false;
            DelegatableNodeKt.e(textStringSimpleNode).H();
            DrawModifierNodeKt.a(textStringSimpleNode);
        } else {
            ParagraphLayoutCache paragraphLayoutCacheN3 = textStringSimpleNode.N1();
            String str5 = textStringSimpleNode.s;
            TextStyle textStyle5 = textStringSimpleNode.t;
            FontFamily.Resolver resolver5 = textStringSimpleNode.u;
            int i13 = textStringSimpleNode.v;
            boolean z9 = textStringSimpleNode.w;
            int i14 = textStringSimpleNode.x;
            int i15 = textStringSimpleNode.y;
            paragraphLayoutCacheN3.a = str5;
            paragraphLayoutCacheN3.b = textStyle5;
            paragraphLayoutCacheN3.c = resolver5;
            paragraphLayoutCacheN3.d = i13;
            paragraphLayoutCacheN3.e = z9;
            paragraphLayoutCacheN3.f = i14;
            paragraphLayoutCacheN3.g = i15;
            paragraphLayoutCacheN3.j = null;
            paragraphLayoutCacheN3.n = null;
            paragraphLayoutCacheN3.o = null;
            paragraphLayoutCacheN3.q = -1;
            paragraphLayoutCacheN3.r = -1;
            paragraphLayoutCacheN3.p = Constraints.Companion.c(0, 0);
            paragraphLayoutCacheN3.l = IntSizeKt.a(0, 0);
            paragraphLayoutCacheN3.k = false;
            DelegatableNodeKt.e(textStringSimpleNode).H();
            DrawModifierNodeKt.a(textStringSimpleNode);
        }
        if (z) {
            DrawModifierNodeKt.a(textStringSimpleNode);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TextStringSimpleElement)) {
            return false;
        }
        TextStringSimpleElement textStringSimpleElement = (TextStringSimpleElement) obj;
        return Intrinsics.a(this.f, textStringSimpleElement.f) && Intrinsics.a(this.g, textStringSimpleElement.g) && Intrinsics.a(this.h, textStringSimpleElement.h) && this.i == textStringSimpleElement.i && this.j == textStringSimpleElement.j && this.k == textStringSimpleElement.k && this.l == textStringSimpleElement.l;
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final int hashCode() {
        return (((l.c(l.a(this.i, (this.h.hashCode() + ((this.g.hashCode() + (this.f.hashCode() * 31)) * 31)) * 31, 31), 31, this.j) + this.k) * 31) + this.l) * 31;
    }
}
