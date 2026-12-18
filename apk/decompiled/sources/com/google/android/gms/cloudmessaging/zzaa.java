package com.google.android.gms.cloudmessaging;

import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class zzaa implements Continuation {
    public static final /* synthetic */ zzaa f = new zzaa();

    @Override // com.google.android.gms.tasks.Continuation
    public final Object c(Task task) throws IOException {
        if (task.m()) {
            return (Bundle) task.i();
        }
        if (Log.isLoggable("Rpc", 3)) {
            Log.d("Rpc", "Error making request: ".concat(String.valueOf(task.h())));
        }
        throw new IOException("SERVICE_NOT_AVAILABLE", task.h());
    }
}
