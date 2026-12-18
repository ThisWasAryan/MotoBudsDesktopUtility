package androidx.appsearch.usagereporting;

import androidx.appsearch.app.DocumentClassFactory;
import androidx.appsearch.app.DocumentClassMappingContext;
import androidx.appsearch.app.GenericDocument;
import androidx.appsearch.safeparcel.GenericDocumentParcel;

/* JADX INFO: renamed from: androidx.appsearch.usagereporting.$$__AppSearch__ClickAction, reason: invalid class name */
/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public final class C$$__AppSearch__ClickAction implements DocumentClassFactory<ClickAction> {
    @Override // androidx.appsearch.app.DocumentClassFactory
    public final Object a(GenericDocument genericDocument, DocumentClassMappingContext documentClassMappingContext) {
        GenericDocumentParcel genericDocumentParcel = genericDocument.a;
        String str = genericDocumentParcel.f;
        String str2 = genericDocumentParcel.g;
        long j = genericDocumentParcel.i;
        int iF = (int) genericDocument.f("actionType");
        String[] strArrH = genericDocument.h("query");
        if (strArrH != null && strArrH.length != 0) {
            String str3 = strArrH[0];
        }
        String[] strArrH2 = genericDocument.h("referencedQualifiedId");
        if (strArrH2 != null && strArrH2.length != 0) {
            String str4 = strArrH2[0];
        }
        genericDocument.f("resultRankInBlock");
        genericDocument.f("resultRankGlobal");
        genericDocument.f("timeStayOnResultMillis");
        new ClickAction.Builder(str, str2, j, iF);
        return new ClickAction();
    }

    @Override // androidx.appsearch.app.DocumentClassFactory
    public final String b() {
        return "builtin:ClickAction";
    }
}
