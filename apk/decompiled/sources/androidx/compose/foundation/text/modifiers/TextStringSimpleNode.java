package androidx.compose.foundation.text.modifiers;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.foundation.text.TextDelegateKt;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.StructuralEqualityPolicy;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.geometry.RectKt;
import androidx.compose.ui.geometry.SizeKt;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Canvas;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shadow;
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
import androidx.compose.ui.text.AndroidParagraph;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.MultiParagraph;
import androidx.compose.ui.text.MultiParagraphIntrinsics;
import androidx.compose.ui.text.ParagraphIntrinsics;
import androidx.compose.ui.text.SpanStyle;
import androidx.compose.ui.text.TextLayoutInput;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.IntSizeKt;
import androidx.compose.ui.unit.LayoutDirection;
import defpackage.j;
import defpackage.l;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.reflect.KProperty;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0001\u0005¨\u0006\u0006"}, d2 = {"Landroidx/compose/foundation/text/modifiers/TextStringSimpleNode;", "Landroidx/compose/ui/Modifier$Node;", "Landroidx/compose/ui/node/LayoutModifierNode;", "Landroidx/compose/ui/node/DrawModifierNode;", "Landroidx/compose/ui/node/SemanticsModifierNode;", "TextSubstitutionValue", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class TextStringSimpleNode extends Modifier.Node implements LayoutModifierNode, DrawModifierNode, SemanticsModifierNode {
    public ParagraphLayoutCache A;
    public Function1 B;
    public final ParcelableSnapshotMutableState C = SnapshotStateKt.e(null, StructuralEqualityPolicy.a);
    public String s;
    public TextStyle t;
    public FontFamily.Resolver u;
    public int v;
    public boolean w;
    public int x;
    public int y;
    public Map z;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @StabilityInferred
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/foundation/text/modifiers/TextStringSimpleNode$TextSubstitutionValue;", "", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    public static final /* data */ class TextSubstitutionValue {
        public final String a;
        public String b;
        public boolean c = false;
        public ParagraphLayoutCache d = null;

        public TextSubstitutionValue(String str, String str2) {
            this.a = str;
            this.b = str2;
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
            int iC = l.c(l.e(this.b, this.a.hashCode() * 31, 31), 31, this.c);
            ParagraphLayoutCache paragraphLayoutCache = this.d;
            return iC + (paragraphLayoutCache == null ? 0 : paragraphLayoutCache.hashCode());
        }

        public final String toString() {
            return "TextSubstitutionValue(original=" + this.a + ", substitution=" + this.b + ", isShowingSubstitution=" + this.c + ", layoutCache=" + this.d + ')';
        }
    }

    public TextStringSimpleNode(String str, TextStyle textStyle, FontFamily.Resolver resolver, int i, boolean z, int i2, int i3) {
        this.s = str;
        this.t = textStyle;
        this.u = resolver;
        this.v = i;
        this.w = z;
        this.x = i2;
        this.y = i3;
    }

    public final ParagraphLayoutCache N1() {
        if (this.A == null) {
            this.A = new ParagraphLayoutCache(this.s, this.t, this.u, this.v, this.w, this.x, this.y);
        }
        ParagraphLayoutCache paragraphLayoutCache = this.A;
        paragraphLayoutCache.getClass();
        return paragraphLayoutCache;
    }

    public final ParagraphLayoutCache O1(MeasureScope measureScope) {
        ParagraphLayoutCache paragraphLayoutCache;
        TextSubstitutionValue textSubstitutionValueP1 = P1();
        if (textSubstitutionValueP1 != null && textSubstitutionValueP1.c && (paragraphLayoutCache = textSubstitutionValueP1.d) != null) {
            paragraphLayoutCache.c(measureScope);
            return paragraphLayoutCache;
        }
        ParagraphLayoutCache paragraphLayoutCacheN1 = N1();
        paragraphLayoutCacheN1.c(measureScope);
        return paragraphLayoutCacheN1;
    }

    public final TextSubstitutionValue P1() {
        return (TextSubstitutionValue) this.C.getF();
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public final int b(LookaheadCapablePlaceable lookaheadCapablePlaceable, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return TextDelegateKt.a(O1(lookaheadCapablePlaceable).d(lookaheadCapablePlaceable.getF()).b());
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public final int e(LookaheadCapablePlaceable lookaheadCapablePlaceable, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return O1(lookaheadCapablePlaceable).a(i, lookaheadCapablePlaceable.getF());
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public final int i(LookaheadCapablePlaceable lookaheadCapablePlaceable, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return TextDelegateKt.a(O1(lookaheadCapablePlaceable).d(lookaheadCapablePlaceable.getF()).c());
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public final int j(LookaheadCapablePlaceable lookaheadCapablePlaceable, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return O1(lookaheadCapablePlaceable).a(i, lookaheadCapablePlaceable.getF());
    }

    @Override // androidx.compose.ui.node.SemanticsModifierNode
    public final void m1(SemanticsPropertyReceiver semanticsPropertyReceiver) {
        Function1<List<TextLayoutResult>, Boolean> function1 = this.B;
        if (function1 == null) {
            function1 = new Function1<List<TextLayoutResult>, Boolean>() { // from class: androidx.compose.foundation.text.modifiers.TextStringSimpleNode$applySemantics$1
                {
                    super(1);
                }

                /* JADX WARN: Code duplicated, block: B:4:0x0029  */
                @Override // kotlin.jvm.functions.Function1
                public final Object i(Object obj) {
                    Density density;
                    TextLayoutResult textLayoutResult;
                    List list = (List) obj;
                    TextStringSimpleNode textStringSimpleNode = this.g;
                    ParagraphLayoutCache paragraphLayoutCacheN1 = textStringSimpleNode.N1();
                    TextStyle textStyleE = TextStyle.e(textStringSimpleNode.t, Color.g, 0L, null, null, null, 0L, null, 0, 0L, 16777214);
                    LayoutDirection layoutDirection = paragraphLayoutCacheN1.o;
                    TextLayoutResult textLayoutResult2 = null;
                    if (layoutDirection == null || (density = paragraphLayoutCacheN1.i) == null) {
                        textLayoutResult = null;
                    } else {
                        AnnotatedString annotatedString = new AnnotatedString(6, paragraphLayoutCacheN1.a, null);
                        if (paragraphLayoutCacheN1.j == null || paragraphLayoutCacheN1.n == null) {
                            textLayoutResult = null;
                        } else {
                            long jB = Constraints.b(paragraphLayoutCacheN1.p, 0, 0, 0, 0, 10);
                            int i = paragraphLayoutCacheN1.f;
                            boolean z = paragraphLayoutCacheN1.e;
                            int i2 = paragraphLayoutCacheN1.d;
                            FontFamily.Resolver resolver = paragraphLayoutCacheN1.c;
                            EmptyList emptyList = EmptyList.f;
                            textLayoutResult = new TextLayoutResult(new TextLayoutInput(annotatedString, textStyleE, emptyList, i, z, i2, density, layoutDirection, resolver, jB), new MultiParagraph(new MultiParagraphIntrinsics(annotatedString, textStyleE, emptyList, density, resolver), jB, paragraphLayoutCacheN1.f, paragraphLayoutCacheN1.d == 2), paragraphLayoutCacheN1.l);
                        }
                    }
                    if (textLayoutResult != null) {
                        list.add(textLayoutResult);
                        textLayoutResult2 = textLayoutResult;
                    }
                    return Boolean.valueOf(textLayoutResult2 != null);
                }
            };
            this.B = function1;
        }
        AnnotatedString annotatedString = new AnnotatedString(6, this.s, null);
        KProperty[] kPropertyArr = SemanticsPropertiesKt.a;
        semanticsPropertyReceiver.b(SemanticsProperties.u, CollectionsKt.G(annotatedString));
        TextSubstitutionValue textSubstitutionValueP1 = P1();
        if (textSubstitutionValueP1 != null) {
            boolean z = textSubstitutionValueP1.c;
            SemanticsPropertyKey semanticsPropertyKey = SemanticsProperties.w;
            KProperty[] kPropertyArr2 = SemanticsPropertiesKt.a;
            KProperty kProperty = kPropertyArr2[13];
            Boolean boolValueOf = Boolean.valueOf(z);
            semanticsPropertyKey.getClass();
            semanticsPropertyReceiver.b(semanticsPropertyKey, boolValueOf);
            AnnotatedString annotatedString2 = new AnnotatedString(6, textSubstitutionValueP1.b, null);
            SemanticsPropertyKey semanticsPropertyKey2 = SemanticsProperties.v;
            KProperty kProperty2 = kPropertyArr2[12];
            semanticsPropertyKey2.getClass();
            semanticsPropertyReceiver.b(semanticsPropertyKey2, annotatedString2);
        }
        semanticsPropertyReceiver.b(SemanticsActions.i, new AccessibilityAction(null, new Function1<AnnotatedString, Boolean>() { // from class: androidx.compose.foundation.text.modifiers.TextStringSimpleNode$applySemantics$2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj) {
                String str = ((AnnotatedString) obj).f;
                TextStringSimpleNode textStringSimpleNode = this.g;
                TextStringSimpleNode.TextSubstitutionValue textSubstitutionValueP2 = textStringSimpleNode.P1();
                if (textSubstitutionValueP2 == null) {
                    TextStringSimpleNode.TextSubstitutionValue textSubstitutionValue = new TextStringSimpleNode.TextSubstitutionValue(textStringSimpleNode.s, str);
                    ParagraphLayoutCache paragraphLayoutCache = new ParagraphLayoutCache(str, textStringSimpleNode.t, textStringSimpleNode.u, textStringSimpleNode.v, textStringSimpleNode.w, textStringSimpleNode.x, textStringSimpleNode.y);
                    paragraphLayoutCache.c(textStringSimpleNode.N1().i);
                    textSubstitutionValue.d = paragraphLayoutCache;
                    textStringSimpleNode.C.setValue(textSubstitutionValue);
                } else if (!Intrinsics.a(str, textSubstitutionValueP2.b)) {
                    textSubstitutionValueP2.b = str;
                    ParagraphLayoutCache paragraphLayoutCache2 = textSubstitutionValueP2.d;
                    if (paragraphLayoutCache2 != null) {
                        TextStyle textStyle = textStringSimpleNode.t;
                        FontFamily.Resolver resolver = textStringSimpleNode.u;
                        int i = textStringSimpleNode.v;
                        boolean z2 = textStringSimpleNode.w;
                        int i2 = textStringSimpleNode.x;
                        int i3 = textStringSimpleNode.y;
                        paragraphLayoutCache2.a = str;
                        paragraphLayoutCache2.b = textStyle;
                        paragraphLayoutCache2.c = resolver;
                        paragraphLayoutCache2.d = i;
                        paragraphLayoutCache2.e = z2;
                        paragraphLayoutCache2.f = i2;
                        paragraphLayoutCache2.g = i3;
                        paragraphLayoutCache2.j = null;
                        paragraphLayoutCache2.n = null;
                        paragraphLayoutCache2.o = null;
                        paragraphLayoutCache2.q = -1;
                        paragraphLayoutCache2.r = -1;
                        paragraphLayoutCache2.p = Constraints.Companion.c(0, 0);
                        paragraphLayoutCache2.l = IntSizeKt.a(0, 0);
                        paragraphLayoutCache2.k = false;
                    }
                }
                DelegatableNodeKt.e(textStringSimpleNode).I();
                return Boolean.TRUE;
            }
        }));
        semanticsPropertyReceiver.b(SemanticsActions.j, new AccessibilityAction(null, new Function1<Boolean, Boolean>() { // from class: androidx.compose.foundation.text.modifiers.TextStringSimpleNode$applySemantics$3
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj) {
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                TextStringSimpleNode textStringSimpleNode = this.g;
                if (textStringSimpleNode.P1() == null) {
                    return Boolean.FALSE;
                }
                TextStringSimpleNode.TextSubstitutionValue textSubstitutionValueP2 = textStringSimpleNode.P1();
                if (textSubstitutionValueP2 != null) {
                    textSubstitutionValueP2.c = zBooleanValue;
                }
                DelegatableNodeKt.e(textStringSimpleNode).I();
                DelegatableNodeKt.e(textStringSimpleNode).H();
                DrawModifierNodeKt.a(textStringSimpleNode);
                return Boolean.TRUE;
            }
        }));
        semanticsPropertyReceiver.b(SemanticsActions.k, new AccessibilityAction(null, new Function0<Boolean>() { // from class: androidx.compose.foundation.text.modifiers.TextStringSimpleNode$applySemantics$4
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                TextStringSimpleNode textStringSimpleNode = this.g;
                textStringSimpleNode.C.setValue(null);
                DelegatableNodeKt.e(textStringSimpleNode).I();
                DelegatableNodeKt.e(textStringSimpleNode).H();
                DrawModifierNodeKt.a(textStringSimpleNode);
                return Boolean.TRUE;
            }
        }));
        SemanticsPropertiesKt.f(semanticsPropertyReceiver, function1);
    }

    @Override // androidx.compose.ui.node.DrawModifierNode
    public final void r(LayoutNodeDrawScope layoutNodeDrawScope) {
        if (this.r) {
            AndroidParagraph androidParagraph = N1().j;
            if (androidParagraph == null) {
                j.x("no paragraph");
                return;
            }
            Canvas canvasA = layoutNodeDrawScope.f.g.a();
            boolean z = N1().k;
            if (z) {
                Rect rectA = RectKt.a(Offset.b, SizeKt.a((int) (N1().l >> 32), (int) (N1().l & 4294967295L)));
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
                    androidParagraph.j(canvasA, brushE, this.t.a.a.getB(), shadow2, textDecoration2, drawStyle2);
                } else {
                    long jB = Color.g;
                    if (jB == jB) {
                        jB = this.t.b() != jB ? this.t.b() : Color.b;
                    }
                    androidParagraph.i(canvasA, jB, shadow2, textDecoration2, drawStyle2);
                }
            } finally {
                if (z) {
                    canvasA.r();
                }
            }
        }
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public final MeasureResult v(MeasureScope measureScope, Measurable measurable, long j) {
        long jA;
        ParagraphIntrinsics paragraphIntrinsics;
        ParagraphLayoutCache paragraphLayoutCacheO1 = O1(measureScope);
        LayoutDirection f = measureScope.getF();
        boolean z = true;
        if (paragraphLayoutCacheO1.g > 1) {
            MinLinesConstrainer minLinesConstrainer = paragraphLayoutCacheO1.m;
            TextStyle textStyle = paragraphLayoutCacheO1.b;
            Density density = paragraphLayoutCacheO1.i;
            density.getClass();
            MinLinesConstrainer minLinesConstrainerA = MinLinesConstrainer.Companion.a(minLinesConstrainer, f, textStyle, density, paragraphLayoutCacheO1.c);
            paragraphLayoutCacheO1.m = minLinesConstrainerA;
            jA = minLinesConstrainerA.a(j, paragraphLayoutCacheO1.g);
        } else {
            jA = j;
        }
        AndroidParagraph androidParagraph = paragraphLayoutCacheO1.j;
        boolean z2 = false;
        if (androidParagraph == null || (paragraphIntrinsics = paragraphLayoutCacheO1.n) == null || paragraphIntrinsics.a() || f != paragraphLayoutCacheO1.o || (!Constraints.c(jA, paragraphLayoutCacheO1.p) && (Constraints.i(jA) != Constraints.i(paragraphLayoutCacheO1.p) || Constraints.h(jA) < androidParagraph.d() || androidParagraph.d.b))) {
            AndroidParagraph androidParagraphB = paragraphLayoutCacheO1.b(jA, f);
            paragraphLayoutCacheO1.p = jA;
            long jC = ConstraintsKt.c(jA, IntSizeKt.a(TextDelegateKt.a(androidParagraphB.g()), TextDelegateKt.a(androidParagraphB.d())));
            paragraphLayoutCacheO1.l = jC;
            if (paragraphLayoutCacheO1.d != 3 && (((int) (jC >> 32)) < androidParagraphB.g() || ((int) (jC & 4294967295L)) < androidParagraphB.d())) {
                z2 = true;
            }
            paragraphLayoutCacheO1.k = z2;
            paragraphLayoutCacheO1.j = androidParagraphB;
        } else {
            if (!Constraints.c(jA, paragraphLayoutCacheO1.p)) {
                AndroidParagraph androidParagraph2 = paragraphLayoutCacheO1.j;
                androidParagraph2.getClass();
                long jC2 = ConstraintsKt.c(jA, IntSizeKt.a(TextDelegateKt.a(Math.min(androidParagraph2.a.i.b(), androidParagraph2.g())), TextDelegateKt.a(androidParagraph2.d())));
                paragraphLayoutCacheO1.l = jC2;
                if (paragraphLayoutCacheO1.d == 3 || (((int) (jC2 >> 32)) >= androidParagraph2.g() && ((int) (jC2 & 4294967295L)) >= androidParagraph2.d())) {
                    z = false;
                }
                paragraphLayoutCacheO1.k = z;
                paragraphLayoutCacheO1.p = jA;
            }
            z = false;
        }
        ParagraphIntrinsics paragraphIntrinsics2 = paragraphLayoutCacheO1.n;
        if (paragraphIntrinsics2 != null) {
            paragraphIntrinsics2.a();
        }
        AndroidParagraph androidParagraph3 = paragraphLayoutCacheO1.j;
        androidParagraph3.getClass();
        long j2 = paragraphLayoutCacheO1.l;
        if (z) {
            DelegatableNodeKt.d(this, 2).n1();
            Map linkedHashMap = this.z;
            if (linkedHashMap == null) {
                linkedHashMap = new LinkedHashMap(2);
            }
            linkedHashMap.put(AlignmentLineKt.a, Integer.valueOf(MathKt.b(androidParagraph3.c())));
            linkedHashMap.put(AlignmentLineKt.b, Integer.valueOf(MathKt.b(androidParagraph3.f())));
            this.z = linkedHashMap;
        }
        int i = (int) (j2 >> 32);
        int i2 = (int) (j2 & 4294967295L);
        final Placeable placeableV = measurable.v(LayoutUtilsKt.b(i, i2));
        Map map = this.z;
        map.getClass();
        return measureScope.V(i, i2, map, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.foundation.text.modifiers.TextStringSimpleNode$measure$1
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
