package androidx.compose.ui.graphics;

import androidx.compose.foundation.layout.WindowInsetsSides;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0014\n\u0000\b\u0087@\u0018\u00002\u00020\u0001\u0088\u0001\u0002\u0092\u0001\u00020\u0003¨\u0006\u0004"}, d2 = {"Landroidx/compose/ui/graphics/ColorMatrix;", "", "values", "", "ui-graphics_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@JvmInline
@SourceDebugExtension
public final class ColorMatrix {
    public final boolean equals(Object obj) {
        return (obj instanceof ColorMatrix) && Intrinsics.a(null, null);
    }

    public final int hashCode() {
        return Arrays.hashCode((float[]) null);
    }

    public final String toString() {
        return "ColorMatrix(values=" + Arrays.toString((float[]) null) + ')';
    }
}
