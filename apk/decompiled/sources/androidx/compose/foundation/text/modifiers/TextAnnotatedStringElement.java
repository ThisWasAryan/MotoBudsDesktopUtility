package androidx.compose.foundation.text.modifiers;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.ModifierNodeElement;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import defpackage.l;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;", "Landroidx/compose/ui/node/ModifierNodeElement;", "Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringNode;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
public final class TextAnnotatedStringElement extends ModifierNodeElement<TextAnnotatedStringNode> {
    public final AnnotatedString f;
    public final TextStyle g;
    public final FontFamily.Resolver h;
    public final Function1 i;
    public final int j;
    public final boolean k;
    public final int l;
    public final int m;
    public final List n;
    public final Function1 o;

    public TextAnnotatedStringElement(AnnotatedString annotatedString, TextStyle textStyle, FontFamily.Resolver resolver, Function1 function1, int i, boolean z, int i2, int i3, List list, Function1 function2) {
        this.f = annotatedString;
        this.g = textStyle;
        this.h = resolver;
        this.i = function1;
        this.j = i;
        this.k = z;
        this.l = i2;
        this.m = i3;
        this.n = list;
        this.o = function2;
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final Modifier.Node a() {
        return new TextAnnotatedStringNode(this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, null);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0027  */
    /* JADX WARN: Code duplicated, block: B:13:0x0029  */
    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final void d(Modifier.Node node) {
        boolean z;
        AnnotatedString annotatedString;
        AnnotatedString annotatedString2;
        boolean z2;
        TextAnnotatedStringNode textAnnotatedStringNode = (TextAnnotatedStringNode) node;
        TextStyle textStyle = textAnnotatedStringNode.t;
        TextStyle textStyle2 = this.g;
        if (textStyle2 != textStyle) {
            if (!textStyle2.a.b(textStyle.a)) {
                z = true;
            }
            annotatedString = textAnnotatedStringNode.s;
            annotatedString2 = this.f;
            if (Intrinsics.a(annotatedString, annotatedString2)) {
                z2 = false;
            } else {
                textAnnotatedStringNode.s = annotatedString2;
                textAnnotatedStringNode.G.setValue(null);
                z2 = true;
            }
            textAnnotatedStringNode.N1(z, z2, textAnnotatedStringNode.S1(this.g, this.n, this.m, this.l, this.k, this.h, this.j), textAnnotatedStringNode.R1(this.i, this.o, null));
        }
        textStyle2.getClass();
        z = false;
        annotatedString = textAnnotatedStringNode.s;
        annotatedString2 = this.f;
        if (Intrinsics.a(annotatedString, annotatedString2)) {
            z2 = false;
        } else {
            textAnnotatedStringNode.s = annotatedString2;
            textAnnotatedStringNode.G.setValue(null);
            z2 = true;
        }
        textAnnotatedStringNode.N1(z, z2, textAnnotatedStringNode.S1(this.g, this.n, this.m, this.l, this.k, this.h, this.j), textAnnotatedStringNode.R1(this.i, this.o, null));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TextAnnotatedStringElement)) {
            return false;
        }
        TextAnnotatedStringElement textAnnotatedStringElement = (TextAnnotatedStringElement) obj;
        return Intrinsics.a(this.f, textAnnotatedStringElement.f) && Intrinsics.a(this.g, textAnnotatedStringElement.g) && Intrinsics.a(this.n, textAnnotatedStringElement.n) && Intrinsics.a(this.h, textAnnotatedStringElement.h) && Intrinsics.a(this.i, textAnnotatedStringElement.i) && this.j == textAnnotatedStringElement.j && this.k == textAnnotatedStringElement.k && this.l == textAnnotatedStringElement.l && this.m == textAnnotatedStringElement.m && Intrinsics.a(this.o, textAnnotatedStringElement.o);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final int hashCode() {
        int iHashCode = (this.h.hashCode() + ((this.g.hashCode() + (this.f.hashCode() * 31)) * 31)) * 31;
        Function1 function1 = this.i;
        int iC = (((l.c(l.a(this.j, (iHashCode + (function1 != null ? function1.hashCode() : 0)) * 31, 31), 31, this.k) + this.l) * 31) + this.m) * 31;
        List list = this.n;
        int iHashCode2 = (iC + (list != null ? list.hashCode() : 0)) * 31;
        Function1 function2 = this.o;
        return (iHashCode2 + (function2 != null ? function2.hashCode() : 0)) * 961;
    }
}
