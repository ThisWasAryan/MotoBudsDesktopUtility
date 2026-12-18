package androidx.window.layout.adapter.extensions;

import android.content.Context;
import android.graphics.Rect;
import android.os.Build;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.window.core.Bounds;
import androidx.window.extensions.layout.FoldingFeature;
import androidx.window.layout.HardwareFoldingFeature;
import androidx.window.layout.WindowLayoutInfo;
import androidx.window.layout.WindowMetrics;
import androidx.window.layout.WindowMetricsCalculatorCompat;
import androidx.window.layout.util.WindowMetricsCompatHelperApi30Impl;
import androidx.window.layout.util.WindowMetricsCompatHelperApi34Impl;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/window/layout/adapter/extensions/ExtensionsWindowLayoutInfoAdapter;", "", "window_release"}, k = 1, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class ExtensionsWindowLayoutInfoAdapter {
    public static HardwareFoldingFeature a(WindowMetrics windowMetrics, FoldingFeature foldingFeature) {
        HardwareFoldingFeature.Type type;
        androidx.window.layout.FoldingFeature.State state;
        windowMetrics.getClass();
        int type2 = foldingFeature.getType();
        if (type2 == 1) {
            type = HardwareFoldingFeature.Type.b;
        } else {
            if (type2 != 2) {
                return null;
            }
            type = HardwareFoldingFeature.Type.c;
        }
        int state2 = foldingFeature.getState();
        if (state2 == 1) {
            state = androidx.window.layout.FoldingFeature.State.b;
        } else {
            if (state2 != 2) {
                return null;
            }
            state = androidx.window.layout.FoldingFeature.State.c;
        }
        Rect bounds = foldingFeature.getBounds();
        bounds.getClass();
        Bounds bounds2 = new Bounds(bounds);
        Rect rectC = windowMetrics.a.c();
        if (bounds2.a() == 0 && bounds2.b() == 0) {
            return null;
        }
        if (bounds2.b() != rectC.width() && bounds2.a() != rectC.height()) {
            return null;
        }
        if (bounds2.b() < rectC.width() && bounds2.a() < rectC.height()) {
            return null;
        }
        if (bounds2.b() == rectC.width() && bounds2.a() == rectC.height()) {
            return null;
        }
        Rect bounds3 = foldingFeature.getBounds();
        bounds3.getClass();
        return new HardwareFoldingFeature(new Bounds(bounds3), type, state);
    }

    public static WindowLayoutInfo b(Context context, androidx.window.extensions.layout.WindowLayoutInfo windowLayoutInfo) {
        windowLayoutInfo.getClass();
        return c((Build.VERSION.SDK_INT >= 34 ? WindowMetricsCompatHelperApi34Impl.a : WindowMetricsCompatHelperApi30Impl.a).a(context, new WindowMetricsCalculatorCompat().b), windowLayoutInfo);
    }

    public static WindowLayoutInfo c(WindowMetrics windowMetrics, androidx.window.extensions.layout.WindowLayoutInfo windowLayoutInfo) {
        HardwareFoldingFeature hardwareFoldingFeatureA;
        windowMetrics.getClass();
        windowLayoutInfo.getClass();
        List<FoldingFeature> displayFeatures = windowLayoutInfo.getDisplayFeatures();
        displayFeatures.getClass();
        ArrayList arrayList = new ArrayList();
        for (FoldingFeature foldingFeature : displayFeatures) {
            if (foldingFeature instanceof FoldingFeature) {
                foldingFeature.getClass();
                hardwareFoldingFeatureA = a(windowMetrics, foldingFeature);
            } else {
                hardwareFoldingFeatureA = null;
            }
            if (hardwareFoldingFeatureA != null) {
                arrayList.add(hardwareFoldingFeatureA);
            }
        }
        return new WindowLayoutInfo(arrayList);
    }
}
