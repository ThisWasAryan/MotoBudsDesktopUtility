package androidx.appfunctions.metadata;

import androidx.annotation.RestrictTo;
import androidx.appsearch.app.DocumentClassFactory;
import androidx.appsearch.app.DocumentClassMappingContext;
import androidx.appsearch.app.GenericDocument;
import androidx.appsearch.safeparcel.GenericDocumentParcel;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: renamed from: androidx.appfunctions.metadata.$$__AppSearch__AppFunctionComponentsMetadataDocument, reason: invalid class name */
/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public final class C$$__AppSearch__AppFunctionComponentsMetadataDocument implements DocumentClassFactory<AppFunctionComponentsMetadataDocument> {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.util.ArrayList] */
    @Override // androidx.appsearch.app.DocumentClassFactory
    public final Object a(GenericDocument genericDocument, DocumentClassMappingContext documentClassMappingContext) {
        GenericDocumentParcel genericDocumentParcel = genericDocument.a;
        String str = genericDocumentParcel.f;
        String str2 = genericDocumentParcel.g;
        GenericDocument[] genericDocumentArrE = genericDocument.e("dataTypes");
        ?? arrayList = Collections.EMPTY_LIST;
        if (genericDocumentArrE != null) {
            arrayList = new ArrayList(genericDocumentArrE.length);
            for (GenericDocument genericDocument2 : genericDocumentArrE) {
                arrayList.add((AppFunctionNamedDataTypeMetadataDocument) genericDocument2.k(AppFunctionNamedDataTypeMetadataDocument.class, documentClassMappingContext));
            }
        }
        return new AppFunctionComponentsMetadataDocument(str, arrayList, str2);
    }

    @Override // androidx.appsearch.app.DocumentClassFactory
    public final String b() {
        return "AppFunctionComponentsMetadataDocument";
    }
}
