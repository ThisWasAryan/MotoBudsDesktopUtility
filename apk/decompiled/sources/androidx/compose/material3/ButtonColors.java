package androidx.compose.material3;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.Immutable;
import androidx.compose.ui.graphics.Color;
import defpackage.l;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Immutable
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/material3/ButtonColors;", "", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class ButtonColors {
    public final long a;
    public final long b;
    public final long c;
    public final long d;

    public ButtonColors(long j, long j2, long j3, long j4) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = j4;
    }

    public final ButtonColors a(long j, long j2, long j3, long j4) {
        long j5 = Color.g;
        return new ButtonColors(j != j5 ? j : this.a, j2 != j5 ? j2 : this.b, j3 != j5 ? j3 : this.c, j4 != j5 ? j4 : this.d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof ButtonColors)) {
            return false;
        }
        ButtonColors buttonColors = (ButtonColors) obj;
        return Color.c(this.a, buttonColors.a) && Color.c(this.b, buttonColors.b) && Color.c(this.c, buttonColors.c) && Color.c(this.d, buttonColors.d);
    }

    public final int hashCode() {
        int i = Color.h;
        return Long.hashCode(this.d) + l.b(l.b(Long.hashCode(this.a) * 31, 31, this.b), 31, this.c);
    }
}
