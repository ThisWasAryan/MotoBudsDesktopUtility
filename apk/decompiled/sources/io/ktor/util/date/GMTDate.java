package io.ktor.util.date;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.l;
import defpackage.v5;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u00022\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, d2 = {"Lio/ktor/util/date/GMTDate;", "", "Companion", "$serializer", "ktor-utils"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@Serializable
public final /* data */ class GMTDate implements Comparable<GMTDate> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();
    public static final Lazy[] o;
    public final int f;
    public final int g;
    public final int h;
    public final WeekDay i;
    public final int j;
    public final int k;
    public final Month l;
    public final int m;
    public final long n;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001J\u0013\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lio/ktor/util/date/GMTDate$Companion;", "", "Lkotlinx/serialization/KSerializer;", "Lio/ktor/util/date/GMTDate;", "serializer", "()Lkotlinx/serialization/KSerializer;", "ktor-utils"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
        @NotNull
        public final KSerializer<GMTDate> serializer() {
            return GMTDate$$serializer.a;
        }
    }

    static {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.f;
        o = new Lazy[]{null, null, null, LazyKt.a(lazyThreadSafetyMode, new v5(10)), null, null, LazyKt.a(lazyThreadSafetyMode, new v5(11)), null, null};
        DateJvmKt.b(0L);
    }

    public /* synthetic */ GMTDate(int i, int i2, int i3, int i4, WeekDay weekDay, int i5, int i6, Month month, int i7, long j) {
        if (511 != (i & 511)) {
            PluginExceptionsKt.a(i, 511, GMTDate$$serializer.a.getDescriptor());
            throw null;
        }
        this.f = i2;
        this.g = i3;
        this.h = i4;
        this.i = weekDay;
        this.j = i5;
        this.k = i6;
        this.l = month;
        this.m = i7;
        this.n = j;
    }

    @Override // java.lang.Comparable
    public final int compareTo(GMTDate gMTDate) {
        GMTDate gMTDate2 = gMTDate;
        gMTDate2.getClass();
        return Intrinsics.c(this.n, gMTDate2.n);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GMTDate)) {
            return false;
        }
        GMTDate gMTDate = (GMTDate) obj;
        return this.f == gMTDate.f && this.g == gMTDate.g && this.h == gMTDate.h && this.i == gMTDate.i && this.j == gMTDate.j && this.k == gMTDate.k && this.l == gMTDate.l && this.m == gMTDate.m && this.n == gMTDate.n;
    }

    public final int hashCode() {
        return Long.hashCode(this.n) + l.a(this.m, (this.l.hashCode() + l.a(this.k, l.a(this.j, (this.i.hashCode() + l.a(this.h, l.a(this.g, Integer.hashCode(this.f) * 31, 31), 31)) * 31, 31), 31)) * 31, 31);
    }

    public final String toString() {
        return "GMTDate(seconds=" + this.f + ", minutes=" + this.g + ", hours=" + this.h + ", dayOfWeek=" + this.i + ", dayOfMonth=" + this.j + ", dayOfYear=" + this.k + ", month=" + this.l + ", year=" + this.m + ", timestamp=" + this.n + ')';
    }

    public GMTDate(int i, int i2, int i3, WeekDay weekDay, int i4, int i5, Month month, int i6, long j) {
        weekDay.getClass();
        month.getClass();
        this.f = i;
        this.g = i2;
        this.h = i3;
        this.i = weekDay;
        this.j = i4;
        this.k = i5;
        this.l = month;
        this.m = i6;
        this.n = j;
    }
}
