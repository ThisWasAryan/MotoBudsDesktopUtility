package androidx.compose.material3;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\b\u0082\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/material3/RangeSliderComponents;", "", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
final class RangeSliderComponents {
    public static final RangeSliderComponents f;
    public static final RangeSliderComponents g;
    public static final RangeSliderComponents h;
    public static final /* synthetic */ RangeSliderComponents[] i;

    static {
        RangeSliderComponents rangeSliderComponents = new RangeSliderComponents("ENDTHUMB", 0);
        f = rangeSliderComponents;
        RangeSliderComponents rangeSliderComponents2 = new RangeSliderComponents("STARTTHUMB", 1);
        g = rangeSliderComponents2;
        RangeSliderComponents rangeSliderComponents3 = new RangeSliderComponents("TRACK", 2);
        h = rangeSliderComponents3;
        i = new RangeSliderComponents[]{rangeSliderComponents, rangeSliderComponents2, rangeSliderComponents3};
    }

    public static RangeSliderComponents valueOf(String str) {
        return (RangeSliderComponents) Enum.valueOf(RangeSliderComponents.class, str);
    }

    public static RangeSliderComponents[] values() {
        return (RangeSliderComponents[]) i.clone();
    }
}
