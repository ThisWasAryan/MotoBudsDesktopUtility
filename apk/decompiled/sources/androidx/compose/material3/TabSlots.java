package androidx.compose.material3;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\b\u0082\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/material3/TabSlots;", "", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
final class TabSlots {
    public static final TabSlots f;
    public static final TabSlots g;
    public static final TabSlots h;
    public static final /* synthetic */ TabSlots[] i;

    static {
        TabSlots tabSlots = new TabSlots("Tabs", 0);
        f = tabSlots;
        TabSlots tabSlots2 = new TabSlots("Divider", 1);
        g = tabSlots2;
        TabSlots tabSlots3 = new TabSlots("Indicator", 2);
        h = tabSlots3;
        i = new TabSlots[]{tabSlots, tabSlots2, tabSlots3};
    }

    public static TabSlots valueOf(String str) {
        return (TabSlots) Enum.valueOf(TabSlots.class, str);
    }

    public static TabSlots[] values() {
        return (TabSlots[]) i.clone();
    }
}
