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
import androidx.compose.ui.unit.LayoutDirection;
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
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/foundation/text/HorizontalScrollLayoutModifier;", "Landroidx/compose/ui/layout/LayoutModifier;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
final /* data */ class HorizontalScrollLayoutModifier implements LayoutModifier {
    public final TextFieldScrollerPosition f;
    public final int g;
    public final TransformedText h;
    public final Function0 i;

    public HorizontalScrollLayoutModifier(TextFieldScrollerPosition textFieldScrollerPosition, int i, TransformedText transformedText, Function0 function0) {
        this.f = textFieldScrollerPosition;
        this.g = i;
        this.h = transformedText;
        this.i = function0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof HorizontalScrollLayoutModifier) {
            HorizontalScrollLayoutModifier horizontalScrollLayoutModifier = (HorizontalScrollLayoutModifier) obj;
            return Intrinsics.a(this.f, horizontalScrollLayoutModifier.f) && this.g == horizontalScrollLayoutModifier.g && this.h.equals(horizontalScrollLayoutModifier.h) && this.i == horizontalScrollLayoutModifier.i;
        }
        return false;
    }

    public final int hashCode() {
        return this.i.hashCode() + ((this.h.hashCode() + l.a(this.g, this.f.hashCode() * 31, 31)) * 31);
    }

    public final String toString() {
        return "HorizontalScrollLayoutModifier(scrollerPosition=" + this.f + ", cursorOffset=" + this.g + ", transformedText=" + this.h + ", textLayoutResultProvider=" + this.i + ')';
    }

    @Override // androidx.compose.ui.layout.LayoutModifier
    public final MeasureResult v(final MeasureScope measureScope, Measurable measurable, long j) {
        long j2;
        if (measurable.u(Constraints.h(j)) < Constraints.i(j)) {
            j2 = j;
        } else {
            j2 = j;
            j = Constraints.b(j2, 0, Integer.MAX_VALUE, 0, 0, 13);
        }
        final Placeable placeableV = measurable.v(j);
        final int iMin = Math.min(placeableV.f, Constraints.i(j2));
        return measureScope.V(iMin, placeableV.g, EmptyMap.f, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.foundation.text.HorizontalScrollLayoutModifier$measure$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj) {
                Placeable.PlacementScope placementScope = (Placeable.PlacementScope) obj;
                HorizontalScrollLayoutModifier horizontalScrollLayoutModifier = this;
                int i = horizontalScrollLayoutModifier.g;
                TextFieldScrollerPosition textFieldScrollerPosition = horizontalScrollLayoutModifier.f;
                TransformedText transformedText = horizontalScrollLayoutModifier.h;
                TextLayoutResultProxy textLayoutResultProxyD = ((CoreTextFieldKt$CoreTextField$5$1$coreTextFieldModifier$1) horizontalScrollLayoutModifier.i).g.d();
                TextLayoutResult textLayoutResult = textLayoutResultProxyD != null ? textLayoutResultProxyD.a : null;
                MeasureScope measureScope2 = measureScope;
                boolean z = measureScope2.getF() == LayoutDirection.g;
                Placeable placeable = placeableV;
                textFieldScrollerPosition.a(Orientation.g, TextFieldScrollKt.a(measureScope2, i, transformedText, textLayoutResult, z, placeable.f), iMin, placeable.f);
                Placeable.PlacementScope.g(placementScope, placeable, MathKt.b(-textFieldScrollerPosition.a.d()), 0);
                return Unit.a;
            }
        });
    }
}
