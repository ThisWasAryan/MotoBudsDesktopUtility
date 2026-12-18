package androidx.appfunctions.metadata;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.l;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/appfunctions/metadata/AppFunctionSchemaMetadata;", "", "appfunctions"}, k = 1, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
public final class AppFunctionSchemaMetadata {
    public final String a;
    public final String b;
    public final long c;

    public AppFunctionSchemaMetadata(long j, String str, String str2) {
        this.a = str;
        this.b = str2;
        this.c = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!AppFunctionSchemaMetadata.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        obj.getClass();
        AppFunctionSchemaMetadata appFunctionSchemaMetadata = (AppFunctionSchemaMetadata) obj;
        return this.c == appFunctionSchemaMetadata.c && this.a.equals(appFunctionSchemaMetadata.a) && this.b.equals(appFunctionSchemaMetadata.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + l.e(this.a, Long.hashCode(this.c) * 31, 31);
    }

    public final String toString() {
        return "AppFunctionSchemaMetadata(category='" + this.a + "', name='" + this.b + "', version=" + this.c + ')';
    }
}
