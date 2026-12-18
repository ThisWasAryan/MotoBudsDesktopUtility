package androidx.appfunctions.metadata;

import androidx.annotation.RestrictTo;
import androidx.appsearch.app.DocumentClassFactory;
import androidx.appsearch.app.DocumentClassMappingContext;
import androidx.appsearch.app.GenericDocument;
import androidx.appsearch.safeparcel.GenericDocumentParcel;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: androidx.appfunctions.metadata.$$__AppSearch__AppFunctionDataTypeMetadataDocument, reason: invalid class name */
/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public final class C$$__AppSearch__AppFunctionDataTypeMetadataDocument implements DocumentClassFactory<AppFunctionDataTypeMetadataDocument> {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r11v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v7, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r12v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v3, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r8v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r9v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v4, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r9v5, types: [java.util.ArrayList] */
    @Override // androidx.appsearch.app.DocumentClassFactory
    public final Object a(GenericDocument genericDocument, DocumentClassMappingContext documentClassMappingContext) {
        GenericDocumentParcel genericDocumentParcel = genericDocument.a;
        String str = genericDocumentParcel.f;
        String str2 = genericDocumentParcel.g;
        int iF = (int) genericDocument.f("type");
        GenericDocument genericDocumentD = genericDocument.d("itemType");
        AppFunctionDataTypeMetadataDocument appFunctionDataTypeMetadataDocument = genericDocumentD != null ? (AppFunctionDataTypeMetadataDocument) genericDocumentD.k(AppFunctionDataTypeMetadataDocument.class, documentClassMappingContext) : null;
        GenericDocument[] genericDocumentArrE = genericDocument.e("properties");
        ?? arrayList = Collections.EMPTY_LIST;
        if (genericDocumentArrE != null) {
            arrayList = new ArrayList(genericDocumentArrE.length);
            for (GenericDocument genericDocument2 : genericDocumentArrE) {
                arrayList.add((AppFunctionNamedDataTypeMetadataDocument) genericDocument2.k(AppFunctionNamedDataTypeMetadataDocument.class, documentClassMappingContext));
            }
        }
        ?? r8 = arrayList;
        GenericDocument[] genericDocumentArrE2 = genericDocument.e("allOf");
        ?? arrayList2 = Collections.EMPTY_LIST;
        if (genericDocumentArrE2 != null) {
            arrayList2 = new ArrayList(genericDocumentArrE2.length);
            for (GenericDocument genericDocument3 : genericDocumentArrE2) {
                arrayList2.add((AppFunctionDataTypeMetadataDocument) genericDocument3.k(AppFunctionDataTypeMetadataDocument.class, documentClassMappingContext));
            }
        }
        ?? r9 = arrayList2;
        GenericDocument[] genericDocumentArrE3 = genericDocument.e("oneOf");
        ?? arrayList3 = Collections.EMPTY_LIST;
        if (genericDocumentArrE3 != null) {
            arrayList3 = new ArrayList(genericDocumentArrE3.length);
            for (GenericDocument genericDocument4 : genericDocumentArrE3) {
                arrayList3.add((AppFunctionDataTypeMetadataDocument) genericDocument4.k(AppFunctionDataTypeMetadataDocument.class, documentClassMappingContext));
            }
        }
        String[] strArrH = genericDocument.h("required");
        List listAsList = Collections.EMPTY_LIST;
        List listAsList2 = strArrH != null ? Arrays.asList(strArrH) : listAsList;
        String[] strArrH2 = genericDocument.h("dataTypeReference");
        String str3 = (strArrH2 == null || strArrH2.length == 0) ? null : strArrH2[0];
        boolean zC = genericDocument.c("isNullable");
        String[] strArrH3 = genericDocument.h("objectQualifiedName");
        String str4 = (strArrH3 == null || strArrH3.length == 0) ? null : strArrH3[0];
        String[] strArrH4 = genericDocument.h("description");
        String str5 = (strArrH4 == null || strArrH4.length == 0) ? null : strArrH4[0];
        String[] strArrH5 = genericDocument.h("enumValues");
        if (strArrH5 != null) {
            listAsList = Arrays.asList(strArrH5);
        }
        return new AppFunctionDataTypeMetadataDocument(str, str2, iF, appFunctionDataTypeMetadataDocument, r8, r9, arrayList3, listAsList2, str3, zC, str4, str5, listAsList);
    }

    @Override // androidx.appsearch.app.DocumentClassFactory
    public final String b() {
        return "AppFunctionDataTypeMetadataDocument";
    }
}
