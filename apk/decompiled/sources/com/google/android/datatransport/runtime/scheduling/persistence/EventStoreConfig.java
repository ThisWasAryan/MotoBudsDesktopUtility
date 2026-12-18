package com.google.android.datatransport.runtime.scheduling.persistence;

import com.google.auto.value.AutoValue;
import defpackage.j;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@AutoValue
abstract class EventStoreConfig {
    public static final AutoValue_EventStoreConfig a;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @AutoValue.Builder
    public static abstract class Builder {
    }

    static {
        AutoValue_EventStoreConfig.Builder builder = new AutoValue_EventStoreConfig.Builder();
        builder.a = 10485760L;
        builder.b = 200;
        builder.c = 10000;
        builder.d = 604800000L;
        builder.e = 81920;
        String strConcat = builder.a == null ? " maxStorageSizeInBytes" : "";
        if (builder.b == null) {
            strConcat = strConcat.concat(" loadBatchSize");
        }
        if (builder.c == null) {
            strConcat = strConcat.concat(" criticalSectionEnterTimeoutMs");
        }
        if (builder.d == null) {
            strConcat = strConcat.concat(" eventCleanUpAge");
        }
        if (builder.e == null) {
            strConcat = strConcat.concat(" maxBlobByteSizePerRow");
        }
        if (strConcat.isEmpty()) {
            a = new AutoValue_EventStoreConfig(builder.a.longValue(), builder.b.intValue(), builder.c.intValue(), builder.d.longValue(), builder.e.intValue());
        } else {
            j.m("Missing required properties:".concat(strConcat));
        }
    }

    public abstract int a();

    public abstract long b();

    public abstract int c();

    public abstract int d();

    public abstract long e();
}
