package androidx.compose.foundation.text;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.ui.layout.LayoutModifier;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.input.TransformedText;
import androidx.compose.ui.unit.Constraints;
import defpackage.l;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.EmptyMap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/foundation/text/VerticalScrollLayoutModifier;", "Landroidx/compose/ui/layout/LayoutModifier;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
final /* data */ class VerticalScrollLayoutModifier implements LayoutModifier {
    public final TextFieldScrollerPosition f;
    public final int g;
    public final TransformedText h;
    public final Function0 i;

    public VerticalScrollLayoutModifier(TextFieldScrollerPosition textFieldScrollerPosition, int i, TransformedText transformedText, Function0 function0) {
        this.f = textFieldScrollerPosition;
        this.g = i;
        this.h = transformedText;
        this.i = function0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof VerticalScrollLayoutModifier) {
            VerticalScrollLayoutModifier verticalScrollLayoutModifier = (VerticalScrollLayoutModifier) obj;
            return Intrinsics.a(this.f, verticalScrollLayoutModifier.f) && this.g == verticalScrollLayoutModifier.g && this.h.equals(verticalScrollLayoutModifier.h) && this.i == verticalScrollLayoutModifier.i;
        }
        return false;
    }

    public final int hashCode() {
        return this.i.hashCode() + ((this.h.hashCode() + l.a(this.g, this.f.hashCode() * 31, 31)) * 31);
    }

    public final String toString() {
        return "VerticalScrollLayoutModifier(scrollerPosition=" + this.f + ", cursorOffset=" + this.g + ", transformedText=" + this.h + ", textLayoutResultProvider=" + this.i + ')';
    }

    @Override // androidx.compose.ui.layout.LayoutModifier
    public final MeasureResult v(final MeasureScope measureScope, Measurable measurable, long j) {
        final Placeable placeableV = measurable.v(Constraints.b(j, 0, 0, 0, Integer.MAX_VALUE, 7));
        final int iMin = Math.min(placeableV.g, Constraints.h(j));
        return measureScope.V(placeableV.f, iMin, EmptyMap.f, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.foundation.text.VerticalScrollLayoutModifier$measure$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj) {
                Placeable.PlacementScope placementScope = (Placeable.PlacementScope) obj;
                VerticalScrollLayoutModifier verticalScrollLayoutModifier = this;
                int i = verticalScrollLayoutModifier.g;
                TextFieldScrollerPosition textFieldScrollerPosition = verticalScrollLayoutModifier.f;
                TransformedText transformedText = verticalScrollLayoutModifier.h;
                TextLayoutResultProxy textLayoutResultProxyD = ((CoreTextFieldKt$CoreTextField$5$1$coreTextFieldModifier$1) verticalScrollLayoutModifier.i).g.d();
                TextLayoutResult textLayoutResult = textLayoutResultProxyD != null ? textLayoutResultProxyD.a : null;
                Placeable placeable = placeableV;
                textFieldScrollerPosition.a(Orientation.f, TextFieldScrollKt.a(measureScope, i, transformedText, textLayoutResult, false, placeable.f), iMin, placeable.g);
                Placeable.PlacementScope.g(placementScope, placeable, 0, MathKt.b(-textFieldScrollerPosition.a.d()));
                return Unit.a;
            }
        });
    }
}
