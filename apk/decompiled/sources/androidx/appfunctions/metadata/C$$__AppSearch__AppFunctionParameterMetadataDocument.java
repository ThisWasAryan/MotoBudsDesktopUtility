package androidx.appfunctions.metadata;

import androidx.annotation.RestrictTo;
import androidx.appsearch.app.DocumentClassFactory;
import androidx.appsearch.app.DocumentClassMappingContext;
import androidx.appsearch.app.GenericDocument;
import androidx.appsearch.safeparcel.GenericDocumentParcel;

/* JADX INFO: renamed from: androidx.appfunctions.metadata.$$__AppSearch__AppFunctionParameterMetadataDocument, reason: invalid class name */
/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public final class C$$__AppSearch__AppFunctionParameterMetadataDocument implements DocumentClassFactory<AppFunctionParameterMetadataDocument> {
    @Override // androidx.appsearch.app.DocumentClassFactory
    public final Object a(GenericDocument genericDocument, DocumentClassMappingContext documentClassMappingContext) {
        GenericDocumentParcel genericDocumentParcel = genericDocument.a;
        String str = genericDocumentParcel.f;
        String str2 = genericDocumentParcel.g;
        String[] strArrH = genericDocument.h("name");
        String str3 = null;
        String str4 = (strArrH == null || strArrH.length == 0) ? null : strArrH[0];
        boolean zC = genericDocument.c("isRequired");
        GenericDocument genericDocumentD = genericDocument.d("dataTypeMetadata");
        AppFunctionDataTypeMetadataDocument appFunctionDataTypeMetadataDocument = genericDocumentD != null ? (AppFunctionDataTypeMetadataDocument) genericDocumentD.k(AppFunctionDataTypeMetadataDocument.class, documentClassMappingContext) : null;
        String[] strArrH2 = genericDocument.h("description");
        if (strArrH2 != null && strArrH2.length != 0) {
            str3 = strArrH2[0];
        }
        return new AppFunctionParameterMetadataDocument(str, str2, str4, zC, appFunctionDataTypeMetadataDocument, str3);
    }

    @Override // androidx.appsearch.app.DocumentClassFactory
    public final String b() {
        return "AppFunctionParameterMetadataDocument";
    }
}
