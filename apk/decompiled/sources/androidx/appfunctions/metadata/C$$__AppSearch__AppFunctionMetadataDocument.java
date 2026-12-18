package androidx.appfunctions.metadata;

import androidx.annotation.RestrictTo;
import androidx.appsearch.app.DocumentClassFactory;
import androidx.appsearch.app.DocumentClassMappingContext;
import androidx.appsearch.app.GenericDocument;
import androidx.appsearch.safeparcel.GenericDocumentParcel;
import com.motorola.uxcore.sdk.model.JsonConstants;
import java.util.ArrayList;

/* JADX INFO: renamed from: androidx.appfunctions.metadata.$$__AppSearch__AppFunctionMetadataDocument, reason: invalid class name */
/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public final class C$$__AppSearch__AppFunctionMetadataDocument implements DocumentClassFactory<AppFunctionMetadataDocument> {
    @Override // androidx.appsearch.app.DocumentClassFactory
    public final Object a(GenericDocument genericDocument, DocumentClassMappingContext documentClassMappingContext) {
        ArrayList arrayList;
        GenericDocumentParcel genericDocumentParcel = genericDocument.a;
        String str = genericDocumentParcel.f;
        String str2 = genericDocumentParcel.g;
        boolean zC = genericDocument.c("enabledByDefault");
        String[] strArrH = genericDocument.h("schemaCategory");
        String str3 = (strArrH == null || strArrH.length == 0) ? null : strArrH[0];
        String[] strArrH2 = genericDocument.h("schemaName");
        String str4 = (strArrH2 == null || strArrH2.length == 0) ? null : strArrH2[0];
        long[] jArr = (long[]) GenericDocument.j("schemaVersion", genericDocument.b("schemaVersion"), long[].class);
        Long lValueOf = (jArr == null || jArr.length == 0) ? null : Long.valueOf(jArr[0]);
        GenericDocument[] genericDocumentArrE = genericDocument.e("parameters");
        if (genericDocumentArrE != null) {
            ArrayList arrayList2 = new ArrayList(genericDocumentArrE.length);
            for (GenericDocument genericDocument2 : genericDocumentArrE) {
                arrayList2.add((AppFunctionParameterMetadataDocument) genericDocument2.k(AppFunctionParameterMetadataDocument.class, documentClassMappingContext));
            }
            arrayList = arrayList2;
        } else {
            arrayList = null;
        }
        GenericDocument genericDocumentD = genericDocument.d(JsonConstants.KEY_RESPONSE);
        AppFunctionResponseMetadataDocument appFunctionResponseMetadataDocument = genericDocumentD != null ? (AppFunctionResponseMetadataDocument) genericDocumentD.k(AppFunctionResponseMetadataDocument.class, documentClassMappingContext) : null;
        String[] strArrH3 = genericDocument.h("description");
        String str5 = (strArrH3 == null || strArrH3.length == 0) ? null : strArrH3[0];
        GenericDocument genericDocumentD2 = genericDocument.d("deprecation");
        return new AppFunctionMetadataDocument(str, str2, zC, str3, str4, lValueOf, arrayList, appFunctionResponseMetadataDocument, str5, genericDocumentD2 != null ? (AppFunctionDeprecationMetadataDocument) genericDocumentD2.k(AppFunctionDeprecationMetadataDocument.class, documentClassMappingContext) : null);
    }

    @Override // androidx.appsearch.app.DocumentClassFactory
    public final String b() {
        return "AppFunctionStaticMetadata";
    }
}
