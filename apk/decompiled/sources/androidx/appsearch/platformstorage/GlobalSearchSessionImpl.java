package androidx.appsearch.platformstorage;

import android.app.appsearch.AppSearchResult;
import android.app.appsearch.BatchResultCallback;
import android.app.appsearch.GenericDocument;
import android.app.appsearch.GetByDocumentIdRequest;
import android.app.appsearch.GetSchemaResponse;
import android.app.appsearch.exceptions.AppSearchException;
import android.app.appsearch.observer.DocumentChangeInfo;
import android.app.appsearch.observer.ObserverCallback;
import android.app.appsearch.observer.ObserverSpec;
import android.app.appsearch.observer.SchemaChangeInfo;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.appsearch.app.GlobalSearchSession;
import androidx.appsearch.app.SearchResults;
import androidx.appsearch.app.SearchSpec;
import androidx.appsearch.platformstorage.converter.SearchSpecToPlatformConverter;
import androidx.appsearch.platformstorage.util.BatchResultCallbackAdapter;
import androidx.collection.ArrayMap;
import androidx.collection.ArraySet;
import androidx.concurrent.futures.ResolvableFuture;
import defpackage.p7;
import defpackage.y5;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.function.Consumer;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@RequiresApi
@RestrictTo
class GlobalSearchSessionImpl implements GlobalSearchSession {
    public final android.app.appsearch.GlobalSearchSession f;
    public final Executor g;
    public final Context h;

    /* JADX INFO: renamed from: androidx.appsearch.platformstorage.GlobalSearchSessionImpl$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    class AnonymousClass1 implements ObserverCallback {
        public final void onDocumentChanged(DocumentChangeInfo documentChangeInfo) {
            documentChangeInfo.getClass();
            new androidx.appsearch.observer.DocumentChangeInfo(documentChangeInfo.getPackageName(), documentChangeInfo.getDatabaseName(), documentChangeInfo.getNamespace(), documentChangeInfo.getSchemaName(), documentChangeInfo.getChangedDocumentIds());
            throw null;
        }

        public final void onSchemaChanged(SchemaChangeInfo schemaChangeInfo) {
            schemaChangeInfo.getClass();
            new androidx.appsearch.observer.SchemaChangeInfo(schemaChangeInfo.getPackageName(), schemaChangeInfo.getDatabaseName(), schemaChangeInfo.getChangedSchemaNames());
            throw null;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @RequiresApi
    public static class ApiHelperForT {
        @DoNotInline
        public static void a(android.app.appsearch.GlobalSearchSession globalSearchSession, String str, String str2, GetByDocumentIdRequest getByDocumentIdRequest, Executor executor, BatchResultCallback<String, GenericDocument> batchResultCallback) {
            globalSearchSession.getByDocumentId(str, str2, getByDocumentIdRequest, executor, batchResultCallback);
        }

        @DoNotInline
        public static void b(android.app.appsearch.GlobalSearchSession globalSearchSession, String str, String str2, Executor executor, Consumer<AppSearchResult<GetSchemaResponse>> consumer) {
            globalSearchSession.getSchema(str, str2, executor, consumer);
        }

        @DoNotInline
        public static void c(android.app.appsearch.GlobalSearchSession globalSearchSession, String str, ObserverSpec observerSpec, Executor executor, ObserverCallback observerCallback) throws AppSearchException {
            globalSearchSession.registerObserverCallback(str, observerSpec, executor, observerCallback);
        }

        @DoNotInline
        public static void d(android.app.appsearch.GlobalSearchSession globalSearchSession, String str, ObserverCallback observerCallback) throws AppSearchException {
            globalSearchSession.unregisterObserverCallback(str, observerCallback);
        }
    }

    public GlobalSearchSessionImpl(android.app.appsearch.GlobalSearchSession globalSearchSession, Executor executor, Context context) {
        new ArrayMap(0);
        globalSearchSession.getClass();
        this.f = globalSearchSession;
        executor.getClass();
        this.g = executor;
        context.getClass();
        this.h = context;
    }

    @Override // androidx.appsearch.app.GlobalSearchSession
    public final ResolvableFuture F1(String str, androidx.appsearch.app.GetByDocumentIdRequest getByDocumentIdRequest) {
        if (Build.VERSION.SDK_INT < 33) {
            y5.s("GLOBAL_SEARCH_SESSION_GET_BY_ID is not supported on this AppSearch implementation.");
            return null;
        }
        ResolvableFuture resolvableFuture = new ResolvableFuture();
        GetByDocumentIdRequest.Builder builder = new GetByDocumentIdRequest.Builder(getByDocumentIdRequest.f);
        if (getByDocumentIdRequest.i == null) {
            getByDocumentIdRequest.i = Collections.unmodifiableSet(new ArraySet(getByDocumentIdRequest.g));
        }
        GetByDocumentIdRequest.Builder builderAddIds = builder.addIds(getByDocumentIdRequest.i);
        Bundle bundle = getByDocumentIdRequest.h;
        Set<String> setKeySet = bundle.keySet();
        ArrayMap arrayMap = new ArrayMap(setKeySet.size());
        for (String str2 : setKeySet) {
            ArrayList<String> stringArrayList = bundle.getStringArrayList(str2);
            if (stringArrayList != null) {
                arrayMap.put(str2, Collections.unmodifiableList(stringArrayList));
            }
        }
        for (Map.Entry entry : arrayMap.entrySet()) {
            builderAddIds.addProjection((String) entry.getKey(), (Collection) entry.getValue());
        }
        ApiHelperForT.a(this.f, "android", str, builderAddIds.build(), this.g, new BatchResultCallbackAdapter(resolvableFuture, new p7(0)));
        return resolvableFuture;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f.close();
    }

    @Override // androidx.appsearch.app.GlobalSearchSession
    public final SearchResults q1(String str, SearchSpec searchSpec) {
        searchSpec.getClass();
        Context context = this.h;
        return new SearchResultsImpl(this.f.search(str, SearchSpecToPlatformConverter.a(context, searchSpec)), searchSpec, this.g, context);
    }
}
