package kotlinx.datetime;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lkotlinx/datetime/DateTimePeriodImpl;", "Lkotlinx/datetime/DateTimePeriod;", "kotlinx-datetime"}, k = 1, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
final class DateTimePeriodImpl extends DateTimePeriod {
    public final int a;
    public final int b;
    public final long c;

    public DateTimePeriodImpl(int i, int i2, long j) {
        this.a = i;
        this.b = i2;
        this.c = j;
    }

    @Override // kotlinx.datetime.DateTimePeriod
    /* JADX INFO: renamed from: a, reason: from getter */
    public final int getB() {
        return this.b;
    }

    @Override // kotlinx.datetime.DateTimePeriod
    /* JADX INFO: renamed from: g, reason: from getter */
    public final int getA() {
        return this.a;
    }

    @Override // kotlinx.datetime.DateTimePeriod
    /* JADX INFO: renamed from: h, reason: from getter */
    public final long getC() {
        return this.c;
    }
}
