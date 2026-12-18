package androidx.compose.material3;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.Immutable;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.state.ToggleableState;
import defpackage.l;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Immutable
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/material3/CheckboxColors;", "", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class CheckboxColors {

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    public /* synthetic */ class WhenMappings {
        static {
            int[] iArr = new int[ToggleableState.values().length];
            try {
                iArr[0] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[2] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[1] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof CheckboxColors)) {
            return false;
        }
        return Color.c(0L, 0L) && Color.c(0L, 0L) && Color.c(0L, 0L) && Color.c(0L, 0L) && Color.c(0L, 0L) && Color.c(0L, 0L) && Color.c(0L, 0L) && Color.c(0L, 0L) && Color.c(0L, 0L) && Color.c(0L, 0L) && Color.c(0L, 0L) && Color.c(0L, 0L);
    }

    public final int hashCode() {
        int i = Color.h;
        return Long.hashCode(0L) + l.b(l.b(l.b(l.b(l.b(l.b(l.b(l.b(l.b(l.b(Long.hashCode(0L) * 31, 31, 0L), 31, 0L), 31, 0L), 31, 0L), 31, 0L), 31, 0L), 31, 0L), 31, 0L), 31, 0L), 31, 0L);
    }
}
