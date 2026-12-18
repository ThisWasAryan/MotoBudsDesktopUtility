package androidx.compose.foundation.pager;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.ui.layout.MeasureResult;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.collections.EmptyMap;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"foundation_release"}, k = 2, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class PagerStateKt {
    public static final PagerMeasureResult a = new PagerMeasureResult(EmptyList.f, 0, 0, 0, Orientation.g, 0, 0, 0, null, null, 0.0f, 0, false, new MeasureResult() { // from class: androidx.compose.foundation.pager.PagerStateKt$EmptyLayoutInfo$1
        public final Map a = EmptyMap.f;

        @Override // androidx.compose.ui.layout.MeasureResult
        /* JADX INFO: renamed from: b */
        public final int getB() {
            return 0;
        }

        @Override // androidx.compose.ui.layout.MeasureResult
        /* JADX INFO: renamed from: c */
        public final int getA() {
            return 0;
        }

        @Override // androidx.compose.ui.layout.MeasureResult
        /* JADX INFO: renamed from: g, reason: from getter */
        public final Map getA() {
            return this.a;
        }

        @Override // androidx.compose.ui.layout.MeasureResult
        public final void h() {
        }
    }, false);
    public static final PagerStateKt$UnitDensity$1 b = new PagerStateKt$UnitDensity$1();
}
