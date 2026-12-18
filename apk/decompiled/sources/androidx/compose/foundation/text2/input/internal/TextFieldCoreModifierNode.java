package androidx.compose.foundation.text2.input.internal;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimatableKt;
import androidx.compose.animation.core.InfiniteRepeatableSpec;
import androidx.compose.foundation.Magnifier_androidKt;
import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.foundation.text.selection.TextSelectionColors;
import androidx.compose.foundation.text.selection.TextSelectionColorsKt;
import androidx.compose.foundation.text2.input.TextFieldCharSequence;
import androidx.compose.foundation.text2.input.internal.selection.TextFieldMagnifierNode;
import androidx.compose.foundation.text2.input.internal.selection.TextFieldMagnifierNodeImpl28;
import androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScope;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.CompositionLocalConsumerModifierNode;
import androidx.compose.ui.node.CompositionLocalConsumerModifierNodeKt;
import androidx.compose.ui.node.DelegatingNode;
import androidx.compose.ui.node.DrawModifierNode;
import androidx.compose.ui.node.GlobalPositionAwareModifierNode;
import androidx.compose.ui.node.LayoutModifierNode;
import androidx.compose.ui.node.LayoutNodeDrawScope;
import androidx.compose.ui.node.NodeCoordinator;
import androidx.compose.ui.node.SemanticsModifierNode;
import androidx.compose.ui.semantics.SemanticsPropertyKey;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextPainter;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.EmptyMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Job;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u0006¨\u0006\u0007"}, d2 = {"Landroidx/compose/foundation/text2/input/internal/TextFieldCoreModifierNode;", "Landroidx/compose/ui/node/DelegatingNode;", "Landroidx/compose/ui/node/LayoutModifierNode;", "Landroidx/compose/ui/node/DrawModifierNode;", "Landroidx/compose/ui/node/CompositionLocalConsumerModifierNode;", "Landroidx/compose/ui/node/GlobalPositionAwareModifierNode;", "Landroidx/compose/ui/node/SemanticsModifierNode;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class TextFieldCoreModifierNode extends DelegatingNode implements LayoutModifierNode, DrawModifierNode, CompositionLocalConsumerModifierNode, GlobalPositionAwareModifierNode, SemanticsModifierNode {
    public ScrollState A;
    public Orientation B;
    public Job D;
    public TextRange E;
    public final TextFieldMagnifierNode G;
    public boolean u;
    public TextLayoutState v;
    public TransformedTextFieldState w;
    public TextFieldSelectionState x;
    public Brush y;
    public boolean z;
    public final Animatable C = AnimatableKt.a(0.0f);
    public Rect F = new Rect(-1.0f, -1.0f, -1.0f, -1.0f);

    public TextFieldCoreModifierNode(boolean z, TextLayoutState textLayoutState, TransformedTextFieldState transformedTextFieldState, TextFieldSelectionState textFieldSelectionState, Brush brush, boolean z2, ScrollState scrollState, Orientation orientation) {
        this.u = z;
        this.v = textLayoutState;
        this.w = transformedTextFieldState;
        this.x = textFieldSelectionState;
        this.y = brush;
        this.z = z2;
        this.A = scrollState;
        this.B = orientation;
        TransformedTextFieldState transformedTextFieldState2 = this.w;
        TextFieldSelectionState textFieldSelectionState2 = this.x;
        TextLayoutState textLayoutState2 = this.v;
        boolean z3 = this.u;
        SemanticsPropertyKey semanticsPropertyKey = Magnifier_androidKt.a;
        TextFieldMagnifierNodeImpl28 textFieldMagnifierNodeImpl28 = new TextFieldMagnifierNodeImpl28(transformedTextFieldState2, textFieldSelectionState2, textLayoutState2, z3);
        N1(textFieldMagnifierNodeImpl28);
        this.G = textFieldMagnifierNodeImpl28;
    }

    public static final int O1(TextFieldCoreModifierNode textFieldCoreModifierNode, long j) {
        TextRange textRange = textFieldCoreModifierNode.E;
        if (textRange != null) {
            int i = TextRange.c;
            int i2 = (int) (j & 4294967295L);
            long j2 = textRange.a;
            if (i2 == ((int) (j2 & 4294967295L))) {
                int i3 = (int) (j >> 32);
                if (i3 == ((int) (j2 >> 32))) {
                    return -1;
                }
                return i3;
            }
        }
        int i4 = TextRange.c;
        return (int) (j & 4294967295L);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0047  */
    public static final void P1(TextFieldCoreModifierNode textFieldCoreModifierNode, Rect rect, int i, int i2) {
        float f;
        textFieldCoreModifierNode.A.f(i2 - i);
        if (!textFieldCoreModifierNode.Q1() || rect == null) {
            return;
        }
        float f2 = rect.b;
        float f3 = rect.a;
        Rect rect2 = textFieldCoreModifierNode.F;
        if (f3 == rect2.a && f2 == rect2.b) {
            return;
        }
        boolean z = textFieldCoreModifierNode.B == Orientation.f;
        if (!z) {
            f2 = f3;
        }
        float f4 = z ? rect.d : rect.c;
        int iF = textFieldCoreModifierNode.A.a.f();
        float f5 = iF + i;
        if (f4 > f5) {
            f = f4 - f5;
        } else {
            float f6 = iF;
            if (f2 >= f6 || f4 - f2 <= i) {
                f = (f2 >= f6 || f4 - f2 > ((float) i)) ? 0.0f : f2 - f6;
            } else {
                f = f4 - f5;
            }
        }
        textFieldCoreModifierNode.F = rect;
        BuildersKt.c(textFieldCoreModifierNode.B1(), null, CoroutineStart.i, new TextFieldCoreModifierNode$updateScrollState$1(textFieldCoreModifierNode, f, null), 1);
    }

    public final boolean Q1() {
        if (!this.z || !this.u) {
            return false;
        }
        Brush brush = this.y;
        InfiniteRepeatableSpec infiniteRepeatableSpec = TextFieldCoreModifierKt.a;
        return ((brush instanceof SolidColor) && ((SolidColor) brush).a == Color.g) ? false : true;
    }

    @Override // androidx.compose.ui.node.SemanticsModifierNode
    public final void m1(SemanticsPropertyReceiver semanticsPropertyReceiver) {
        this.G.m1(semanticsPropertyReceiver);
    }

    @Override // androidx.compose.ui.node.DrawModifierNode
    public final void r(LayoutNodeDrawScope layoutNodeDrawScope) throws Throwable {
        CanvasDrawScope canvasDrawScope = layoutNodeDrawScope.f;
        layoutNodeDrawScope.v1();
        TextFieldCharSequence textFieldCharSequenceC = this.w.c();
        TextLayoutResult textLayoutResultB = this.v.b();
        if (textLayoutResultB == null) {
            return;
        }
        if (TextRange.c(textFieldCharSequenceC.getG())) {
            TextPainter.a(canvasDrawScope.g.a(), textLayoutResultB);
            Animatable animatable = this.C;
            if (((Number) animatable.d()).floatValue() > 0.0f && Q1()) {
                float fB = RangesKt.b(((Number) animatable.d()).floatValue(), 0.0f, 1.0f);
                if (fB != 0.0f) {
                    Rect rectL = this.x.l();
                    layoutNodeDrawScope.r1(this.y, OffsetKt.a((rectL.g() / 2.0f) + rectL.a, rectL.b), rectL.b(), rectL.g(), (432 & 64) != 0 ? 1.0f : fB);
                }
            }
        } else {
            long g = textFieldCharSequenceC.getG();
            int iF = TextRange.f(g);
            int iE = TextRange.e(g);
            if (iF != iE) {
                DrawScope.y(layoutNodeDrawScope, textLayoutResultB.n(iF, iE), ((TextSelectionColors) CompositionLocalConsumerModifierNodeKt.a(this, TextSelectionColorsKt.a)).b, 0.0f, null, 60);
            }
            TextPainter.a(canvasDrawScope.g.a(), textLayoutResultB);
        }
        this.G.r(layoutNodeDrawScope);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public final MeasureResult v(final MeasureScope measureScope, Measurable measurable, long j) {
        if (this.B == Orientation.f) {
            final Placeable placeableV = measurable.v(Constraints.b(j, 0, 0, 0, Integer.MAX_VALUE, 7));
            final int iMin = Math.min(placeableV.g, Constraints.h(j));
            return measureScope.V(placeableV.f, iMin, EmptyMap.f, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.foundation.text2.input.internal.TextFieldCoreModifierNode$measureVerticalScroll$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object i(Object obj) {
                    Rect rectA;
                    Placeable.PlacementScope placementScope = (Placeable.PlacementScope) obj;
                    TextFieldCoreModifierNode textFieldCoreModifierNode = this.g;
                    long g = textFieldCoreModifierNode.w.c().getG();
                    int iO1 = TextFieldCoreModifierNode.O1(textFieldCoreModifierNode, g);
                    Placeable placeable = placeableV;
                    if (iO1 >= 0) {
                        TextLayoutResult textLayoutResultB = textFieldCoreModifierNode.v.b();
                        MeasureScope measureScope2 = measureScope;
                        rectA = TextFieldCoreModifierKt.a(measureScope2, iO1, textLayoutResultB, measureScope2.getF() == LayoutDirection.g, placeable.f);
                    } else {
                        rectA = null;
                    }
                    TextFieldCoreModifierNode.P1(textFieldCoreModifierNode, rectA, iMin, placeable.g);
                    if (textFieldCoreModifierNode.u) {
                        textFieldCoreModifierNode.E = new TextRange(g);
                    }
                    Placeable.PlacementScope.g(placementScope, placeable, 0, -textFieldCoreModifierNode.A.a.f());
                    return Unit.a;
                }
            });
        }
        final Placeable placeableV2 = measurable.v(measurable.u(Constraints.h(j)) < Constraints.i(j) ? j : Constraints.b(j, 0, Integer.MAX_VALUE, 0, 0, 13));
        final int iMin2 = Math.min(placeableV2.f, Constraints.i(j));
        return measureScope.V(iMin2, placeableV2.g, EmptyMap.f, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.foundation.text2.input.internal.TextFieldCoreModifierNode$measureHorizontalScroll$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj) {
                Rect rectA;
                Placeable.PlacementScope placementScope = (Placeable.PlacementScope) obj;
                TextFieldCoreModifierNode textFieldCoreModifierNode = this.g;
                long g = textFieldCoreModifierNode.w.c().getG();
                int iO1 = TextFieldCoreModifierNode.O1(textFieldCoreModifierNode, g);
                Placeable placeable = placeableV2;
                if (iO1 >= 0) {
                    TextLayoutResult textLayoutResultB = textFieldCoreModifierNode.v.b();
                    MeasureScope measureScope2 = measureScope;
                    rectA = TextFieldCoreModifierKt.a(measureScope2, iO1, textLayoutResultB, measureScope2.getF() == LayoutDirection.g, placeable.f);
                } else {
                    rectA = null;
                }
                TextFieldCoreModifierNode.P1(textFieldCoreModifierNode, rectA, iMin2, placeable.f);
                if (textFieldCoreModifierNode.u) {
                    textFieldCoreModifierNode.E = new TextRange(g);
                }
                Placeable.PlacementScope.g(placementScope, placeable, -textFieldCoreModifierNode.A.a.f(), 0);
                return Unit.a;
            }
        });
    }

    @Override // androidx.compose.ui.node.GlobalPositionAwareModifierNode
    public final void x(NodeCoordinator nodeCoordinator) {
        this.v.e.setValue(nodeCoordinator);
        this.G.x(nodeCoordinator);
    }
}
