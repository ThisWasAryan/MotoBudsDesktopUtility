package com.google.common.eventbus;

import com.google.common.annotations.VisibleForTesting;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@ElementTypesAreNonnullByDefault
class Subscriber {

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @VisibleForTesting
    public static final class SynchronizedSubscriber extends Subscriber {
    }

    public final boolean equals(Object obj) {
        if (obj instanceof Subscriber) {
            throw null;
        }
        return false;
    }

    public final int hashCode() {
        throw null;
    }
}
