package androidx.compose.ui.layout;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.node.NodeCoordinator;
import kotlin.Metadata;
import kotlin.comparisons.ComparisonsKt;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ui_release"}, k = 2, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
public final class LayoutCoordinatesKt {
    public static final Rect a(LayoutCoordinates layoutCoordinates) {
        LayoutCoordinates layoutCoordinatesB = layoutCoordinates.B();
        return layoutCoordinatesB != null ? layoutCoordinatesB.r(layoutCoordinates, true) : new Rect(0.0f, 0.0f, (int) (layoutCoordinates.a() >> 32), (int) (layoutCoordinates.a() & 4294967295L));
    }

    public static final Rect b(LayoutCoordinates layoutCoordinates) {
        LayoutCoordinates layoutCoordinatesC = c(layoutCoordinates);
        Rect rectR = c(layoutCoordinates).r(layoutCoordinates, true);
        float fA = (int) (layoutCoordinatesC.a() >> 32);
        float fA2 = (int) (layoutCoordinatesC.a() & 4294967295L);
        float fB = RangesKt.b(rectR.a, 0.0f, fA);
        float fB2 = RangesKt.b(rectR.b, 0.0f, fA2);
        float fB3 = RangesKt.b(rectR.c, 0.0f, fA);
        float fB4 = RangesKt.b(rectR.d, 0.0f, fA2);
        if (fB == fB3 || fB2 == fB4) {
            return Rect.e;
        }
        long jE = layoutCoordinatesC.e(OffsetKt.a(fB, fB2));
        long jE2 = layoutCoordinatesC.e(OffsetKt.a(fB3, fB2));
        long jE3 = layoutCoordinatesC.e(OffsetKt.a(fB3, fB4));
        long jE4 = layoutCoordinatesC.e(OffsetKt.a(fB, fB4));
        return new Rect(ComparisonsKt.c(Offset.d(jE), Offset.d(jE2), Offset.d(jE4), Offset.d(jE3)), ComparisonsKt.c(Offset.e(jE), Offset.e(jE2), Offset.e(jE4), Offset.e(jE3)), ComparisonsKt.b(Offset.d(jE), Offset.d(jE2), Offset.d(jE4), Offset.d(jE3)), ComparisonsKt.b(Offset.e(jE), Offset.e(jE2), Offset.e(jE4), Offset.e(jE3)));
    }

    public static final LayoutCoordinates c(LayoutCoordinates layoutCoordinates) {
        LayoutCoordinates layoutCoordinates2;
        LayoutCoordinates layoutCoordinatesB = layoutCoordinates.B();
        while (true) {
            LayoutCoordinates layoutCoordinates3 = layoutCoordinatesB;
            layoutCoordinates2 = layoutCoordinates;
            layoutCoordinates = layoutCoordinates3;
            if (layoutCoordinates == null) {
                break;
            }
            layoutCoordinatesB = layoutCoordinates.B();
        }
        NodeCoordinator nodeCoordinator = layoutCoordinates2 instanceof NodeCoordinator ? (NodeCoordinator) layoutCoordinates2 : null;
        if (nodeCoordinator == null) {
            return layoutCoordinates2;
        }
        NodeCoordinator nodeCoordinator2 = nodeCoordinator.p;
        while (true) {
            NodeCoordinator nodeCoordinator3 = nodeCoordinator2;
            NodeCoordinator nodeCoordinator4 = nodeCoordinator;
            nodeCoordinator = nodeCoordinator3;
            if (nodeCoordinator == null) {
                return nodeCoordinator4;
            }
            nodeCoordinator2 = nodeCoordinator.p;
        }
    }

    public static final long d(LayoutCoordinates layoutCoordinates) {
        LayoutCoordinates layoutCoordinatesB = layoutCoordinates.B();
        if (layoutCoordinatesB != null) {
            int i = Offset.e;
            return layoutCoordinatesB.j(layoutCoordinates, Offset.b);
        }
        int i2 = Offset.e;
        return Offset.b;
    }

    public static final long e(LayoutCoordinates layoutCoordinates) {
        int i = Offset.e;
        return layoutCoordinates.L(Offset.b);
    }
}
