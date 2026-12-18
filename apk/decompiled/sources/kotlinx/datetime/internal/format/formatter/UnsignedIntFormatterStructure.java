package kotlinx.datetime.internal.format.formatter;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.e3;
import defpackage.j;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00002\b\u0012\u0004\u0012\u00028\u00000\u0002¨\u0006\u0003"}, d2 = {"Lkotlinx/datetime/internal/format/formatter/UnsignedIntFormatterStructure;", "T", "Lkotlinx/datetime/internal/format/formatter/FormatterStructure;", "kotlinx-datetime"}, k = 1, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class UnsignedIntFormatterStructure<T> implements FormatterStructure<T> {
    public final Function1 a;

    public UnsignedIntFormatterStructure(int i, Function1 function1) {
        this.a = function1;
        if (i < 0) {
            j.v(e3.j("The minimum number of digits (", i, ") is negative"));
            throw null;
        }
        if (i <= 9) {
            return;
        }
        j.v(e3.j("The minimum number of digits (", i, ") exceeds the length of an Int"));
        throw null;
    }
}
