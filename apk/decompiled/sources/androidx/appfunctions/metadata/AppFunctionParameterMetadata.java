package androidx.appfunctions.metadata;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.l;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/appfunctions/metadata/AppFunctionParameterMetadata;", "", "appfunctions"}, k = 1, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
public final class AppFunctionParameterMetadata {
    public final String a;
    public final boolean b;
    public final AppFunctionDataTypeMetadata c;
    public final String d;

    public AppFunctionParameterMetadata(String str, boolean z, AppFunctionDataTypeMetadata appFunctionDataTypeMetadata, String str2) {
        str.getClass();
        this.a = str;
        this.b = z;
        this.c = appFunctionDataTypeMetadata;
        this.d = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!AppFunctionParameterMetadata.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        obj.getClass();
        AppFunctionParameterMetadata appFunctionParameterMetadata = (AppFunctionParameterMetadata) obj;
        return Intrinsics.a(this.a, appFunctionParameterMetadata.a) && this.b == appFunctionParameterMetadata.b && this.c.equals(appFunctionParameterMetadata.c) && this.d.equals(appFunctionParameterMetadata.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + ((this.c.hashCode() + l.c(this.a.hashCode() * 31, 31, this.b)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AppFunctionParameterMetadata(name=");
        sb.append(this.a);
        sb.append(", isRequired=");
        sb.append(this.b);
        sb.append(", dataType=");
        sb.append(this.c);
        sb.append(",description=");
        return l.o(sb, this.d, ')');
    }
}
