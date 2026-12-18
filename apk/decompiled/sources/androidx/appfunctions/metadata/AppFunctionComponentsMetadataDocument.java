package androidx.appfunctions.metadata;

import androidx.appsearch.annotation.Document;
import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.l;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Document
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/appfunctions/metadata/AppFunctionComponentsMetadataDocument;", "", "appfunctions"}, k = 1, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final /* data */ class AppFunctionComponentsMetadataDocument {
    public final String a;
    public final String b;
    public final List c;

    public AppFunctionComponentsMetadataDocument(String str, List list, String str2) {
        str.getClass();
        str2.getClass();
        list.getClass();
        this.a = str;
        this.b = str2;
        this.c = list;
    }

    public final AppFunctionComponentsMetadata a() {
        List<AppFunctionNamedDataTypeMetadataDocument> list = this.c;
        int iE = MapsKt.e(CollectionsKt.o(list, 10));
        if (iE < 16) {
            iE = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iE);
        for (AppFunctionNamedDataTypeMetadataDocument appFunctionNamedDataTypeMetadataDocument : list) {
            linkedHashMap.put(appFunctionNamedDataTypeMetadataDocument.c, appFunctionNamedDataTypeMetadataDocument.d.a());
        }
        return new AppFunctionComponentsMetadata(linkedHashMap);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AppFunctionComponentsMetadataDocument)) {
            return false;
        }
        AppFunctionComponentsMetadataDocument appFunctionComponentsMetadataDocument = (AppFunctionComponentsMetadataDocument) obj;
        return Intrinsics.a(this.a, appFunctionComponentsMetadataDocument.a) && Intrinsics.a(this.b, appFunctionComponentsMetadataDocument.b) && Intrinsics.a(this.c, appFunctionComponentsMetadataDocument.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + l.e(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        return "AppFunctionComponentsMetadataDocument(namespace=" + this.a + ", id=" + this.b + ", dataTypes=" + this.c + ')';
    }
}
