package androidx.compose.ui.layout;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.ui.Modifier;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ui_release"}, k = 2, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
public final class LayoutIdKt {
    public static final Object a(Measurable measurable) {
        Object objB = measurable.b();
        LayoutIdParentData layoutIdParentData = objB instanceof LayoutIdParentData ? (LayoutIdParentData) objB : null;
        if (layoutIdParentData != null) {
            return layoutIdParentData.getS();
        }
        return null;
    }

    public static final Modifier b(Modifier modifier, Object obj) {
        return modifier.K(new LayoutIdElement(obj));
    }
}
