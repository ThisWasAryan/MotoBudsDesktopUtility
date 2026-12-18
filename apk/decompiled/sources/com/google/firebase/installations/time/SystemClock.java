package com.google.firebase.installations.time;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public class SystemClock implements Clock {
    public static SystemClock a;

    @Override // com.google.firebase.installations.time.Clock
    public final long a() {
        return System.currentTimeMillis();
    }
}
