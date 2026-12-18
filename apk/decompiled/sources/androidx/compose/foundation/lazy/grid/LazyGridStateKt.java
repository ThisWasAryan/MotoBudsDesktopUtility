package androidx.compose.foundation.lazy.grid;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.saveable.RememberSaveableKt;
import androidx.compose.runtime.saveable.SaverKt$Saver$1;
import androidx.compose.ui.layout.MeasureResult;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.collections.EmptyMap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"foundation_release"}, k = 2, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class LazyGridStateKt {
    public static final LazyGridMeasureResult a = new LazyGridMeasureResult(null, 0, false, 0.0f, new MeasureResult() { // from class: androidx.compose.foundation.lazy.grid.LazyGridStateKt$EmptyLazyGridLayoutInfo$1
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
    }, false, EmptyList.f, 0, 0, 0, Orientation.f, 0, 0);

    public static final LazyGridState a(final int i, int i2, Composer composer) {
        composer.e(29186956);
        if ((i2 & 1) != 0) {
            i = 0;
        }
        Object[] objArr = new Object[0];
        SaverKt$Saver$1 saverKt$Saver$1 = LazyGridState.x;
        composer.e(-1353984953);
        boolean zH = composer.h(0) | composer.h(i);
        Object objF = composer.f();
        if (zH || objF == Composer.Companion.a) {
            objF = new Function0<LazyGridState>() { // from class: androidx.compose.foundation.lazy.grid.LazyGridStateKt$rememberLazyGridState$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return new LazyGridState(i, 0);
                }
            };
            composer.C(objF);
        }
        composer.G();
        LazyGridState lazyGridState = (LazyGridState) RememberSaveableKt.b(objArr, saverKt$Saver$1, (Function0) objF, composer, 4);
        composer.G();
        return lazyGridState;
    }
}
