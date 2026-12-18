package androidx.appfunctions.metadata;

import androidx.annotation.RestrictTo;
import androidx.appsearch.app.DocumentClassFactory;
import androidx.appsearch.app.DocumentClassMappingContext;
import androidx.appsearch.app.GenericDocument;
import androidx.appsearch.safeparcel.GenericDocumentParcel;

/* JADX INFO: renamed from: androidx.appfunctions.metadata.$$__AppSearch__AppFunctionRuntimeMetadata, reason: invalid class name */
/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public final class C$$__AppSearch__AppFunctionRuntimeMetadata implements DocumentClassFactory<AppFunctionRuntimeMetadata> {
    @Override // androidx.appsearch.app.DocumentClassFactory
    public final Object a(GenericDocument genericDocument, DocumentClassMappingContext documentClassMappingContext) {
        GenericDocumentParcel genericDocumentParcel = genericDocument.a;
        String str = genericDocumentParcel.g;
        String str2 = genericDocumentParcel.f;
        String[] strArrH = genericDocument.h("functionId");
        String str3 = null;
        String str4 = (strArrH == null || strArrH.length == 0) ? null : strArrH[0];
        String[] strArrH2 = genericDocument.h("packageName");
        String str5 = (strArrH2 == null || strArrH2.length == 0) ? null : strArrH2[0];
        long jF = genericDocument.f("enabled");
        String[] strArrH3 = genericDocument.h("appFunctionStaticMetadataQualifiedId");
        if (strArrH3 != null && strArrH3.length != 0) {
            str3 = strArrH3[0];
        }
        return new AppFunctionRuntimeMetadata(str, str2, str4, str5, jF, str3);
    }

    @Override // androidx.appsearch.app.DocumentClassFactory
    public final String b() {
        return "AppFunctionRuntimeMetadata";
    }
}
