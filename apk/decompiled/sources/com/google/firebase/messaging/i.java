package com.google.firebase.messaging;

import android.content.SharedPreferences;
import android.util.Log;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class i implements Runnable {
    public final /* synthetic */ int f;
    public final /* synthetic */ Object g;

    public /* synthetic */ i(int i, Object obj) {
        this.f = i;
        this.g = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f;
        Object obj = this.g;
        switch (i) {
            case 0:
                SharedPreferencesQueue sharedPreferencesQueue = (SharedPreferencesQueue) obj;
                synchronized (sharedPreferencesQueue.d) {
                    SharedPreferences.Editor editorEdit = sharedPreferencesQueue.a.edit();
                    String str = sharedPreferencesQueue.b;
                    StringBuilder sb = new StringBuilder();
                    Iterator it = sharedPreferencesQueue.d.iterator();
                    while (it.hasNext()) {
                        sb.append((String) it.next());
                        sb.append(sharedPreferencesQueue.c);
                    }
                    editorEdit.putString(str, sb.toString()).commit();
                    break;
                }
                return;
            default:
                WithinAppServiceConnection.BindRequest bindRequest = (WithinAppServiceConnection.BindRequest) obj;
                Log.w("FirebaseMessaging", "Service took too long to process intent: " + bindRequest.a.getAction() + " finishing.");
                bindRequest.b.d(null);
                return;
        }
    }
}
