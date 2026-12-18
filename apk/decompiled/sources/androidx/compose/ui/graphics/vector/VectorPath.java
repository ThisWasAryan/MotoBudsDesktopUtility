package androidx.compose.ui.graphics.vector;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.Immutable;
import androidx.compose.ui.graphics.Brush;
import defpackage.e3;
import defpackage.l;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Immutable
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/ui/graphics/vector/VectorPath;", "Landroidx/compose/ui/graphics/vector/VectorNode;", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
public final class VectorPath extends VectorNode {
    public final String f;
    public final List g;
    public final int h;
    public final Brush i;
    public final float j;
    public final Brush k;
    public final float l;
    public final float m;
    public final int n;
    public final int o;
    public final float p;
    public final float q;
    public final float r;
    public final float s;

    public VectorPath(float f, float f2, float f3, float f4, float f5, float f6, float f7, int i, int i2, int i3, Brush brush, Brush brush2, String str, List list) {
        this.f = str;
        this.g = list;
        this.h = i;
        this.i = brush;
        this.j = f;
        this.k = brush2;
        this.l = f2;
        this.m = f3;
        this.n = i2;
        this.o = i3;
        this.p = f4;
        this.q = f5;
        this.r = f6;
        this.s = f7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || VectorPath.class != obj.getClass()) {
            return false;
        }
        VectorPath vectorPath = (VectorPath) obj;
        return this.f.equals(vectorPath.f) && Intrinsics.a(this.i, vectorPath.i) && this.j == vectorPath.j && Intrinsics.a(this.k, vectorPath.k) && this.l == vectorPath.l && this.m == vectorPath.m && this.n == vectorPath.n && this.o == vectorPath.o && this.p == vectorPath.p && this.q == vectorPath.q && this.r == vectorPath.r && this.s == vectorPath.s && this.h == vectorPath.h && Intrinsics.a(this.g, vectorPath.g);
    }

    public final int hashCode() {
        int iF = l.f(this.g, this.f.hashCode() * 31, 31);
        Brush brush = this.i;
        int iB = e3.b(this.j, (iF + (brush != null ? brush.hashCode() : 0)) * 31, 31);
        Brush brush2 = this.k;
        return Integer.hashCode(this.h) + e3.b(this.s, e3.b(this.r, e3.b(this.q, e3.b(this.p, l.a(this.o, l.a(this.n, e3.b(this.m, e3.b(this.l, (iB + (brush2 != null ? brush2.hashCode() : 0)) * 31, 31), 31), 31), 31), 31), 31), 31), 31);
    }
}
