package kotlinx.datetime.internal.format.parser;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.h9;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.text.StringsKt;
import kotlinx.datetime.internal.DecimalFraction;
import kotlinx.datetime.internal.format.Accessor;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00002\b\u0012\u0004\u0012\u00028\u00000\u0002¨\u0006\u0003"}, d2 = {"Lkotlinx/datetime/internal/format/parser/FractionPartConsumer;", "Receiver", "Lkotlinx/datetime/internal/format/parser/NumberConsumer;", "kotlinx-datetime"}, k = 1, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class FractionPartConsumer<Receiver> extends NumberConsumer<Receiver> {
    public final Integer c;
    public final Integer d;
    public final AssignableField e;

    /* JADX WARN: Illegal instructions before constructor call */
    public FractionPartConsumer(Integer num, Integer num2, Accessor accessor, String str) {
        accessor.getClass();
        str.getClass();
        Integer num3 = num.equals(num2) ? num : null;
        super(num3, str);
        this.c = num;
        this.d = num2;
        this.e = accessor;
        if (new IntRange(1, 9, 1).g(num.intValue())) {
            return;
        }
        h9.x("Invalid length for field ", str, ": ", num3);
        throw null;
    }

    @Override // kotlinx.datetime.internal.format.parser.NumberConsumer
    public final NumberConsumptionError a(Object obj, String str) {
        str.getClass();
        Integer num = this.c;
        if (num != null && str.length() < num.intValue()) {
            return new NumberConsumptionError.TooFewDigits(num.intValue());
        }
        Integer num2 = this.d;
        if (num2 != null && str.length() > num2.intValue()) {
            return new NumberConsumptionError.TooManyDigits(num2.intValue());
        }
        Integer numD0 = StringsKt.d0(str);
        if (numD0 == null) {
            return new NumberConsumptionError.TooManyDigits(9);
        }
        Object objC = this.e.c(obj, new DecimalFraction(numD0.intValue(), str.length()));
        if (objC == null) {
            return null;
        }
        return new NumberConsumptionError.Conflicting(objC);
    }
}
