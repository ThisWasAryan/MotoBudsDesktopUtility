package androidx.appfunctions.metadata;

import androidx.appsearch.annotation.Document;
import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.l;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Document
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/appfunctions/metadata/AppFunctionNamedDataTypeMetadataDocument;", "", "appfunctions"}, k = 1, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
public final /* data */ class AppFunctionNamedDataTypeMetadataDocument {
    public final String a;
    public final String b;
    public final String c;
    public final AppFunctionDataTypeMetadataDocument d;

    public AppFunctionNamedDataTypeMetadataDocument(AppFunctionDataTypeMetadataDocument appFunctionDataTypeMetadataDocument, String str, String str2, String str3) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        appFunctionDataTypeMetadataDocument.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = appFunctionDataTypeMetadataDocument;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AppFunctionNamedDataTypeMetadataDocument)) {
            return false;
        }
        AppFunctionNamedDataTypeMetadataDocument appFunctionNamedDataTypeMetadataDocument = (AppFunctionNamedDataTypeMetadataDocument) obj;
        return Intrinsics.a(this.a, appFunctionNamedDataTypeMetadataDocument.a) && Intrinsics.a(this.b, appFunctionNamedDataTypeMetadataDocument.b) && Intrinsics.a(this.c, appFunctionNamedDataTypeMetadataDocument.c) && Intrinsics.a(this.d, appFunctionNamedDataTypeMetadataDocument.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + l.e(this.c, l.e(this.b, this.a.hashCode() * 31, 31), 31);
    }

    public final String toString() {
        return "AppFunctionNamedDataTypeMetadataDocument(namespace=" + this.a + ", id=" + this.b + ", name=" + this.c + ", dataTypeMetadata=" + this.d + ')';
    }
}
