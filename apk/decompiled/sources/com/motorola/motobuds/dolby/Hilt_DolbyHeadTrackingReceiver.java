package com.motorola.motobuds.dolby;

import android.content.Context;
import android.content.Intent;
import dagger.hilt.android.internal.managers.BroadcastReceiverComponentManager;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class Hilt_DolbyHeadTrackingReceiver extends HeadTrackingStateReceiver {
    public volatile boolean i = false;
    public final Object j = new Object();

    @Override // com.motorola.motobuds.dolby.Hilt_HeadTrackingStateReceiver
    public final void a(Context context) {
        if (this.i) {
            return;
        }
        synchronized (this.j) {
            try {
                if (!this.i) {
                    ((DolbyHeadTrackingReceiver_GeneratedInjector) BroadcastReceiverComponentManager.a(context)).k((DolbyHeadTrackingReceiver) this);
                    this.i = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.motorola.motobuds.dolby.HeadTrackingStateReceiver, com.motorola.motobuds.dolby.Hilt_HeadTrackingStateReceiver, android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        a(context);
        super.onReceive(context, intent);
    }
}
