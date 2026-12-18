package androidx.compose.ui.layout;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.Immutable;
import defpackage.j;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\b\u0087@\u0018\u00002\u00020\u0001:\u0001\u0002\u0088\u0001\u0003\u0092\u0001\u00020\u0004¨\u0006\u0005"}, d2 = {"Landroidx/compose/ui/layout/ScaleFactor;", "", "Companion", "packedValue", "", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@Immutable
@JvmInline
@SourceDebugExtension
public final class ScaleFactor {
    public static final long a = ScaleFactorKt.a(Float.NaN, Float.NaN);
    public static final /* synthetic */ int b = 0;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/ui/layout/ScaleFactor$Companion;", "", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    public final boolean equals(Object obj) {
        return obj instanceof ScaleFactor;
    }

    public final int hashCode() {
        return Long.hashCode(0L);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ScaleFactor(");
        long j = a;
        if (0 == j) {
            j.m("ScaleFactor is unspecified");
            return null;
        }
        float fIntBitsToFloat = Float.intBitsToFloat(0) * 10.0f;
        int i = (int) fIntBitsToFloat;
        if (fIntBitsToFloat - i >= 0.5f) {
            i++;
        }
        sb.append(i / 10.0f);
        sb.append(", ");
        if (0 == j) {
            j.m("ScaleFactor is unspecified");
            return null;
        }
        float fIntBitsToFloat2 = Float.intBitsToFloat(0) * 10.0f;
        int i2 = (int) fIntBitsToFloat2;
        if (fIntBitsToFloat2 - i2 >= 0.5f) {
            i2++;
        }
        sb.append(i2 / 10.0f);
        sb.append(')');
        return sb.toString();
    }
}
