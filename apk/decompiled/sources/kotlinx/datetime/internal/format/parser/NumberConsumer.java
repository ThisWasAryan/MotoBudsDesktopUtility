package kotlinx.datetime.internal.format.parser;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00002\u00020\u0002\u0082\u0001\u0004\u0003\u0004\u0005\u0006¨\u0006\u0007"}, d2 = {"Lkotlinx/datetime/internal/format/parser/NumberConsumer;", "Receiver", "", "Lkotlinx/datetime/internal/format/parser/ConstantNumberConsumer;", "Lkotlinx/datetime/internal/format/parser/FractionPartConsumer;", "Lkotlinx/datetime/internal/format/parser/ReducedIntConsumer;", "Lkotlinx/datetime/internal/format/parser/UnsignedIntConsumer;", "kotlinx-datetime"}, k = 1, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
public abstract class NumberConsumer<Receiver> {
    public final Integer a;
    public final String b;

    public NumberConsumer(Integer num, String str) {
        this.a = num;
        this.b = str;
    }

    public abstract NumberConsumptionError a(Object obj, String str);

    /* JADX INFO: renamed from: b, reason: from getter */
    public Integer getA() {
        return this.a;
    }
}
