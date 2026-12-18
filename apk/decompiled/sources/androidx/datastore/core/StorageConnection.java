package androidx.datastore.core;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0003À\u0006\u0001"}, d2 = {"Landroidx/datastore/core/StorageConnection;", "T", "Landroidx/datastore/core/Closeable;", "datastore-core_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
public interface StorageConnection<T> extends Closeable {
    Object a(Function3 function3, ContinuationImpl continuationImpl);

    Object b(Function2 function2, ContinuationImpl continuationImpl);

    InterProcessCoordinator d();
}
