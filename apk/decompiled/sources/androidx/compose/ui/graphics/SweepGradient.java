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
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/ui/graphics/SweepGradient;", "Landroidx/compose/ui/graphics/ShaderBrush;", "ui-graphics_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
public final class SweepGradient extends ShaderBrush {
    @Override // androidx.compose.ui.graphics.ShaderBrush
    public final Shader b(long j) {
        if (OffsetKt.d(0L)) {
            SizeKt.b(j);
        } else {
            OffsetKt.a(Offset.d(0L) == Float.POSITIVE_INFINITY ? Size.d(j) : Offset.d(0L), Offset.e(0L) == Float.POSITIVE_INFINITY ? Size.b(j) : Offset.e(0L));
        }
        AndroidShader_androidKt.a(null, null);
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof SweepGradient) && Offset.b(0L, 0L);
    }

    public final int hashCode() {
        int i = Offset.e;
        Long.hashCode(0L);
        throw null;
    }

    public final String toString() {
        String str;
        if (OffsetKt.c(0L)) {
            str = "center=" + ((Object) Offset.i(0L)) + ", ";
        } else {
            str = "";
        }
        return l.k("SweepGradient(", str, "colors=null, stops=null)");
    }
}
