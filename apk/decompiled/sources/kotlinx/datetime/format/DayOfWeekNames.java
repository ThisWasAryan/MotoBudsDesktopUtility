package kotlinx.datetime.format;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import defpackage.l;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntProgressionIterator;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lkotlinx/datetime/format/DayOfWeekNames;", "", "Companion", "kotlinx-datetime"}, k = 1, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class DayOfWeekNames {
    public static final DayOfWeekNames b;
    public final List a;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lkotlinx/datetime/format/DayOfWeekNames$Companion;", "", "kotlinx-datetime"}, k = 1, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    /* JADX INFO: renamed from: kotlinx.datetime.format.DayOfWeekNames$toString$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
    final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<String, String> {
        public static final AnonymousClass1 n = new AnonymousClass1(1, String.class, "toString", "toString()Ljava/lang/String;", 0);

        @Override // kotlin.jvm.functions.Function1
        public final Object i(Object obj) {
            String str = (String) obj;
            str.getClass();
            return str.toString();
        }
    }

    static {
        new DayOfWeekNames(CollectionsKt.H("Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday", "Sunday"));
        b = new DayOfWeekNames(CollectionsKt.H("Mon", "Tue", "Wed", "Thu", "Fri", "Sat", "Sun"));
    }

    public DayOfWeekNames(List list) {
        this.a = list;
        if (list.size() != 7) {
            j.x("Day of week names must contain exactly 7 elements");
            throw null;
        }
        IntProgressionIterator it = CollectionsKt.z(list).iterator();
        while (it.h) {
            int iNextInt = it.nextInt();
            if (((CharSequence) this.a.get(iNextInt)).length() <= 0) {
                j.x("A day-of-week name can not be empty");
                throw null;
            }
            for (int i = 0; i < iNextInt; i++) {
                if (Intrinsics.a(this.a.get(iNextInt), this.a.get(i))) {
                    j.v(l.p(new StringBuilder("Day-of-week names must be unique, but '"), (String) this.a.get(iNextInt), "' was repeated"));
                    throw null;
                }
            }
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof DayOfWeekNames) {
            return this.a.equals(((DayOfWeekNames) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return CollectionsKt.D(this.a, ", ", "DayOfWeekNames(", ")", AnonymousClass1.n, 24);
    }
}
