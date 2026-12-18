package androidx.appfunctions.metadata;

import androidx.appsearch.annotation.Document;
import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.l;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Document
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/appfunctions/metadata/AppFunctionMetadataDocument;", "", "appfunctions"}, k = 1, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
public final /* data */ class AppFunctionMetadataDocument {
    public final String a;
    public final String b;
    public final boolean c;
    public final String d;
    public final String e;
    public final Long f;
    public final List g;
    public final AppFunctionResponseMetadataDocument h;
    public final String i;
    public final AppFunctionDeprecationMetadataDocument j;

    public AppFunctionMetadataDocument(String str, String str2, boolean z, String str3, String str4, Long l, ArrayList arrayList, AppFunctionResponseMetadataDocument appFunctionResponseMetadataDocument, String str5, AppFunctionDeprecationMetadataDocument appFunctionDeprecationMetadataDocument) {
        str.getClass();
        str2.getClass();
        this.a = str;
        this.b = str2;
        this.c = z;
        this.d = str3;
        this.e = str4;
        this.f = l;
        this.g = arrayList;
        this.h = appFunctionResponseMetadataDocument;
        this.i = str5;
        this.j = appFunctionDeprecationMetadataDocument;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AppFunctionMetadataDocument)) {
            return false;
        }
        AppFunctionMetadataDocument appFunctionMetadataDocument = (AppFunctionMetadataDocument) obj;
        return Intrinsics.a(this.a, appFunctionMetadataDocument.a) && Intrinsics.a(this.b, appFunctionMetadataDocument.b) && this.c == appFunctionMetadataDocument.c && Intrinsics.a(this.d, appFunctionMetadataDocument.d) && Intrinsics.a(this.e, appFunctionMetadataDocument.e) && Intrinsics.a(this.f, appFunctionMetadataDocument.f) && Intrinsics.a(this.g, appFunctionMetadataDocument.g) && Intrinsics.a(this.h, appFunctionMetadataDocument.h) && Intrinsics.a(this.i, appFunctionMetadataDocument.i) && Intrinsics.a(this.j, appFunctionMetadataDocument.j);
    }

    public final int hashCode() {
        int iC = l.c(l.e(this.b, this.a.hashCode() * 31, 31), 31, this.c);
        String str = this.d;
        int iHashCode = (iC + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.e;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Long l = this.f;
        int iHashCode3 = (iHashCode2 + (l == null ? 0 : l.hashCode())) * 31;
        List list = this.g;
        int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        AppFunctionResponseMetadataDocument appFunctionResponseMetadataDocument = this.h;
        int iHashCode5 = (iHashCode4 + (appFunctionResponseMetadataDocument == null ? 0 : appFunctionResponseMetadataDocument.hashCode())) * 31;
        String str3 = this.i;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        AppFunctionDeprecationMetadataDocument appFunctionDeprecationMetadataDocument = this.j;
        return iHashCode6 + (appFunctionDeprecationMetadataDocument != null ? appFunctionDeprecationMetadataDocument.hashCode() : 0);
    }

    public final String toString() {
        return "AppFunctionMetadataDocument(namespace=" + this.a + ", id=" + this.b + ", isEnabledByDefault=" + this.c + ", schemaCategory=" + this.d + ", schemaName=" + this.e + ", schemaVersion=" + this.f + ", parameters=" + this.g + ", response=" + this.h + ", description=" + this.i + ", deprecation=" + this.j + ')';
    }
}
