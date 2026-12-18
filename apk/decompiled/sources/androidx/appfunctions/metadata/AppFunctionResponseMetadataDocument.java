package androidx.appfunctions.metadata;

import androidx.appsearch.annotation.Document;
import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.l;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Document
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/appfunctions/metadata/AppFunctionResponseMetadataDocument;", "", "appfunctions"}, k = 1, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
public final /* data */ class AppFunctionResponseMetadataDocument {
    public final String a;
    public final String b;
    public final AppFunctionDataTypeMetadataDocument c;
    public final String d;

    public AppFunctionResponseMetadataDocument(AppFunctionDataTypeMetadataDocument appFunctionDataTypeMetadataDocument, String str, String str2, String str3) {
        str.getClass();
        str2.getClass();
        appFunctionDataTypeMetadataDocument.getClass();
        this.a = str;
        this.b = str2;
        this.c = appFunctionDataTypeMetadataDocument;
        this.d = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AppFunctionResponseMetadataDocument)) {
            return false;
        }
        AppFunctionResponseMetadataDocument appFunctionResponseMetadataDocument = (AppFunctionResponseMetadataDocument) obj;
        return Intrinsics.a(this.a, appFunctionResponseMetadataDocument.a) && Intrinsics.a(this.b, appFunctionResponseMetadataDocument.b) && Intrinsics.a(this.c, appFunctionResponseMetadataDocument.c) && Intrinsics.a(this.d, appFunctionResponseMetadataDocument.d);
    }

    public final int hashCode() {
        int iHashCode = (this.c.hashCode() + l.e(this.b, this.a.hashCode() * 31, 31)) * 31;
        String str = this.d;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AppFunctionResponseMetadataDocument(namespace=");
        sb.append(this.a);
        sb.append(", id=");
        sb.append(this.b);
        sb.append(", valueType=");
        sb.append(this.c);
        sb.append(", description=");
        return l.o(sb, this.d, ')');
    }
}
