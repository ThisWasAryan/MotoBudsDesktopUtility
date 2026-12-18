package com.google.android.datatransport.runtime.backends;

import com.google.auto.value.AutoValue;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@AutoValue
public abstract class BackendResponse {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static final class Status {
        public static final Status f;
        public static final Status g;
        public static final Status h;
        public static final Status i;
        public static final /* synthetic */ Status[] j;

        static {
            Status status = new Status("OK", 0);
            f = status;
            Status status2 = new Status("TRANSIENT_ERROR", 1);
            g = status2;
            Status status3 = new Status("FATAL_ERROR", 2);
            h = status3;
            Status status4 = new Status("INVALID_PAYLOAD", 3);
            i = status4;
            j = new Status[]{status, status2, status3, status4};
        }

        public static Status valueOf(String str) {
            return (Status) Enum.valueOf(Status.class, str);
        }

        public static Status[] values() {
            return (Status[]) j.clone();
        }
    }

    public static BackendResponse a() {
        return new AutoValue_BackendResponse(Status.h, -1L);
    }

    public static BackendResponse d() {
        return new AutoValue_BackendResponse(Status.i, -1L);
    }

    public static BackendResponse e(long j) {
        return new AutoValue_BackendResponse(Status.f, j);
    }

    public static BackendResponse f() {
        return new AutoValue_BackendResponse(Status.g, -1L);
    }

    public abstract long b();

    public abstract Status c();
}
