package androidx.appsearch.platformstorage;

import android.content.Context;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.appsearch.app.GenericDocument;
import androidx.appsearch.app.SearchResults;
import androidx.appsearch.app.SearchSpec;
import androidx.appsearch.safeparcel.GenericDocumentParcel;
import androidx.collection.ArraySet;
import androidx.collection.IndexBasedArrayIterator;
import androidx.concurrent.futures.ResolvableFuture;
import java.util.Collections;
import java.util.Iterator;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@RequiresApi
@RestrictTo
class SearchResultsImpl implements SearchResults {
    public final android.app.appsearch.SearchResults f;
    public final SearchSpec g;
    public final Executor h;
    public final Context i;

    public SearchResultsImpl(android.app.appsearch.SearchResults searchResults, SearchSpec searchSpec, Executor executor, Context context) {
        searchResults.getClass();
        this.f = searchResults;
        searchSpec.getClass();
        this.g = searchSpec;
        executor.getClass();
        this.h = executor;
        context.getClass();
        this.i = context;
    }

    public static void a(GenericDocument.Builder builder, GenericDocument genericDocument, String str, ArraySet arraySet) {
        ArraySet arraySet2 = new ArraySet(0);
        Iterator it = arraySet.iterator();
        while (true) {
            IndexBasedArrayIterator indexBasedArrayIterator = (IndexBasedArrayIterator) it;
            if (!indexBasedArrayIterator.hasNext()) {
                break;
            }
            String str2 = (String) indexBasedArrayIterator.next();
            if (str2.startsWith(str.concat("."))) {
                arraySet2.add(str2.substring(str.length() + 1));
            }
        }
        if (arraySet2.isEmpty()) {
            return;
        }
        GenericDocument.Builder builder2 = new GenericDocument.Builder(genericDocument);
        Iterator it2 = Collections.unmodifiableSet(genericDocument.a.n.keySet()).iterator();
        while (true) {
            boolean zHasNext = it2.hasNext();
            GenericDocumentParcel.Builder builder3 = builder2.a;
            if (!zHasNext) {
                builder.a(str, new GenericDocument(builder3.a()));
                return;
            }
            String str3 = (String) it2.next();
            GenericDocument genericDocumentD = genericDocument.d(str3);
            if (genericDocumentD != null) {
                a(builder2, genericDocumentD, str3, arraySet2);
            } else if (!arraySet2.contains(str3)) {
                builder3.getClass();
                builder3.g.remove(str3);
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f.close();
    }

    @Override // androidx.appsearch.app.SearchResults
    public final ResolvableFuture w1() {
        ResolvableFuture resolvableFuture = new ResolvableFuture();
        this.f.getNextPage(this.h, new a(this, resolvableFuture));
        return resolvableFuture;
    }
}
