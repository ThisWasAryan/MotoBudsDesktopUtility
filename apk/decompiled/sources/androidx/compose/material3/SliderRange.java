package androidx.compose.material3;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.Immutable;
import defpackage.j;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\b\u0081@\u0018\u00002\u00020\u0001:\u0001\u0002\u0088\u0001\u0003\u0092\u0001\u00020\u0004¨\u0006\u0005"}, d2 = {"Landroidx/compose/material3/SliderRange;", "", "Companion", "packedValue", "", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@Immutable
@JvmInline
@SourceDebugExtension
public final class SliderRange {
    public static final long a = SliderKt.f(Float.NaN, Float.NaN);
    public static final /* synthetic */ int b = 0;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/material3/SliderRange$Companion;", "", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    public final boolean equals(Object obj) {
        return (obj instanceof SliderRange) && 0 == 0;
    }

    public final int hashCode() {
        return Long.hashCode(0L);
    }

    public final String toString() {
        float fIntBitsToFloat;
        float f = SliderKt.b;
        long j = a;
        if (0 == j) {
            return "FloatRange.Unspecified";
        }
        StringBuilder sb = new StringBuilder();
        float fIntBitsToFloat2 = 0.0f;
        if (0 != j) {
            fIntBitsToFloat = Float.intBitsToFloat((int) (0 >> 32));
        } else {
            j.m("SliderRange is unspecified");
            fIntBitsToFloat = 0.0f;
        }
        sb.append(fIntBitsToFloat);
        sb.append("..");
        if (0 != j) {
            fIntBitsToFloat2 = Float.intBitsToFloat((int) (0 & 4294967295L));
        } else {
            j.m("SliderRange is unspecified");
        }
        sb.append(fIntBitsToFloat2);
        return sb.toString();
    }
}
