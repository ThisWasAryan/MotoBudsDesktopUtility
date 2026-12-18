package androidx.compose.ui.graphics;

import android.graphics.Shader;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.Immutable;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.geometry.SizeKt;
import defpackage.l;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Immutable
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/ui/graphics/RadialGradient;", "Landroidx/compose/ui/graphics/ShaderBrush;", "ui-graphics_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
public final class RadialGradient extends ShaderBrush {
    @Override // androidx.compose.ui.graphics.ShaderBrush
    public final Shader b(long j) {
        float fE;
        float fD;
        if (OffsetKt.d(0L)) {
            long jB = SizeKt.b(j);
            float fD2 = Offset.d(jB);
            fE = Offset.e(jB);
            fD = fD2;
        } else {
            fD = Offset.d(0L) == Float.POSITIVE_INFINITY ? Size.d(j) : Offset.d(0L);
            fE = Offset.e(0L) == Float.POSITIVE_INFINITY ? Size.b(j) : Offset.e(0L);
        }
        OffsetKt.a(fD, fE);
        AndroidShader_androidKt.a(null, null);
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof RadialGradient) && Offset.b(0L, 0L);
    }

    public final int hashCode() {
        throw null;
    }

    public final String toString() {
        String str;
        String str2 = "";
        if (OffsetKt.c(0L)) {
            str = "center=" + ((Object) Offset.i(0L)) + ", ";
        } else {
            str = "";
        }
        if (!Float.isInfinite(0.0f) && !Float.isNaN(0.0f)) {
            str2 = "radius=0.0, ";
        }
        return l.l("RadialGradient(colors=null, stops=null, ", str, str2, "tileMode=Clamp)");
    }
}
