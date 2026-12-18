package androidx.compose.ui.geometry;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.Immutable;
import defpackage.e3;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Immutable
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Landroidx/compose/ui/geometry/Rect;", "", "Companion", "ui-geometry_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
public final /* data */ class Rect {
    public static final Rect e = new Rect(0.0f, 0.0f, 0.0f, 0.0f);
    public final float a;
    public final float b;
    public final float c;
    public final float d;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/ui/geometry/Rect$Companion;", "", "ui-geometry_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    public Rect(float f, float f2, float f3, float f4) {
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
    }

    public static Rect a(Rect rect, float f, float f2, float f3, int i) {
        if ((i & 1) != 0) {
            f = rect.a;
        }
        float f4 = rect.b;
        if ((i & 4) != 0) {
            f2 = rect.c;
        }
        if ((i & 8) != 0) {
            f3 = rect.d;
        }
        return new Rect(f, f4, f2, f3);
    }

    public final long b() {
        return OffsetKt.a((g() / 2.0f) + this.a, this.d);
    }

    public final long c() {
        return OffsetKt.a((g() / 2.0f) + this.a, (d() / 2.0f) + this.b);
    }

    public final float d() {
        return this.d - this.b;
    }

    public final long e() {
        return SizeKt.a(g(), d());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Rect)) {
            return false;
        }
        Rect rect = (Rect) obj;
        return Float.compare(this.a, rect.a) == 0 && Float.compare(this.b, rect.b) == 0 && Float.compare(this.c, rect.c) == 0 && Float.compare(this.d, rect.d) == 0;
    }

    public final long f() {
        return OffsetKt.a(this.a, this.b);
    }

    public final float g() {
        return this.c - this.a;
    }

    public final Rect h(Rect rect) {
        return new Rect(Math.max(this.a, rect.a), Math.max(this.b, rect.b), Math.min(this.c, rect.c), Math.min(this.d, rect.d));
    }

    public final int hashCode() {
        return Float.hashCode(this.d) + e3.b(this.c, e3.b(this.b, Float.hashCode(this.a) * 31, 31), 31);
    }

    public final boolean i(Rect rect) {
        return this.c > rect.a && rect.c > this.a && this.d > rect.b && rect.d > this.b;
    }

    public final Rect j(float f, float f2) {
        return new Rect(this.a + f, this.b + f2, this.c + f, this.d + f2);
    }

    public final Rect k(long j) {
        return new Rect(Offset.d(j) + this.a, Offset.e(j) + this.b, Offset.d(j) + this.c, Offset.e(j) + this.d);
    }

    public final String toString() {
        return "Rect.fromLTRB(" + GeometryUtilsKt.a(this.a) + ", " + GeometryUtilsKt.a(this.b) + ", " + GeometryUtilsKt.a(this.c) + ", " + GeometryUtilsKt.a(this.d) + ')';
    }
}
