package defpackage;

import android.app.appfunctions.AppFunctionException;
import android.app.appfunctions.ExecuteAppFunctionResponse;
import android.app.appsearch.AppSearchSchema;
import android.app.appsearch.EmbeddingVector;
import android.app.appsearch.GenericDocument;
import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class b1 {
    public static /* synthetic */ void A() {
    }

    public static /* synthetic */ void B() {
    }

    public static /* synthetic */ void C() {
    }

    public static /* synthetic */ AppFunctionException b(String str, int i, Bundle bundle) {
        return new AppFunctionException(i, str, bundle);
    }

    public static /* bridge */ /* synthetic */ AppFunctionException c(Throwable th) {
        return (AppFunctionException) th;
    }

    public static /* synthetic */ ExecuteAppFunctionResponse d(GenericDocument genericDocument, Bundle bundle) {
        return new ExecuteAppFunctionResponse(genericDocument, bundle);
    }

    public static /* bridge */ /* synthetic */ ExecuteAppFunctionResponse e(Object obj) {
        return (ExecuteAppFunctionResponse) obj;
    }

    public static /* synthetic */ AppSearchSchema.EmbeddingPropertyConfig.Builder g(String str) {
        return new AppSearchSchema.EmbeddingPropertyConfig.Builder(str);
    }

    public static /* synthetic */ EmbeddingVector i(String str, float[] fArr) {
        return new EmbeddingVector(fArr, str);
    }

    public static /* synthetic */ void q() {
    }
}
