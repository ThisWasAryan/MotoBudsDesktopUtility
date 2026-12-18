package androidx.compose.material3;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.Stable;
import androidx.compose.ui.unit.Dp;
import defpackage.e3;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Stable
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0017\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/material3/FloatingActionButtonElevation;", "", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public class FloatingActionButtonElevation {
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && (obj instanceof FloatingActionButtonElevation) && Dp.a(6.0f, 6.0f) && Dp.a(6.0f, 6.0f) && Dp.a(6.0f, 6.0f)) {
            return Dp.a(8.0f, 8.0f);
        }
        return false;
    }

    public final int hashCode() {
        return Float.hashCode(8.0f) + e3.b(6.0f, e3.b(6.0f, Float.hashCode(6.0f) * 31, 31), 31);
    }
}
