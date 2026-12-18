package androidx.compose.material3;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.util.MathHelpersKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.ranges.ClosedFloatingPointRange;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;", "invoke"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
final class SliderKt$rangeSliderStartThumbSemantics$1 extends Lambda implements Function1<SemanticsPropertyReceiver, Unit> {
    public final /* synthetic */ boolean g;
    public final /* synthetic */ ClosedFloatingPointRange h;
    public final /* synthetic */ RangeSliderState i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SliderKt$rangeSliderStartThumbSemantics$1(boolean z, ClosedFloatingPointRange closedFloatingPointRange, RangeSliderState rangeSliderState) {
        super(1);
        this.g = z;
        this.h = closedFloatingPointRange;
        this.i = rangeSliderState;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object i(Object obj) {
        SemanticsPropertyReceiver semanticsPropertyReceiver = (SemanticsPropertyReceiver) obj;
        if (!this.g) {
            SemanticsPropertiesKt.e(semanticsPropertyReceiver);
        }
        final ClosedFloatingPointRange closedFloatingPointRange = this.h;
        final RangeSliderState rangeSliderState = this.i;
        SemanticsPropertiesKt.o(semanticsPropertyReceiver, new Function1<Float, Boolean>() { // from class: androidx.compose.material3.SliderKt$rangeSliderStartThumbSemantics$1.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj2) {
                int iD;
                float fFloatValue = ((Number) obj2).floatValue();
                ClosedFloatingPointRange closedFloatingPointRange2 = closedFloatingPointRange;
                float fB = RangesKt.b(fFloatValue, ((Number) closedFloatingPointRange2.b()).floatValue(), ((Number) closedFloatingPointRange2.c()).floatValue());
                RangeSliderState rangeSliderState2 = rangeSliderState;
                if (rangeSliderState2.d() > 0 && (iD = rangeSliderState2.d() + 1) >= 0) {
                    int i = 0;
                    float fAbs = fB;
                    while (true) {
                        float fA = MathHelpersKt.a(((Number) closedFloatingPointRange2.b()).floatValue(), ((Number) closedFloatingPointRange2.c()).floatValue(), i / (rangeSliderState2.d() + 1)) - fB;
                        if (Math.abs(fA) <= fAbs) {
                            fAbs = Math.abs(fA);
                        }
                        if (i == iD) {
                            break;
                        }
                        i++;
                    }
                }
                throw null;
            }
        });
        return Unit.a;
    }
}
