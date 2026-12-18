package androidx.compose.material3;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\b\u0082\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/material3/BottomSheetScaffoldLayoutSlot;", "", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
final class BottomSheetScaffoldLayoutSlot {
    public static final BottomSheetScaffoldLayoutSlot f;
    public static final /* synthetic */ BottomSheetScaffoldLayoutSlot[] g;

    /* JADX INFO: Fake field, exist only in values array */
    BottomSheetScaffoldLayoutSlot EF0;

    static {
        BottomSheetScaffoldLayoutSlot bottomSheetScaffoldLayoutSlot = new BottomSheetScaffoldLayoutSlot("TopBar", 0);
        BottomSheetScaffoldLayoutSlot bottomSheetScaffoldLayoutSlot2 = new BottomSheetScaffoldLayoutSlot("Body", 1);
        BottomSheetScaffoldLayoutSlot bottomSheetScaffoldLayoutSlot3 = new BottomSheetScaffoldLayoutSlot("Sheet", 2);
        f = bottomSheetScaffoldLayoutSlot3;
        g = new BottomSheetScaffoldLayoutSlot[]{bottomSheetScaffoldLayoutSlot, bottomSheetScaffoldLayoutSlot2, bottomSheetScaffoldLayoutSlot3, new BottomSheetScaffoldLayoutSlot("Snackbar", 3)};
    }

    public static BottomSheetScaffoldLayoutSlot valueOf(String str) {
        return (BottomSheetScaffoldLayoutSlot) Enum.valueOf(BottomSheetScaffoldLayoutSlot.class, str);
    }

    public static BottomSheetScaffoldLayoutSlot[] values() {
        return (BottomSheetScaffoldLayoutSlot[]) g.clone();
    }
}
