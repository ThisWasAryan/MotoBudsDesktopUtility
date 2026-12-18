package androidx.compose.ui.geometry;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.Immutable;
import defpackage.e3;
import defpackage.l;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Immutable
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Landroidx/compose/ui/geometry/RoundRect;", "", "Companion", "ui-geometry_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
public final /* data */ class RoundRect {
    public final float a;
    public final float b;
    public final float c;
    public final float d;
    public final long e;
    public final long f;
    public final long g;
    public final long h;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/ui/geometry/RoundRect$Companion;", "", "ui-geometry_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    static {
        long j = CornerRadius.a;
        CornerRadiusKt.a(CornerRadius.b(j), CornerRadius.c(j));
    }

    public RoundRect(float f, float f2, float f3, float f4, long j, long j2, long j3, long j4) {
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
        this.e = j;
        this.f = j2;
        this.g = j3;
        this.h = j4;
    }

    public final float a() {
        return this.d - this.b;
    }

    public final float b() {
        return this.c - this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RoundRect)) {
            return false;
        }
        RoundRect roundRect = (RoundRect) obj;
        return Float.compare(this.a, roundRect.a) == 0 && Float.compare(this.b, roundRect.b) == 0 && Float.compare(this.c, roundRect.c) == 0 && Float.compare(this.d, roundRect.d) == 0 && CornerRadius.a(this.e, roundRect.e) && CornerRadius.a(this.f, roundRect.f) && CornerRadius.a(this.g, roundRect.g) && CornerRadius.a(this.h, roundRect.h);
    }

    public final int hashCode() {
        int iB = e3.b(this.d, e3.b(this.c, e3.b(this.b, Float.hashCode(this.a) * 31, 31), 31), 31);
        int i = CornerRadius.b;
        return Long.hashCode(this.h) + l.b(l.b(l.b(iB, 31, this.e), 31, this.f), 31, this.g);
    }

    public final String toString() {
        String str = GeometryUtilsKt.a(this.a) + ", " + GeometryUtilsKt.a(this.b) + ", " + GeometryUtilsKt.a(this.c) + ", " + GeometryUtilsKt.a(this.d);
        long j = this.e;
        long j2 = this.f;
        boolean zA = CornerRadius.a(j, j2);
        long j3 = this.g;
        long j4 = this.h;
        if (!zA || !CornerRadius.a(j2, j3) || !CornerRadius.a(j3, j4)) {
            StringBuilder sbS = l.s("RoundRect(rect=", str, ", topLeft=");
            sbS.append((Object) CornerRadius.d(j));
            sbS.append(", topRight=");
            sbS.append((Object) CornerRadius.d(j2));
            sbS.append(", bottomRight=");
            sbS.append((Object) CornerRadius.d(j3));
            sbS.append(", bottomLeft=");
            sbS.append((Object) CornerRadius.d(j4));
            sbS.append(')');
            return sbS.toString();
        }
        if (CornerRadius.b(j) == CornerRadius.c(j)) {
            StringBuilder sbS2 = l.s("RoundRect(rect=", str, ", radius=");
            sbS2.append(GeometryUtilsKt.a(CornerRadius.b(j)));
            sbS2.append(')');
            return sbS2.toString();
        }
        StringBuilder sbS3 = l.s("RoundRect(rect=", str, ", x=");
        sbS3.append(GeometryUtilsKt.a(CornerRadius.b(j)));
        sbS3.append(", y=");
        sbS3.append(GeometryUtilsKt.a(CornerRadius.c(j)));
        sbS3.append(')');
        return sbS3.toString();
    }
}
