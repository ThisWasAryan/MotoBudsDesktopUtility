package com.google.android.gms.common.api.internal;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.Intent;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.GoogleApiActivity;
import com.google.android.gms.common.internal.Preconditions;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
final class zao implements Runnable {
    public final zam f;
    public final /* synthetic */ zap g;

    public zao(zap zapVar, zam zamVar) {
        this.g = zapVar;
        this.f = zamVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.g.f) {
            ConnectionResult connectionResult = this.f.b;
            boolean zD = connectionResult.d();
            zap zapVar = this.g;
            if (!zD) {
                zapVar.getClass();
                zapVar.b();
                throw null;
            }
            zapVar.getClass();
            Activity activityB = zapVar.b();
            PendingIntent pendingIntent = connectionResult.h;
            Preconditions.f(pendingIntent);
            int i = this.f.a;
            int i2 = GoogleApiActivity.g;
            Intent intent = new Intent(activityB, (Class<?>) GoogleApiActivity.class);
            intent.putExtra("pending_intent", pendingIntent);
            intent.putExtra("failing_client_id", i);
            intent.putExtra("notify_manager", false);
            throw null;
        }
    }
}
