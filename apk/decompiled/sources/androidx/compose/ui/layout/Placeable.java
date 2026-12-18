package androidx.compose.ui.layout;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntOffsetKt;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.IntSizeKt;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Landroidx/compose/ui/layout/Placeable;", "Landroidx/compose/ui/layout/Measured;", "PlacementScope", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
public abstract class Placeable implements Measured {
    public int f;
    public int g;
    public long h = IntSizeKt.a(0, 0);
    public long i = PlaceableKt.b;
    public long j;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @StabilityInferred
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b'\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/ui/layout/Placeable$PlacementScope;", "", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    @SourceDebugExtension
    public static abstract class PlacementScope {
        public static void c(Placeable placeable, int i, int i2, float f) {
            long jA = IntOffsetKt.a(i, i2);
            long j = placeable.j;
            int i3 = IntOffset.c;
            placeable.X(IntOffsetKt.a(((int) (jA >> 32)) + ((int) (j >> 32)), ((int) (jA & 4294967295L)) + ((int) (j & 4294967295L))), f, null);
        }

        public static /* synthetic */ void d(PlacementScope placementScope, Placeable placeable, int i, int i2) {
            placementScope.getClass();
            c(placeable, i, i2, 0.0f);
        }

        public static void e(Placeable placeable, long j, float f) {
            long j2 = placeable.j;
            int i = IntOffset.c;
            placeable.X(IntOffsetKt.a(((int) (j >> 32)) + ((int) (j2 >> 32)), ((int) (j & 4294967295L)) + ((int) (j2 & 4294967295L))), f, null);
        }

        public static /* synthetic */ void f(PlacementScope placementScope, Placeable placeable, long j) {
            placementScope.getClass();
            e(placeable, j, 0.0f);
        }

        public static void g(PlacementScope placementScope, Placeable placeable, int i, int i2) {
            placementScope.getClass();
            long jA = IntOffsetKt.a(i, i2);
            if (placementScope.getB() == LayoutDirection.f || placementScope.getA() == 0) {
                long j = placeable.j;
                int i3 = IntOffset.c;
                placeable.X(IntOffsetKt.a(((int) (jA >> 32)) + ((int) (j >> 32)), ((int) (jA & 4294967295L)) + ((int) (j & 4294967295L))), 0.0f, null);
            } else {
                int iB = placementScope.getA() - placeable.f;
                int i4 = IntOffset.c;
                long jA2 = IntOffsetKt.a(iB - ((int) (jA >> 32)), (int) (jA & 4294967295L));
                long j2 = placeable.j;
                placeable.X(IntOffsetKt.a(((int) (jA2 >> 32)) + ((int) (j2 >> 32)), ((int) (jA2 & 4294967295L)) + ((int) (j2 & 4294967295L))), 0.0f, null);
            }
        }

        public static void h(PlacementScope placementScope, Placeable placeable, int i, int i2) {
            Function1 function1 = PlaceableKt.a;
            placementScope.getClass();
            long jA = IntOffsetKt.a(i, i2);
            LayoutDirection layoutDirectionA = placementScope.getB();
            LayoutDirection layoutDirection = LayoutDirection.f;
            PlaceableKt$DefaultLayerBlock$1 placeableKt$DefaultLayerBlock$1 = PlaceableKt$DefaultLayerBlock$1.g;
            if (layoutDirectionA == layoutDirection || placementScope.getA() == 0) {
                long j = placeable.j;
                int i3 = IntOffset.c;
                placeable.X(IntOffsetKt.a(((int) (jA >> 32)) + ((int) (j >> 32)), ((int) (jA & 4294967295L)) + ((int) (j & 4294967295L))), 0.0f, placeableKt$DefaultLayerBlock$1);
            } else {
                int iB = placementScope.getA() - placeable.f;
                int i4 = IntOffset.c;
                long jA2 = IntOffsetKt.a(iB - ((int) (jA >> 32)), (int) (jA & 4294967295L));
                long j2 = placeable.j;
                placeable.X(IntOffsetKt.a(((int) (jA2 >> 32)) + ((int) (j2 >> 32)), ((int) (jA2 & 4294967295L)) + ((int) (j2 & 4294967295L))), 0.0f, placeableKt$DefaultLayerBlock$1);
            }
        }

