package androidx.compose.animation.core;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"animation-core_release"}, k = 2, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
public final class VectorConvertersKt {
    public static final TwoWayConverter a = new TwoWayConverterImpl(VectorConvertersKt$FloatToVector$1.g, VectorConvertersKt$FloatToVector$2.g);
    public static final TwoWayConverter b = new TwoWayConverterImpl(VectorConvertersKt$IntToVector$1.g, VectorConvertersKt$IntToVector$2.g);
    public static final TwoWayConverter c = new TwoWayConverterImpl(VectorConvertersKt$DpToVector$1.g, VectorConvertersKt$DpToVector$2.g);
    public static final TwoWayConverter d = new TwoWayConverterImpl(VectorConvertersKt$DpOffsetToVector$1.g, VectorConvertersKt$DpOffsetToVector$2.g);
    public static final TwoWayConverter e = new TwoWayConverterImpl(VectorConvertersKt$SizeToVector$1.g, VectorConvertersKt$SizeToVector$2.g);
    public static final TwoWayConverter f = new TwoWayConverterImpl(VectorConvertersKt$OffsetToVector$1.g, VectorConvertersKt$OffsetToVector$2.g);
    public static final TwoWayConverter g = new TwoWayConverterImpl(VectorConvertersKt$IntOffsetToVector$1.g, VectorConvertersKt$IntOffsetToVector$2.g);
    public static final TwoWayConverter h = new TwoWayConverterImpl(VectorConvertersKt$IntSizeToVector$1.g, VectorConvertersKt$IntSizeToVector$2.g);
    public static final TwoWayConverter i = new TwoWayConverterImpl(VectorConvertersKt$RectToVector$1.g, VectorConvertersKt$RectToVector$2.g);

    public static final TwoWayConverter a(Function1 function1, Function1 function2) {
        return new TwoWayConverterImpl(function1, function2);
    }
}
