package androidx.compose.foundation.text.modifiers;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.DelegatableNodeKt;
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
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0080\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/text/modifiers/SelectableTextAnnotatedStringElement;", "Landroidx/compose/ui/node/ModifierNodeElement;", "Landroidx/compose/foundation/text/modifiers/SelectableTextAnnotatedStringNode;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
public final /* data */ class SelectableTextAnnotatedStringElement extends ModifierNodeElement<SelectableTextAnnotatedStringNode> {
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
    public final SelectionController p;

    public SelectableTextAnnotatedStringElement(AnnotatedString annotatedString, TextStyle textStyle, FontFamily.Resolver resolver, Function1 function1, int i, boolean z, int i2, int i3, List list, Function1 function2, SelectionController selectionController) {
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
        this.p = selectionController;
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final Modifier.Node a() {
        return new SelectableTextAnnotatedStringNode(this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.p);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0028  */
    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final void d(Modifier.Node node) {
        boolean z;
        AnnotatedString annotatedString;
        AnnotatedString annotatedString2;
        SelectableTextAnnotatedStringNode selectableTextAnnotatedStringNode = (SelectableTextAnnotatedStringNode) node;
        TextAnnotatedStringNode textAnnotatedStringNode = selectableTextAnnotatedStringNode.v;
        TextStyle textStyle = textAnnotatedStringNode.t;
        boolean z2 = false;
        TextStyle textStyle2 = this.g;
        if (textStyle2 != textStyle) {
            if (!textStyle2.a.b(textStyle.a)) {
                z = true;
            }
            annotatedString = textAnnotatedStringNode.s;
            annotatedString2 = this.f;
            if (!Intrinsics.a(annotatedString, annotatedString2)) {
                textAnnotatedStringNode.s = annotatedString2;
                textAnnotatedStringNode.G.setValue(null);
                z2 = true;
            }
            boolean zS1 = selectableTextAnnotatedStringNode.v.S1(textStyle2, this.n, this.m, this.l, this.k, this.h, this.j);
            Function1 function1 = this.i;
            Function1 function2 = this.o;
            SelectionController selectionController = this.p;
            textAnnotatedStringNode.N1(z, z2, zS1, textAnnotatedStringNode.R1(function1, function2, selectionController));
            selectableTextAnnotatedStringNode.u = selectionController;
            DelegatableNodeKt.e(selectableTextAnnotatedStringNode).H();
        }
        textStyle2.getClass();
        z = false;
        annotatedString = textAnnotatedStringNode.s;
        annotatedString2 = this.f;
        if (!Intrinsics.a(annotatedString, annotatedString2)) {
            textAnnotatedStringNode.s = annotatedString2;
            textAnnotatedStringNode.G.setValue(null);
            z2 = true;
        }
        boolean zS2 = selectableTextAnnotatedStringNode.v.S1(textStyle2, this.n, this.m, this.l, this.k, this.h, this.j);
        Function1 function3 = this.i;
        Function1 function4 = this.o;
        SelectionController selectionController2 = this.p;
        textAnnotatedStringNode.N1(z, z2, zS2, textAnnotatedStringNode.R1(function3, function4, selectionController2));
        selectableTextAnnotatedStringNode.u = selectionController2;
        DelegatableNodeKt.e(selectableTextAnnotatedStringNode).H();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SelectableTextAnnotatedStringElement)) {
            return false;
        }
        SelectableTextAnnotatedStringElement selectableTextAnnotatedStringElement = (SelectableTextAnnotatedStringElement) obj;
        return Intrinsics.a(this.f, selectableTextAnnotatedStringElement.f) && Intrinsics.a(this.g, selectableTextAnnotatedStringElement.g) && Intrinsics.a(this.n, selectableTextAnnotatedStringElement.n) && Intrinsics.a(this.h, selectableTextAnnotatedStringElement.h) && Intrinsics.a(this.i, selectableTextAnnotatedStringElement.i) && this.j == selectableTextAnnotatedStringElement.j && this.k == selectableTextAnnotatedStringElement.k && this.l == selectableTextAnnotatedStringElement.l && this.m == selectableTextAnnotatedStringElement.m && Intrinsics.a(this.o, selectableTextAnnotatedStringElement.o) && Intrinsics.a(this.p, selectableTextAnnotatedStringElement.p);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final int hashCode() {
        int iHashCode = (this.h.hashCode() + ((this.g.hashCode() + (this.f.hashCode() * 31)) * 31)) * 31;
        Function1 function1 = this.i;
        int iC = (((l.c(l.a(this.j, (iHashCode + (function1 != null ? function1.hashCode() : 0)) * 31, 31), 31, this.k) + this.l) * 31) + this.m) * 31;
        List list = this.n;
        int iHashCode2 = (iC + (list != null ? list.hashCode() : 0)) * 31;
        Function1 function2 = this.o;
        int iHashCode3 = (iHashCode2 + (function2 != null ? function2.hashCode() : 0)) * 31;
        SelectionController selectionController = this.p;
        return (iHashCode3 + (selectionController != null ? selectionController.hashCode() : 0)) * 31;
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("SelectableTextAnnotatedStringElement(text=");
        sb.append((Object) this.f);
        sb.append(", style=");
        sb.append(this.g);
        sb.append(", fontFamilyResolver=");
        sb.append(this.h);
        sb.append(", onTextLayout=");
        sb.append(this.i);
        sb.append(", overflow=");
        int i = this.j;
        if (i == 1) {
            str = "Clip";
        } else if (i == 2) {
            str = "Ellipsis";
        } else {
            str = i == 3 ? "Visible" : "Invalid";
        }
        sb.append((Object) str);
        sb.append(", softWrap=");
        sb.append(this.k);
        sb.append(", maxLines=");
        sb.append(this.l);
        sb.append(", minLines=");
        sb.append(this.m);
        sb.append(", placeholders=");
        sb.append(this.n);
        sb.append(", onPlaceholderLayout=");
        sb.append(this.o);
        sb.append(", selectionController=");
        sb.append(this.p);
        sb.append(", color=null)");
        return sb.toString();
    }
}
