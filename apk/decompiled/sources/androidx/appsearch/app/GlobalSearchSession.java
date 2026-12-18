package androidx.appsearch.app;

import androidx.concurrent.futures.ResolvableFuture;
import java.io.Closeable;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public interface GlobalSearchSession extends Closeable {
    ResolvableFuture F1(String str, GetByDocumentIdRequest getByDocumentIdRequest);

    SearchResults q1(String str, SearchSpec searchSpec);
}
