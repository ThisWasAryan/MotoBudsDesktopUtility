package com.android.volley;

import android.os.Process;
import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public class CacheDispatcher extends Thread {
    public static final boolean f = VolleyLog.a;

    /* JADX INFO: renamed from: com.android.volley.CacheDispatcher$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    class AnonymousClass1 implements Runnable {
        @Override // java.lang.Runnable
        public final void run() {
            throw null;
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        if (f) {
            Object[] objArr = new Object[0];
            if (VolleyLog.a) {
                Log.v("Volley", VolleyLog.a("start new dispatcher", objArr));
            }
        }
        Process.setThreadPriority(10);
        throw null;
    }
}
