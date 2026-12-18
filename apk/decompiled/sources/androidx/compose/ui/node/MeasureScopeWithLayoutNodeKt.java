package androidx.compose.ui.node;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.ui.layout.IntrinsicMeasureScope;
import defpackage.j;
import defpackage.y5;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ui_release"}, k = 2, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class MeasureScopeWithLayoutNodeKt {

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    public /* synthetic */ class WhenMappings {
        static {
            int[] iArr = new int[LayoutNode.LayoutState.values().length];
            try {
                iArr[1] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[3] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[0] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[2] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[4] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public static final ArrayList a(IntrinsicMeasureScope intrinsicMeasureScope) {
        intrinsicMeasureScope.getClass();
        LayoutNode n = ((MeasureScopeWithLayoutNode) intrinsicMeasureScope).getN();
        boolean zB = b(n);
        List listW = n.w();
        ArrayList arrayList = new ArrayList(listW.size());
        int size = listW.size();
        for (int i = 0; i < size; i++) {
            LayoutNode layoutNode = (LayoutNode) listW.get(i);
            arrayList.add(zB ? layoutNode.s() : layoutNode.t());
        }
        return arrayList;
    }

    public static final boolean b(LayoutNode layoutNode) {
        int iOrdinal = layoutNode.G.c.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal != 1) {
                if (iOrdinal != 2) {
                    if (iOrdinal != 3) {
                        if (iOrdinal != 4) {
                            y5.d();
                            return false;
                        }
                        LayoutNode layoutNodeZ = layoutNode.z();
                        if (layoutNodeZ != null) {
                            return b(layoutNodeZ);
                        }
                        j.x("no parent for idle node");
                        return false;
                    }
                }
            }
            return true;
        }
        return false;
    }
}
