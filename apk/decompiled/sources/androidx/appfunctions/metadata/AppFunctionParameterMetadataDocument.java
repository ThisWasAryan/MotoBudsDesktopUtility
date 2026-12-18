package androidx.appfunctions.metadata;

import androidx.appsearch.annotation.Document;
import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.l;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Document
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/appfunctions/metadata/AppFunctionParameterMetadataDocument;", "", "appfunctions"}, k = 1, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
public final /* data */ class AppFunctionParameterMetadataDocument {
    public final String a;
    public final String b;
    public final String c;
    public final boolean d;
    public final AppFunctionDataTypeMetadataDocument e;
    public final String f;

    public AppFunctionParameterMetadataDocument(String str, String str2, String str3, boolean z, AppFunctionDataTypeMetadataDocument appFunctionDataTypeMetadataDocument, String str4) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        appFunctionDataTypeMetadataDocument.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = z;
        this.e = appFunctionDataTypeMetadataDocument;
        this.f = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AppFunctionParameterMetadataDocument)) {
            return false;
        }
        AppFunctionParameterMetadataDocument appFunctionParameterMetadataDocument = (AppFunctionParameterMetadataDocument) obj;
        return Intrinsics.a(this.a, appFunctionParameterMetadataDocument.a) && Intrinsics.a(this.b, appFunctionParameterMetadataDocument.b) && Intrinsics.a(this.c, appFunctionParameterMetadataDocument.c) && this.d == appFunctionParameterMetadataDocument.d && Intrinsics.a(this.e, appFunctionParameterMetadataDocument.e) && Intrinsics.a(this.f, appFunctionParameterMetadataDocument.f);
    }

    public final int hashCode() {
        int iHashCode = (this.e.hashCode() + l.c(l.e(this.c, l.e(this.b, this.a.hashCode() * 31, 31), 31), 31, this.d)) * 31;
        String str = this.f;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AppFunctionParameterMetadataDocument(namespace=");
        sb.append(this.a);
        sb.append(", id=");
        sb.append(this.b);
        sb.append(", name=");
        sb.append(this.c);
        sb.append(", isRequired=");
        sb.append(this.d);
        sb.append(", dataTypeMetadata=");
        sb.append(this.e);
        sb.append(", description=");
        return l.o(sb, this.f, ')');
    }
}
