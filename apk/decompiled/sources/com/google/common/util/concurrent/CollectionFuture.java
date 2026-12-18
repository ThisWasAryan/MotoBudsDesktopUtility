package com.google.common.util.concurrent;

import com.google.common.annotations.GwtCompatible;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@ElementTypesAreNonnullByDefault
@GwtCompatible
abstract class CollectionFuture<V, C> extends AggregateFuture<V, C> {

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static final class ListFuture<V> extends CollectionFuture<V, List<V>> {
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static final class Present<V> {
    }

    @Override // com.google.common.util.concurrent.AggregateFuture
    public final void p() {
    }
}
