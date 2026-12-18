package androidx.compose.foundation.text.modifiers;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.foundation.text.TextDelegateKt;
import androidx.compose.foundation.text.selection.Selectable;
import androidx.compose.foundation.text.selection.Selection;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.StructuralEqualityPolicy;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.geometry.RectKt;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.geometry.SizeKt;
import androidx.compose.ui.graphics.AndroidPath;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Canvas;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScope;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScope$drawContext$1;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.graphics.drawscope.Fill;
import androidx.compose.ui.layout.AlignmentLineKt;
import androidx.compose.ui.layout.IntrinsicMeasurable;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.DelegatableNodeKt;
import androidx.compose.ui.node.DrawModifierNode;
import androidx.compose.ui.node.DrawModifierNodeKt;
import androidx.compose.ui.node.LayoutModifierNode;
import androidx.compose.ui.node.LayoutNodeDrawScope;
import androidx.compose.ui.node.LookaheadCapablePlaceable;
import androidx.compose.ui.node.SemanticsModifierNode;
import androidx.compose.ui.semantics.AccessibilityAction;
import androidx.compose.ui.semantics.SemanticsActions;
import androidx.compose.ui.semantics.SemanticsProperties;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyKey;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.MultiParagraph;
import androidx.compose.ui.text.SpanStyle;
import androidx.compose.ui.text.TextLayoutInput;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.LayoutDirection;
import defpackage.j;
import defpackage.l;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.reflect.KProperty;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0001\u0005¨\u0006\u0006"}, d2 = {"Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringNode;", "Landroidx/compose/ui/Modifier$Node;", "Landroidx/compose/ui/node/LayoutModifierNode;", "Landroidx/compose/ui/node/DrawModifierNode;", "Landroidx/compose/ui/node/SemanticsModifierNode;", "TextSubstitutionValue", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class TextAnnotatedStringNode extends Modifier.Node implements LayoutModifierNode, DrawModifierNode, SemanticsModifierNode {
    public List A;
    public Function1 B;
    public SelectionController C;
    public Map D;
    public MultiParagraphLayoutCache E;
    public Function1 F;
    public final ParcelableSnapshotMutableState G = SnapshotStateKt.e(null, StructuralEqualityPolicy.a);
    public AnnotatedString s;
    public TextStyle t;
    public FontFamily.Resolver u;
    public Function1 v;
    public int w;
    public boolean x;
    public int y;
    public int z;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @StabilityInferred
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringNode$TextSubstitutionValue;", "", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    public static final /* data */ class TextSubstitutionValue {
        public final AnnotatedString a;
        public AnnotatedString b;
        public boolean c = false;
        public MultiParagraphLayoutCache d = null;

        public TextSubstitutionValue(AnnotatedString annotatedString, AnnotatedString annotatedString2) {
            this.a = annotatedString;
            this.b = annotatedString2;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof TextSubstitutionValue)) {
                return false;
            }
            TextSubstitutionValue textSubstitutionValue = (TextSubstitutionValue) obj;
            return Intrinsics.a(this.a, textSubstitutionValue.a) && Intrinsics.a(this.b, textSubstitutionValue.b) && this.c == textSubstitutionValue.c && Intrinsics.a(this.d, textSubstitutionValue.d);
        }

        public final int hashCode() {
            int iC = l.c((this.b.hashCode() + (this.a.hashCode() * 31)) * 31, 31, this.c);
            MultiParagraphLayoutCache multiParagraphLayoutCache = this.d;
            return iC + (multiParagraphLayoutCache == null ? 0 : multiParagraphLayoutCache.hashCode());
        }

        public final String toString() {
            return "TextSubstitutionValue(original=" + ((Object) this.a) + ", substitution=" + ((Object) this.b) + ", isShowingSubstitution=" + this.c + ", layoutCache=" + this.d + ')';
        }
    }

    public TextAnnotatedStringNode(AnnotatedString annotatedString, TextStyle textStyle, FontFamily.Resolver resolver, Function1 function1, int i, boolean z, int i2, int i3, List list, Function1 function2, SelectionController selectionController) {
        this.s = annotatedString;
        this.t = textStyle;
        this.u = resolver;
        this.v = function1;
        this.w = i;
        this.x = z;
        this.y = i2;
        this.z = i3;
        this.A = list;
        this.B = function2;
        this.C = selectionController;
    }

    public final void N1(boolean z, boolean z2, boolean z3, boolean z4) {
        if (this.r) {
            if (z2 || (z && this.F != null)) {
                DelegatableNodeKt.e(this).I();
            }
            if (z2 || z3 || z4) {
                MultiParagraphLayoutCache multiParagraphLayoutCacheO1 = O1();
                AnnotatedString annotatedString = this.s;
                TextStyle textStyle = this.t;
                FontFamily.Resolver resolver = this.u;
                int i = this.w;
                boolean z5 = this.x;
                int i2 = this.y;
                int i3 = this.z;
                List list = this.A;
                multiParagraphLayoutCacheO1.a = annotatedString;
                multiParagraphLayoutCacheO1.b = textStyle;
                multiParagraphLayoutCacheO1.c = resolver;
                multiParagraphLayoutCacheO1.d = i;
                multiParagraphLayoutCacheO1.e = z5;
                multiParagraphLayoutCacheO1.f = i2;
                multiParagraphLayoutCacheO1.g = i3;
                multiParagraphLayoutCacheO1.h = list;
                multiParagraphLayoutCacheO1.l = null;
                multiParagraphLayoutCacheO1.n = null;
                DelegatableNodeKt.e(this).H();
                DrawModifierNodeKt.a(this);
            }
            if (z) {
                DrawModifierNodeKt.a(this);
            }
        }
    }

    public final MultiParagraphLayoutCache O1() {
        if (this.E == null) {
            this.E = new MultiParagraphLayoutCache(this.s, this.t, this.u, this.w, this.x, this.y, this.z, this.A);
        }
        MultiParagraphLayoutCache multiParagraphLayoutCache = this.E;
        multiParagraphLayoutCache.getClass();
        return multiParagraphLayoutCache;
    }

    public final MultiParagraphLayoutCache P1(Density density) {
        MultiParagraphLayoutCache multiParagraphLayoutCache;
        TextSubstitutionValue textSubstitutionValueQ1 = Q1();
        if (textSubstitutionValueQ1 != null && textSubstitutionValueQ1.c && (multiParagraphLayoutCache = textSubstitutionValueQ1.d) != null) {
            multiParagraphLayoutCache.c(density);
            return multiParagraphLayoutCache;
        }
        MultiParagraphLayoutCache multiParagraphLayoutCacheO1 = O1();
        multiParagraphLayoutCacheO1.c(density);
        return multiParagraphLayoutCacheO1;
    }

    public final TextSubstitutionValue Q1() {
        return (TextSubstitutionValue) this.G.getF();
    }

    public final boolean R1(Function1 function1, Function1 function2, SelectionController selectionController) {
        boolean z;
        if (Intrinsics.a(this.v, function1)) {
            z = false;
        } else {
            this.v = function1;
            z = true;
        }
        if (!Intrinsics.a(this.B, function2)) {
            this.B = function2;
            z = true;
        }
        if (Intrinsics.a(this.C, selectionController)) {
            return z;
        }
        this.C = selectionController;
        return true;
    }

    public final boolean S1(TextStyle textStyle, List list, int i, int i2, boolean z, FontFamily.Resolver resolver, int i3) {
        boolean z2 = !this.t.c(textStyle);
        this.t = textStyle;
        if (!Intrinsics.a(this.A, list)) {
            this.A = list;
            z2 = true;
        }
        if (this.z != i) {
            this.z = i;
            z2 = true;
        }
        if (this.y != i2) {
            this.y = i2;
            z2 = true;
        }
        if (this.x != z) {
            this.x = z;
            z2 = true;
        }
        if (!Intrinsics.a(this.u, resolver)) {
            this.u = resolver;
            z2 = true;
        }
        if (this.w == i3) {
            return z2;
        }
        this.w = i3;
        return true;
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public final int b(LookaheadCapablePlaceable lookaheadCapablePlaceable, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return TextDelegateKt.a(P1(lookaheadCapablePlaceable).d(lookaheadCapablePlaceable.getF()).b());
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public final int e(LookaheadCapablePlaceable lookaheadCapablePlaceable, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return P1(lookaheadCapablePlaceable).a(i, lookaheadCapablePlaceable.getF());
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public final int i(LookaheadCapablePlaceable lookaheadCapablePlaceable, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return TextDelegateKt.a(P1(lookaheadCapablePlaceable).d(lookaheadCapablePlaceable.getF()).c());
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public final int j(LookaheadCapablePlaceable lookaheadCapablePlaceable, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return P1(lookaheadCapablePlaceable).a(i, lookaheadCapablePlaceable.getF());
    }

    @Override // androidx.compose.ui.node.SemanticsModifierNode
    public final void m1(SemanticsPropertyReceiver semanticsPropertyReceiver) {
        Function1<List<TextLayoutResult>, Boolean> function1 = this.F;
        if (function1 == null) {
            function1 = new Function1<List<TextLayoutResult>, Boolean>() { // from class: androidx.compose.foundation.text.modifiers.TextAnnotatedStringNode$applySemantics$1
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object i(Object obj) {
                    TextLayoutResult textLayoutResult;
                    List list = (List) obj;
                    TextAnnotatedStringNode textAnnotatedStringNode = this.g;
                    TextLayoutResult textLayoutResult2 = textAnnotatedStringNode.O1().n;
                    if (textLayoutResult2 != null) {
                        TextLayoutInput textLayoutInput = textLayoutResult2.a;
                        textLayoutResult = new TextLayoutResult(new TextLayoutInput(textLayoutInput.a, TextStyle.e(textAnnotatedStringNode.t, Color.g, 0L, null, null, null, 0L, null, 0, 0L, 16777214), textLayoutInput.c, textLayoutInput.d, textLayoutInput.e, textLayoutInput.f, textLayoutInput.g, textLayoutInput.h, textLayoutInput.i, textLayoutInput.j), textLayoutResult2.b, textLayoutResult2.c);
                        list.add(textLayoutResult);
                    } else {
                        textLayoutResult = null;
                    }
                    return Boolean.valueOf(textLayoutResult != null);
                }
            };
            this.F = function1;
        }
        AnnotatedString annotatedString = this.s;
        KProperty[] kPropertyArr = SemanticsPropertiesKt.a;
        semanticsPropertyReceiver.b(SemanticsProperties.u, CollectionsKt.G(annotatedString));
        TextSubstitutionValue textSubstitutionValueQ1 = Q1();
        if (textSubstitutionValueQ1 != null) {
            AnnotatedString annotatedString2 = textSubstitutionValueQ1.b;
            SemanticsPropertyKey semanticsPropertyKey = SemanticsProperties.v;
            KProperty[] kPropertyArr2 = SemanticsPropertiesKt.a;
            KProperty kProperty = kPropertyArr2[12];
            semanticsPropertyKey.getClass();
            semanticsPropertyReceiver.b(semanticsPropertyKey, annotatedString2);
            boolean z = textSubstitutionValueQ1.c;
            SemanticsPropertyKey semanticsPropertyKey2 = SemanticsProperties.w;
            KProperty kProperty2 = kPropertyArr2[13];
            Boolean boolValueOf = Boolean.valueOf(z);
            semanticsPropertyKey2.getClass();
            semanticsPropertyReceiver.b(semanticsPropertyKey2, boolValueOf);
        }
        semanticsPropertyReceiver.b(SemanticsActions.i, new AccessibilityAction(null, new Function1<AnnotatedString, Boolean>() { // from class: androidx.compose.foundation.text.modifiers.TextAnnotatedStringNode$applySemantics$2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj) {
                AnnotatedString annotatedString3 = (AnnotatedString) obj;
                TextAnnotatedStringNode textAnnotatedStringNode = this.g;
                TextAnnotatedStringNode.TextSubstitutionValue textSubstitutionValueQ2 = textAnnotatedStringNode.Q1();
                if (textSubstitutionValueQ2 == null) {
                    TextAnnotatedStringNode.TextSubstitutionValue textSubstitutionValue = new TextAnnotatedStringNode.TextSubstitutionValue(textAnnotatedStringNode.s, annotatedString3);
                    MultiParagraphLayoutCache multiParagraphLayoutCache = new MultiParagraphLayoutCache(annotatedString3, textAnnotatedStringNode.t, textAnnotatedStringNode.u, textAnnotatedStringNode.w, textAnnotatedStringNode.x, textAnnotatedStringNode.y, textAnnotatedStringNode.z, textAnnotatedStringNode.A);
                    multiParagraphLayoutCache.c(textAnnotatedStringNode.O1().k);
                    textSubstitutionValue.d = multiParagraphLayoutCache;
                    textAnnotatedStringNode.G.setValue(textSubstitutionValue);
                } else if (!Intrinsics.a(annotatedString3, textSubstitutionValueQ2.b)) {
                    textSubstitutionValueQ2.b = annotatedString3;
                    MultiParagraphLayoutCache multiParagraphLayoutCache2 = textSubstitutionValueQ2.d;
                    if (multiParagraphLayoutCache2 != null) {
                        TextStyle textStyle = textAnnotatedStringNode.t;
                        FontFamily.Resolver resolver = textAnnotatedStringNode.u;
                        int i = textAnnotatedStringNode.w;
                        boolean z2 = textAnnotatedStringNode.x;
                        int i2 = textAnnotatedStringNode.y;
                        int i3 = textAnnotatedStringNode.z;
                        List list = textAnnotatedStringNode.A;
                        multiParagraphLayoutCache2.a = annotatedString3;
                        multiParagraphLayoutCache2.b = textStyle;
                        multiParagraphLayoutCache2.c = resolver;
                        multiParagraphLayoutCache2.d = i;
                        multiParagraphLayoutCache2.e = z2;
                        multiParagraphLayoutCache2.f = i2;
                        multiParagraphLayoutCache2.g = i3;
                        multiParagraphLayoutCache2.h = list;
                        multiParagraphLayoutCache2.l = null;
                        multiParagraphLayoutCache2.n = null;
                    }
                }
                DelegatableNodeKt.e(textAnnotatedStringNode).I();
                return Boolean.TRUE;
            }
        }));
        semanticsPropertyReceiver.b(SemanticsActions.j, new AccessibilityAction(null, new Function1<Boolean, Boolean>() { // from class: androidx.compose.foundation.text.modifiers.TextAnnotatedStringNode$applySemantics$3
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj) {
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                TextAnnotatedStringNode textAnnotatedStringNode = this.g;
                if (textAnnotatedStringNode.Q1() == null) {
                    return Boolean.FALSE;
                }
                TextAnnotatedStringNode.TextSubstitutionValue textSubstitutionValueQ2 = textAnnotatedStringNode.Q1();
                if (textSubstitutionValueQ2 != null) {
                    textSubstitutionValueQ2.c = zBooleanValue;
                }
                DelegatableNodeKt.e(textAnnotatedStringNode).I();
                DelegatableNodeKt.e(textAnnotatedStringNode).H();
                DrawModifierNodeKt.a(textAnnotatedStringNode);
                return Boolean.TRUE;
            }
        }));
        semanticsPropertyReceiver.b(SemanticsActions.k, new AccessibilityAction(null, new Function0<Boolean>() { // from class: androidx.compose.foundation.text.modifiers.TextAnnotatedStringNode$applySemantics$4
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                TextAnnotatedStringNode textAnnotatedStringNode = this.g;
                textAnnotatedStringNode.G.setValue(null);
                DelegatableNodeKt.e(textAnnotatedStringNode).I();
                DelegatableNodeKt.e(textAnnotatedStringNode).H();
                DrawModifierNodeKt.a(textAnnotatedStringNode);
                return Boolean.TRUE;
            }
        }));
        SemanticsPropertiesKt.f(semanticsPropertyReceiver, function1);
    }

    @Override // androidx.compose.ui.node.DrawModifierNode
    public final void r(LayoutNodeDrawScope layoutNodeDrawScope) {
        Selection selection;
        CanvasDrawScope canvasDrawScope = layoutNodeDrawScope.f;
        if (this.r) {
            SelectionController selectionController = this.C;
            boolean z = false;
            if (selectionController != null && (selection = (Selection) selectionController.g.c().get(Long.valueOf(selectionController.f))) != null) {
                Selection.AnchorInfo anchorInfo = selection.b;
                Selection.AnchorInfo anchorInfo2 = selection.a;
                boolean z2 = selection.c;
                int i = !z2 ? anchorInfo2.b : anchorInfo.b;
                int i2 = !z2 ? anchorInfo.b : anchorInfo2.b;
                if (i != i2) {
                    Selectable selectable = selectionController.j;
                    int iA = selectable != null ? selectable.a() : 0;
                    if (i > iA) {
                        i = iA;
                    }
                    if (i2 > iA) {
                        i2 = iA;
                    }
                    TextLayoutResult textLayoutResult = selectionController.i.b;
                    AndroidPath androidPathN = textLayoutResult != null ? textLayoutResult.n(i, i2) : null;
                    if (androidPathN != null) {
                        TextLayoutResult textLayoutResult2 = selectionController.i.b;
                        if (textLayoutResult2 == null || textLayoutResult2.a.f == 3 || !textLayoutResult2.d()) {
                            DrawScope.y(layoutNodeDrawScope, androidPathN, selectionController.h, 0.0f, null, 60);
                        } else {
                            float fD = Size.d(canvasDrawScope.t());
                            float fB = Size.b(canvasDrawScope.t());
                            CanvasDrawScope$drawContext$1 canvasDrawScope$drawContext$1 = canvasDrawScope.g;
                            long jB = canvasDrawScope$drawContext$1.b();
                            canvasDrawScope$drawContext$1.a().i();
                            canvasDrawScope$drawContext$1.a.a(0.0f, 0.0f, fD, fB, 1);
                            DrawScope.y(layoutNodeDrawScope, androidPathN, selectionController.h, 0.0f, null, 60);
                            canvasDrawScope$drawContext$1.a().r();
                            canvasDrawScope$drawContext$1.f(jB);
                        }
                    }
                }
            }
            Canvas canvasA = canvasDrawScope.g.a();
            TextLayoutResult textLayoutResult3 = P1(layoutNodeDrawScope).n;
            if (textLayoutResult3 == null) {
                j.m("You must call layoutWithConstraints first");
                return;
            }
            MultiParagraph multiParagraph = textLayoutResult3.b;
            if (textLayoutResult3.d() && this.w != 3) {
                z = true;
            }
            if (z) {
                long j = textLayoutResult3.c;
                Rect rectA = RectKt.a(Offset.b, SizeKt.a((int) (j >> 32), (int) (j & 4294967295L)));
                canvasA.i();
                canvasA.q(rectA);
            }
            try {
                SpanStyle spanStyle = this.t.a;
                TextDecoration textDecoration = spanStyle.background;
                if (textDecoration == null) {
                    textDecoration = TextDecoration.b;
                }
                TextDecoration textDecoration2 = textDecoration;
                Shadow shadow = spanStyle.shadow;
                if (shadow == null) {
                    shadow = Shadow.d;
                }
                Shadow shadow2 = shadow;
                DrawStyle drawStyle = spanStyle.drawStyle;
                if (drawStyle == null) {
                    drawStyle = Fill.a;
                }
                DrawStyle drawStyle2 = drawStyle;
                Brush brushE = spanStyle.a.e();
                if (brushE != null) {
                    MultiParagraph.d(multiParagraph, canvasA, brushE, this.t.a.a.getB(), shadow2, textDecoration2, drawStyle2);
                } else {
                    long jB2 = Color.g;
                    if (jB2 == jB2) {
                        jB2 = this.t.b() != jB2 ? this.t.b() : Color.b;
                    }
                    MultiParagraph.c(multiParagraph, canvasA, jB2, shadow2, textDecoration2, drawStyle2);
                }
                if (z) {
                    canvasA.r();
                }
                List list = this.A;
                if (list == null || list.isEmpty()) {
                    return;
                }
                layoutNodeDrawScope.v1();
            } catch (Throwable th) {
                if (z) {
                    canvasA.r();
                }
                throw th;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x007f  */
    @Override // androidx.compose.ui.node.LayoutModifierNode
    public final MeasureResult v(MeasureScope measureScope, Measurable measurable, long j) {
        boolean z;
        MultiParagraphLayoutCache multiParagraphLayoutCacheP1 = P1(measureScope);
        LayoutDirection f = measureScope.getF();
        if (multiParagraphLayoutCacheP1.g > 1) {
            MinLinesConstrainer minLinesConstrainer = multiParagraphLayoutCacheP1.i;
            TextStyle textStyle = multiParagraphLayoutCacheP1.b;
            Density density = multiParagraphLayoutCacheP1.k;
            density.getClass();
            MinLinesConstrainer minLinesConstrainerA = MinLinesConstrainer.Companion.a(minLinesConstrainer, f, textStyle, density, multiParagraphLayoutCacheP1.c);
            multiParagraphLayoutCacheP1.i = minLinesConstrainerA;
            j = minLinesConstrainerA.a(j, multiParagraphLayoutCacheP1.g);
        }
        TextLayoutResult textLayoutResult = multiParagraphLayoutCacheP1.n;
        if (textLayoutResult == null) {
            multiParagraphLayoutCacheP1.n = multiParagraphLayoutCacheP1.e(f, j, multiParagraphLayoutCacheP1.b(j, f));
            z = true;
        } else {
            TextLayoutInput textLayoutInput = textLayoutResult.a;
            MultiParagraph multiParagraph = textLayoutResult.b;
            if (multiParagraph.a.a()) {
                multiParagraphLayoutCacheP1.n = multiParagraphLayoutCacheP1.e(f, j, multiParagraphLayoutCacheP1.b(j, f));
                z = true;
            } else {
                LayoutDirection layoutDirection = textLayoutInput.h;
                long j2 = textLayoutInput.j;
                if (f == layoutDirection && (Constraints.c(j, j2) || (Constraints.i(j) == Constraints.i(j2) && Constraints.h(j) >= multiParagraph.e && !multiParagraph.c))) {
                    TextLayoutResult textLayoutResult2 = multiParagraphLayoutCacheP1.n;
                    textLayoutResult2.getClass();
                    if (Constraints.c(j, textLayoutResult2.a.j)) {
                        z = false;
                    } else {
                        TextLayoutResult textLayoutResult3 = multiParagraphLayoutCacheP1.n;
                        textLayoutResult3.getClass();
                        multiParagraphLayoutCacheP1.n = multiParagraphLayoutCacheP1.e(f, j, textLayoutResult3.b);
                    }
                } else {
                    multiParagraphLayoutCacheP1.n = multiParagraphLayoutCacheP1.e(f, j, multiParagraphLayoutCacheP1.b(j, f));
                }
                z = true;
            }
        }
        TextLayoutResult textLayoutResult4 = multiParagraphLayoutCacheP1.n;
        if (textLayoutResult4 == null) {
            j.m("You must call layoutWithConstraints first");
            return null;
        }
        long j3 = textLayoutResult4.c;
        textLayoutResult4.b.a.a();
        if (z) {
            DelegatableNodeKt.d(this, 2).n1();
            Function1 function1 = this.v;
            if (function1 != null) {
                function1.i(textLayoutResult4);
            }
            SelectionController selectionController = this.C;
            if (selectionController != null) {
                selectionController.i = StaticTextSelectionParams.a(selectionController.i, null, textLayoutResult4, 1);
            }
            this.D = MapsKt.g(new Pair(AlignmentLineKt.a, Integer.valueOf(MathKt.b(textLayoutResult4.d))), new Pair(AlignmentLineKt.b, Integer.valueOf(MathKt.b(textLayoutResult4.e))));
        }
        Function1 function2 = this.B;
        if (function2 != null) {
            function2.i(textLayoutResult4.f);
        }
        int i = (int) (j3 >> 32);
        int i2 = (int) (j3 & 4294967295L);
        final Placeable placeableV = measurable.v(LayoutUtilsKt.b(i, i2));
        Map map = this.D;
        map.getClass();
        return measureScope.V(i, i2, map, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.foundation.text.modifiers.TextAnnotatedStringNode$measure$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj) {
                Placeable.PlacementScope.d((Placeable.PlacementScope) obj, placeableV, 0, 0);
                return Unit.a;
            }
        });
    }
}
