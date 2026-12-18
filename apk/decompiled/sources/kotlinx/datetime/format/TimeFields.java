package kotlinx.datetime.format;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlinx.datetime.internal.DecimalFraction;
import kotlinx.datetime.internal.format.GenericFieldSpec;
import kotlinx.datetime.internal.format.PropertyAccessor;
import kotlinx.datetime.internal.format.UnsignedFieldSpec;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bÂ\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lkotlinx/datetime/format/TimeFields;", "", "kotlinx-datetime"}, k = 1, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
final class TimeFields {
    public static final UnsignedFieldSpec a = new UnsignedFieldSpec(new PropertyAccessor(TimeFields$hour$1.n), 0, 23, null, 56);
    public static final UnsignedFieldSpec b = new UnsignedFieldSpec(new PropertyAccessor(TimeFields$minute$1.n), 0, 59, null, 56);
    public static final UnsignedFieldSpec c = new UnsignedFieldSpec(new PropertyAccessor(TimeFields$second$1.n), 0, 59, null, 40);
    public static final GenericFieldSpec d = new GenericFieldSpec(new PropertyAccessor(TimeFields$fractionOfSecond$1.n), new DecimalFraction(0, 9), 10);

    static {
        new GenericFieldSpec(new PropertyAccessor(TimeFields$amPm$1.n), null, 14);
        new UnsignedFieldSpec(new PropertyAccessor(TimeFields$hourOfAmPm$1.n), 1, 12, null, 56);
    }
}