        public static void i(PlacementScope placementScope, Placeable placeable, long j, Function1 function1, int i) {
            if ((i & 4) != 0) {
                Function1 function2 = PlaceableKt.a;
                function1 = PlaceableKt$DefaultLayerBlock$1.g;
            }
            if (placementScope.getB() == LayoutDirection.f || placementScope.getA() == 0) {
                long j2 = placeable.j;
                int i2 = IntOffset.c;
                placeable.X(IntOffsetKt.a(((int) (j >> 32)) + ((int) (j2 >> 32)), ((int) (j & 4294967295L)) + ((int) (4294967295L & j2))), 0.0f, function1);
            } else {
                int iB = placementScope.getA() - placeable.f;
                int i3 = IntOffset.c;
                long jA = IntOffsetKt.a(iB - ((int) (j >> 32)), (int) (j & 4294967295L));
                long j3 = placeable.j;
                placeable.X(IntOffsetKt.a(((int) (jA >> 32)) + ((int) (j3 >> 32)), ((int) (jA & 4294967295L)) + ((int) (4294967295L & j3))), 0.0f, function1);
            }
        }

        public static void j(Placeable placeable, int i, int i2, Function1 function1) {
            long jA = IntOffsetKt.a(i, i2);
            long j = placeable.j;
            int i3 = IntOffset.c;
            placeable.X(IntOffsetKt.a(((int) (jA >> 32)) + ((int) (j >> 32)), ((int) (jA & 4294967295L)) + ((int) (j & 4294967295L))), 0.0f, function1);
        }

        public static /* synthetic */ void k(PlacementScope placementScope, Placeable placeable, int i, int i2, Function1 function1, int i3) {
            if ((i3 & 8) != 0) {
                Function1 function2 = PlaceableKt.a;
                function1 = PlaceableKt$DefaultLayerBlock$1.g;
            }
            placementScope.getClass();
            j(placeable, i, i2, function1);
        }

        public static void l(Placeable placeable, long j, float f, Function1 function1) {
            long j2 = placeable.j;
            int i = IntOffset.c;
            placeable.X(IntOffsetKt.a(((int) (j >> 32)) + ((int) (j2 >> 32)), ((int) (j & 4294967295L)) + ((int) (j2 & 4294967295L))), f, function1);
        }

        public static /* synthetic */ void m(PlacementScope placementScope, Placeable placeable, long j, Function1 function1, int i) {
            if ((i & 4) != 0) {
                Function1 function2 = PlaceableKt.a;
                function1 = PlaceableKt$DefaultLayerBlock$1.g;
            }
            placementScope.getClass();
            l(placeable, j, 0.0f, function1);
        }

        /* JADX INFO: renamed from: a */
        public abstract LayoutDirection getB();

        /* JADX INFO: renamed from: b */
        public abstract int getA();
    }

    public Placeable() {
        int i = IntOffset.c;
        this.j = IntOffset.b;
    }

    public int O() {
        return (int) (this.h & 4294967295L);
    }

    public int T() {
        return (int) (this.h >> 32);
    }

    public final void W() {
        this.f = RangesKt.c((int) (this.h >> 32), Constraints.k(this.i), Constraints.i(this.i));
        int iC = RangesKt.c((int) (this.h & 4294967295L), Constraints.j(this.i), Constraints.h(this.i));
        this.g = iC;
        int i = this.f;
        long j = this.h;
        this.j = IntOffsetKt.a((i - ((int) (j >> 32))) / 2, (iC - ((int) (j & 4294967295L))) / 2);
    }

    public abstract void X(long j, float f, Function1 function1);

    public final void b0(long j) {
        if (IntSize.a(this.h, j)) {
            return;
        }
        this.h = j;
        W();
    }

    public final void e0(long j) {
        if (Constraints.c(this.i, j)) {
            return;
        }
        this.i = j;
        W();
    }
}
