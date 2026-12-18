package androidx.compose.animation.core;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.unit.DpOffset;
import androidx.compose.ui.unit.IntOffset;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"animation-core_release"}, k = 2, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class VisibilityThresholdsKt {
    public static final Rect a;
    public static final Map b;

    static {
        Float fValueOf = Float.valueOf(0.5f);
        a = new Rect(0.5f, 0.5f, 0.5f, 0.5f);
        TwoWayConverter twoWayConverter = VectorConvertersKt.b;
        Float fValueOf2 = Float.valueOf(1.0f);
        Pair pair = new Pair(twoWayConverter, fValueOf2);
        Pair pair2 = new Pair(VectorConvertersKt.h, fValueOf2);
        int i = IntOffset.c;
        Pair pair3 = new Pair(VectorConvertersKt.g, fValueOf2);
        Pair pair4 = new Pair(VectorConvertersKt.a, Float.valueOf(0.01f));
        Pair pair5 = new Pair(VectorConvertersKt.i, fValueOf);
        int i2 = Size.d;
        Pair pair6 = new Pair(VectorConvertersKt.e, fValueOf);
        int i3 = Offset.e;
        Pair pair7 = new Pair(VectorConvertersKt.f, fValueOf);
        TwoWayConverter twoWayConverter2 = VectorConvertersKt.c;
        Float fValueOf3 = Float.valueOf(0.1f);
        Pair pair8 = new Pair(twoWayConverter2, fValueOf3);
        int i4 = DpOffset.c;
        b = MapsKt.g(pair, pair2, pair3, pair4, pair5, pair6, pair7, pair8, new Pair(VectorConvertersKt.d, fValueOf3));
    }
}
