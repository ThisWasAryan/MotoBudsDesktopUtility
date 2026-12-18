package androidx.compose.material3;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.Composer;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
final class SliderKt$RangeSlider$16 extends Lambda implements Function3<RangeSliderState, Composer, Integer, Unit> {
    @Override // kotlin.jvm.functions.Function3
    public final Object g(Object obj, Object obj2, Object obj3) {
        RangeSliderState rangeSliderState = (RangeSliderState) obj;
        Composer composer = (Composer) obj2;
        int iIntValue = ((Number) obj3).intValue();
        if ((iIntValue & 6) == 0) {
            iIntValue |= composer.I(rangeSliderState) ? 4 : 2;
        }
        if ((iIntValue & 19) == 18 && composer.r()) {
            composer.v();
        } else {
            SliderDefaults.a.b(rangeSliderState, null, null, false, composer, (iIntValue & 14) | 24576);
        }
        return Unit.a;
    }
}
