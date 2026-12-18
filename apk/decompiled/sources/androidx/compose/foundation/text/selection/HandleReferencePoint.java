package androidx.compose.foundation.text.selection;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\b\u0080\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/foundation/text/selection/HandleReferencePoint;", "", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
public final class HandleReferencePoint {
    public static final HandleReferencePoint f;
    public static final HandleReferencePoint g;
    public static final HandleReferencePoint h;
    public static final /* synthetic */ HandleReferencePoint[] i;

    static {
        HandleReferencePoint handleReferencePoint = new HandleReferencePoint("TopLeft", 0);
        f = handleReferencePoint;
        HandleReferencePoint handleReferencePoint2 = new HandleReferencePoint("TopRight", 1);
        g = handleReferencePoint2;
        HandleReferencePoint handleReferencePoint3 = new HandleReferencePoint("TopMiddle", 2);
        h = handleReferencePoint3;
        i = new HandleReferencePoint[]{handleReferencePoint, handleReferencePoint2, handleReferencePoint3};
    }

    public static HandleReferencePoint valueOf(String str) {
        return (HandleReferencePoint) Enum.valueOf(HandleReferencePoint.class, str);
    }

    public static HandleReferencePoint[] values() {
        return (HandleReferencePoint[]) i.clone();
    }
}
