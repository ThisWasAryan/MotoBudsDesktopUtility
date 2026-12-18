package androidx.appfunctions.metadata;

import androidx.annotation.RestrictTo;
import androidx.appsearch.app.DocumentClassFactory;
import androidx.appsearch.app.DocumentClassMappingContext;
import androidx.appsearch.app.GenericDocument;
import androidx.appsearch.safeparcel.GenericDocumentParcel;

/* JADX INFO: renamed from: androidx.appfunctions.metadata.$$__AppSearch__AppFunctionResponseMetadataDocument, reason: invalid class name */
/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public final class C$$__AppSearch__AppFunctionResponseMetadataDocument implements DocumentClassFactory<AppFunctionResponseMetadataDocument> {
    @Override // androidx.appsearch.app.DocumentClassFactory
    public final Object a(GenericDocument genericDocument, DocumentClassMappingContext documentClassMappingContext) {
        GenericDocumentParcel genericDocumentParcel = genericDocument.a;
        String str = genericDocumentParcel.f;
        String str2 = genericDocumentParcel.g;
        GenericDocument genericDocumentD = genericDocument.d("valueType");
        String str3 = null;
        AppFunctionDataTypeMetadataDocument appFunctionDataTypeMetadataDocument = genericDocumentD != null ? (AppFunctionDataTypeMetadataDocument) genericDocumentD.k(AppFunctionDataTypeMetadataDocument.class, documentClassMappingContext) : null;
        String[] strArrH = genericDocument.h("description");
        if (strArrH != null && strArrH.length != 0) {
            str3 = strArrH[0];
        }
        return new AppFunctionResponseMetadataDocument(appFunctionDataTypeMetadataDocument, str, str2, str3);
    }

    @Override // androidx.appsearch.app.DocumentClassFactory
    public final String b() {
        return "AppFunctionResponseMetadataDocument";
    }
}
