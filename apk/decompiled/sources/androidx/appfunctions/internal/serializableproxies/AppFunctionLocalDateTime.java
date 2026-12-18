package androidx.appfunctions.internal.serializableproxies;

import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.appfunctions.AppFunctionSerializableProxy;
import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.l;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Landroidx/appfunctions/internal/serializableproxies/AppFunctionLocalDateTime;", "", "Companion", "appfunctions"}, k = 1, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
@RequiresApi
@AppFunctionSerializableProxy
@RestrictTo
public final /* data */ class AppFunctionLocalDateTime {

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/appfunctions/internal/serializableproxies/AppFunctionLocalDateTime$Companion;", "", "appfunctions"}, k = 1, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof AppFunctionLocalDateTime);
    }

    public final int hashCode() {
        return Integer.hashCode(0) + l.a(0, l.a(0, l.a(0, l.a(0, l.a(0, Integer.hashCode(0) * 31, 31), 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AppFunctionLocalDateTime(year=");
        sb.append(0);
        sb.append(", month=");
        sb.append(0);
        sb.append(", dayOfMonth=");
        sb.append(0);
        sb.append(", hour=");
        sb.append(0);
        sb.append(", minute=");
        sb.append(0);
        sb.append(", second=");
        sb.append(0);
        sb.append(", nanoOfSecond=");
        return l.n(sb, 0, ')');
    }
}
