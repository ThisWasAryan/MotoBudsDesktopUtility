package com.google.common.eventbus;

import com.google.common.base.MoreObjects;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@ElementTypesAreNonnullByDefault
public class DeadEvent {
    public final String toString() {
        MoreObjects.ToStringHelper toStringHelperB = MoreObjects.b(this);
        toStringHelperB.a(null, "source");
        toStringHelperB.a(null, "event");
        return toStringHelperB.toString();
    }
}
