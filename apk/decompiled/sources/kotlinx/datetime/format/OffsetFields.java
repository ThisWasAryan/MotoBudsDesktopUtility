package kotlinx.datetime.format;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlinx.datetime.internal.format.FieldSign;
import kotlinx.datetime.internal.format.PropertyAccessor;
import kotlinx.datetime.internal.format.UnsignedFieldSpec;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bÂ\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lkotlinx/datetime/format/OffsetFields;", "", "kotlinx-datetime"}, k = 1, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
final class OffsetFields {
    public static final UnsignedFieldSpec a;
    public static final UnsignedFieldSpec b;
    public static final UnsignedFieldSpec c;

    /* JADX WARN: Type inference failed for: r4v0, types: [kotlinx.datetime.format.OffsetFields$sign$1] */
    static {
        ?? r4 = new FieldSign<UtcOffsetFieldContainer>() { // from class: kotlinx.datetime.format.OffsetFields$sign$1
            public final PropertyAccessor a = new PropertyAccessor(OffsetFields$sign$1$isNegative$1.n);

            @Override // kotlinx.datetime.internal.format.FieldSign
            /* JADX INFO: renamed from: a, reason: from getter */
            public final PropertyAccessor getA() {
                return this.a;
            }

            @Override // kotlinx.datetime.internal.format.FieldSign
            public final boolean b(Object obj) {
                UtcOffsetFieldContainer utcOffsetFieldContainer = (UtcOffsetFieldContainer) obj;
                utcOffsetFieldContainer.getClass();
                Integer b2 = utcOffsetFieldContainer.getB();
                if ((b2 != null ? b2.intValue() : 0) == 0) {
                    Integer c2 = utcOffsetFieldContainer.getC();
                    if ((c2 != null ? c2.intValue() : 0) == 0) {
                        Integer d = utcOffsetFieldContainer.getD();
                        if ((d != null ? d.intValue() : 0) == 0) {
                            return true;
                        }
                    }
                }
                return false;
            }
        };
        a = new UnsignedFieldSpec(new PropertyAccessor(OffsetFields$totalHoursAbs$1.n), 0, 18, r4, 8);
        b = new UnsignedFieldSpec(new PropertyAccessor(OffsetFields$minutesOfHour$1.n), 0, 59, r4, 8);
        c = new UnsignedFieldSpec(new PropertyAccessor(OffsetFields$secondsOfMinute$1.n), 0, 59, r4, 8);
    }
}
