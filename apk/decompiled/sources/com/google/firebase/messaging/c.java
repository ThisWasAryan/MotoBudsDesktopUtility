package com.google.firebase.messaging;

import android.content.Intent;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c implements OnSuccessListener, OnCompleteListener {
    public final /* synthetic */ int f;
    public final /* synthetic */ Object g;

    public /* synthetic */ c(int i, Object obj) {
        this.f = i;
        this.g = obj;
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public void d(Object obj) {
        boolean z;
        TopicsSubscriber topicsSubscriber = (TopicsSubscriber) obj;
        if (!((FirebaseMessaging) this.g).f.a() || topicsSubscriber.h.a() == null) {
            return;
        }
        synchronized (topicsSubscriber) {
            z = topicsSubscriber.g;
        }
        if (z) {
            return;
        }
        topicsSubscriber.f(0L);
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public void e(Task task) {
        int i = this.f;
        Object obj = this.g;
        switch (i) {
            case 1:
                WakeLockHolder.b((Intent) obj);
                break;
            default:
                int i2 = WithinAppServiceBinder.l;
                ((WithinAppServiceConnection.BindRequest) obj).b.d(null);
                break;
        }
    }
}
