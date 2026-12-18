package androidx.appfunctions.metadata;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.l;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/appfunctions/metadata/AppFunctionName;", "", "appfunctions"}, k = 1, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
public final class AppFunctionName {
    public final String a;
    public final String b;

    public AppFunctionName(String str, String str2) {
        str.getClass();
        str2.getClass();
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!AppFunctionName.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        obj.getClass();
        AppFunctionName appFunctionName = (AppFunctionName) obj;
        return Intrinsics.a(this.a, appFunctionName.a) && Intrinsics.a(this.b, appFunctionName.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AppFunctionName(packageName='");
        sb.append(this.a);
        sb.append("', functionIdentifier='");
        return l.p(sb, this.b, "')");
    }
}
