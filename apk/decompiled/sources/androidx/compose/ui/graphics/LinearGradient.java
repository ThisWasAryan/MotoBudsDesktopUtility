package androidx.compose.ui.graphics;

import android.graphics.Shader;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.Immutable;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.geometry.Size;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Immutable
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/ui/graphics/LinearGradient;", "Landroidx/compose/ui/graphics/ShaderBrush;", "ui-graphics_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
public final class LinearGradient extends ShaderBrush {
    @Override // androidx.compose.ui.graphics.ShaderBrush
    public final Shader b(long j) {
        float fD = Offset.d(0L) == Float.POSITIVE_INFINITY ? Size.d(j) : Offset.d(0L);
        float fB = Offset.e(0L) == Float.POSITIVE_INFINITY ? Size.b(j) : Offset.e(0L);
        float fD2 = Offset.d(0L) == Float.POSITIVE_INFINITY ? Size.d(j) : Offset.d(0L);
        float fB2 = Offset.e(0L) == Float.POSITIVE_INFINITY ? Size.b(j) : Offset.e(0L);
        long jA = OffsetKt.a(fD, fB);
        long jA2 = OffsetKt.a(fD2, fB2);
        AndroidShader_androidKt.a(null, null);
        Offset.d(jA);
        Offset.e(jA);
        Offset.d(jA2);
        Offset.e(jA2);
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof LinearGradient) && Intrinsics.a(null, null) && Intrinsics.a(null, null) && Offset.b(0L, 0L) && Offset.b(0L, 0L);
    }

    public final int hashCode() {
        throw null;
    }

    public final String toString() {
        String str;
        String str2 = "";
        if (OffsetKt.b(0L)) {
            str = "start=" + ((Object) Offset.i(0L)) + ", ";
        } else {
            str = "";
        }
        if (OffsetKt.b(0L)) {
            str2 = "end=" + ((Object) Offset.i(0L)) + ", ";
        }
        return "LinearGradient(colors=" + ((Object) null) + ", stops=" + ((Object) null) + ", " + str + str2 + "tileMode=Clamp)";
    }
}
