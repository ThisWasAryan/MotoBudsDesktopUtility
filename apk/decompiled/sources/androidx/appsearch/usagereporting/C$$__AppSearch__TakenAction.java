package androidx.appsearch.usagereporting;

import androidx.appsearch.app.DocumentClassFactory;
import androidx.appsearch.app.DocumentClassMappingContext;
import androidx.appsearch.app.GenericDocument;
import androidx.appsearch.safeparcel.GenericDocumentParcel;

/* JADX INFO: renamed from: androidx.appsearch.usagereporting.$$__AppSearch__TakenAction, reason: invalid class name */
/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public final class C$$__AppSearch__TakenAction implements DocumentClassFactory<TakenAction> {
    @Override // androidx.appsearch.app.DocumentClassFactory
    public final Object a(GenericDocument genericDocument, DocumentClassMappingContext documentClassMappingContext) {
        GenericDocumentParcel genericDocumentParcel = genericDocument.a;
        new TakenAction.Builder(genericDocumentParcel.f, genericDocumentParcel.g, genericDocumentParcel.i, (int) genericDocument.f("actionType"));
        throw new UnsupportedOperationException();
    }

    @Override // androidx.appsearch.app.DocumentClassFactory
    public final String b() {
        return "builtin:TakenAction";
    }
}
