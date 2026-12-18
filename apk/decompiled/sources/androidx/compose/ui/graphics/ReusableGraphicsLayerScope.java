package androidx.compose.ui.graphics;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.unit.Density;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/ui/graphics/ReusableGraphicsLayerScope;", "Landroidx/compose/ui/graphics/GraphicsLayerScope;", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
public final class ReusableGraphicsLayerScope implements GraphicsLayerScope {
    public int f;
    public float g;
    public float h;
    public float i;
    public float j;
    public float k;
    public long l;
    public long m;
    public float n;
    public float o;
    public long p;
    public Shape q;
    public boolean r;
    public Density s;
    public RenderEffect t;

    @Override // androidx.compose.ui.unit.FontScaling
    /* JADX INFO: renamed from: B0 */
    public final float getG() {
        return this.s.getG();
    }

    @Override // androidx.compose.ui.graphics.GraphicsLayerScope
    public final void D(float f) {
        if (this.k == f) {
            return;
        }
        this.f |= 32;
        this.k = f;
    }

    @Override // androidx.compose.ui.graphics.GraphicsLayerScope
    public final void L0(long j) {
        if (Color.c(this.l, j)) {
            return;
        }
        this.f |= 64;
        this.l = j;
    }

    @Override // androidx.compose.ui.graphics.GraphicsLayerScope
    public final void Q(float f) {
        if (this.n == f) {
            return;
        }
        this.f |= 1024;
        this.n = f;
    }

    @Override // androidx.compose.ui.graphics.GraphicsLayerScope
    public final void R0(float f) {
        if (this.g == f) {
            return;
        }
        this.f |= 1;
        this.g = f;
    }

    @Override // androidx.compose.ui.graphics.GraphicsLayerScope
    public final void S(float f) {
        if (this.j == f) {
            return;
        }
        this.f |= 16;
        this.j = f;
    }

    @Override // androidx.compose.ui.graphics.GraphicsLayerScope
    public final void W0(RenderEffect renderEffect) {
        if (Intrinsics.a(this.t, renderEffect)) {
            return;
        }
        this.f |= 131072;
        this.t = renderEffect;
    }

    @Override // androidx.compose.ui.graphics.GraphicsLayerScope
    public final void Z0(boolean z) {
        if (this.r != z) {
            this.f |= 16384;
            this.r = z;
        }
    }

    @Override // androidx.compose.ui.graphics.GraphicsLayerScope
    public final void c1(long j) {
        long j2 = this.p;
        int i = TransformOrigin.c;
        if (j2 == j) {
            return;
        }
        this.f |= 4096;
        this.p = j;
    }

    @Override // androidx.compose.ui.graphics.GraphicsLayerScope
    public final void d0(float f) {
        if (this.h == f) {
            return;
        }
        this.f |= 2;
        this.h = f;
    }

    @Override // androidx.compose.ui.graphics.GraphicsLayerScope
    public final void e1(long j) {
        if (Color.c(this.m, j)) {
            return;
        }
        this.f |= 128;
        this.m = j;
    }

    @Override // androidx.compose.ui.unit.Density
    /* JADX INFO: renamed from: getDensity */
    public final float getF() {
        return this.s.getF();
    }

    @Override // androidx.compose.ui.graphics.GraphicsLayerScope
    public final void q(float f) {
        if (this.i == f) {
            return;
        }
        this.f |= 4;
        this.i = f;
    }

    @Override // androidx.compose.ui.graphics.GraphicsLayerScope
    public final void q1(float f) {
        if (this.o == f) {
            return;
        }
        this.f |= 2048;
        this.o = f;
    }

    @Override // androidx.compose.ui.graphics.GraphicsLayerScope
    public final void z0(Shape shape) {
        if (Intrinsics.a(this.q, shape)) {
            return;
        }
        this.f |= 8192;
        this.q = shape;
    }

    @Override // androidx.compose.ui.graphics.GraphicsLayerScope
    public final void J0() {
    }

    @Override // androidx.compose.ui.graphics.GraphicsLayerScope
    public final void V0() {
    }

    @Override // androidx.compose.ui.graphics.GraphicsLayerScope
    public final void w0() {
    }

    @Override // androidx.compose.ui.graphics.GraphicsLayerScope
    public final void d1(float f) {
    }
}
