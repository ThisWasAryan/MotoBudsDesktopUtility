package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.Feature;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.Api.AnyClient;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@KeepForSdk
public abstract class TaskApiCall<A extends Api.AnyClient, ResultT> {
    public final Feature[] a;
    public final boolean b;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @KeepForSdk
    public static class Builder<A extends Api.AnyClient, ResultT> {
        public com.google.android.gms.common.internal.service.zam a;
        public boolean b;
        public Feature[] c;

        public final TaskApiCall a() {
            Preconditions.a("execute parameter required", this.a != null);
            return new zacv(this, this.c, this.b);
        }
    }

    public TaskApiCall(Feature[] featureArr, boolean z) {
        this.a = featureArr;
        boolean z2 = false;
        if (featureArr != null && z) {
            z2 = true;
        }
        this.b = z2;
    }

    public abstract void a(Api.AnyClient anyClient, TaskCompletionSource taskCompletionSource);
}
