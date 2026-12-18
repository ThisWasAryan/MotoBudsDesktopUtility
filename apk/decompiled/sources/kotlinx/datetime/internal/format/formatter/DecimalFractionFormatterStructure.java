package kotlinx.datetime.internal.format.formatter;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.e3;
import defpackage.j;
import defpackage.wa;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00002\b\u0012\u0004\u0012\u00028\u00000\u0002¨\u0006\u0003"}, d2 = {"Lkotlinx/datetime/internal/format/formatter/DecimalFractionFormatterStructure;", "T", "Lkotlinx/datetime/internal/format/formatter/FormatterStructure;", "kotlinx-datetime"}, k = 1, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
public final class DecimalFractionFormatterStructure<T> implements FormatterStructure<T> {
    public final Function1 a;
    public final List b;

    public DecimalFractionFormatterStructure(Function1 function1, int i, int i2, List list) {
        this.a = function1;
        this.b = list;
        if (1 > i || i >= 10) {
            j.v(e3.j("The minimum number of digits (", i, ") is not in range 1..9"));
            throw null;
        }
        if (i > i2 || i2 >= 10) {
            j.v(wa.d(i2, i, "The maximum number of digits (", ") is not in range ", "..9"));
            throw null;
        }
    }
}
