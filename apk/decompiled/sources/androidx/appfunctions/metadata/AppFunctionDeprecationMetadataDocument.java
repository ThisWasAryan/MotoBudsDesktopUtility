package androidx.appfunctions.metadata;

import androidx.appsearch.annotation.Document;
import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.l;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Document
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/appfunctions/metadata/AppFunctionDeprecationMetadataDocument;", "", "appfunctions"}, k = 1, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
public final /* data */ class AppFunctionDeprecationMetadataDocument {
    public final String a;
    public final String b;
    public final String c;

    public AppFunctionDeprecationMetadataDocument(String str, String str2, String str3) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AppFunctionDeprecationMetadataDocument)) {
            return false;
        }
        AppFunctionDeprecationMetadataDocument appFunctionDeprecationMetadataDocument = (AppFunctionDeprecationMetadataDocument) obj;
        return Intrinsics.a(this.a, appFunctionDeprecationMetadataDocument.a) && Intrinsics.a(this.b, appFunctionDeprecationMetadataDocument.b) && Intrinsics.a(this.c, appFunctionDeprecationMetadataDocument.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + l.e(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AppFunctionDeprecationMetadataDocument(namespace=");
        sb.append(this.a);
        sb.append(", id=");
        sb.append(this.b);
        sb.append(", message=");
        return l.o(sb, this.c, ')');
    }
}
