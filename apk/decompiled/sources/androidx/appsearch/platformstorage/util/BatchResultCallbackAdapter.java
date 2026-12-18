package androidx.appsearch.platformstorage.util;

import android.app.appsearch.AppSearchBatchResult;
import android.app.appsearch.BatchResultCallback;
import android.util.Log;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.appsearch.app.AppSearchResult;
import androidx.appsearch.app.GenericDocument;
import androidx.appsearch.exceptions.AppSearchException;
import androidx.appsearch.platformstorage.converter.GenericDocumentToPlatformConverter;
import androidx.collection.ArrayMap;
import androidx.concurrent.futures.ResolvableFuture;
import defpackage.l;
import defpackage.p7;
import java.io.IOException;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@RequiresApi
@RestrictTo
public final class BatchResultCallbackAdapter<K, PlatformValue, JetpackValue> implements BatchResultCallback<K, PlatformValue> {
    public final ResolvableFuture a;

    public BatchResultCallbackAdapter(ResolvableFuture resolvableFuture, p7 p7Var) {
        this.a = resolvableFuture;
    }

    @Override // android.app.appsearch.BatchResultCallback
    public final void onResult(AppSearchBatchResult appSearchBatchResult) {
        AppSearchResult appSearchResult;
        appSearchBatchResult.getClass();
        androidx.appsearch.app.AppSearchBatchResult.Builder builder = new androidx.appsearch.app.AppSearchBatchResult.Builder();
        builder.a = new ArrayMap(0);
        builder.b = new ArrayMap(0);
        builder.c = new ArrayMap(0);
        builder.d = false;
        Iterator it = appSearchBatchResult.getSuccesses().entrySet().iterator();
        while (true) {
            int i = 1;
            if (!it.hasNext()) {
                break;
            }
            Map.Entry entry = (Map.Entry) it.next();
            try {
                GenericDocument genericDocumentA = GenericDocumentToPlatformConverter.a((android.app.appsearch.GenericDocument) entry.getValue());
                Object key = entry.getKey();
                key.getClass();
                builder.a();
                builder.b(key, new AppSearchResult(0, null, genericDocumentA));
            } catch (Throwable th) {
                Object key2 = entry.getKey();
                boolean z = th instanceof AppSearchException;
                if (!z || th.f != 6) {
                    Log.w("AppSearchResult", "Converting throwable to failed result.", th);
                }
                if (z) {
                    AppSearchException appSearchException = th;
                    appSearchResult = new AppSearchResult(appSearchException.f, appSearchException.getMessage(), null);
                } else {
                    String simpleName = th.getClass().getSimpleName();
                    if ((th instanceof IllegalStateException) || (th instanceof NullPointerException)) {
                        i = 2;
                    } else if (th instanceof IllegalArgumentException) {
                        i = 3;
                    } else if (th instanceof IOException) {
                        i = 4;
                    } else if (th instanceof SecurityException) {
                        i = 8;
                    }
                    StringBuilder sbR = l.r(simpleName, ": ");
                    sbR.append(th.getMessage());
                    appSearchResult = new AppSearchResult(i, sbR.toString(), null);
                }
                builder.b(key2, appSearchResult);
            }
        }
        for (Map.Entry entry2 : appSearchBatchResult.getFailures().entrySet()) {
            Object key3 = entry2.getKey();
            int resultCode = ((android.app.appsearch.AppSearchResult) entry2.getValue()).getResultCode();
            String errorMessage = ((android.app.appsearch.AppSearchResult) entry2.getValue()).getErrorMessage();
            key3.getClass();
            builder.a();
            builder.b(key3, new AppSearchResult(resultCode, errorMessage, null));
        }
        builder.d = true;
        this.a.k(new androidx.appsearch.app.AppSearchBatchResult(builder.a, builder.b, builder.c));
    }

    @Override // android.app.appsearch.BatchResultCallback
    public final void onSystemError(Throwable th) {
        this.a.l(th);
    }
}
