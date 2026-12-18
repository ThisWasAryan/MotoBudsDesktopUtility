package com.motorola.motobuds.receivers;

import android.content.Context;
import android.content.Intent;
import android.util.Log;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import com.motorola.motobuds.common.Logger;
import dagger.hilt.android.AndroidEntryPoint;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/motorola/motobuds/receivers/PackageReplacedReceiver;", "Landroid/content/BroadcastReceiver;", "<init>", "()V", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@AndroidEntryPoint
public final class PackageReplacedReceiver extends Hilt_PackageReplacedReceiver {
    public final String c;

    public PackageReplacedReceiver() {
        boolean z = Logger.a;
        this.c = Logger.Companion.a();
    }

    @Override // com.motorola.motobuds.receivers.Hilt_PackageReplacedReceiver, android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        String action;
        super.onReceive(context, intent);
        if (intent == null || (action = intent.getAction()) == null) {
            return;
        }
        String strConcat = "onReceive: ".concat(action);
        String str = this.c;
        Log.d(str, strConcat);
        if (action.equals("android.intent.action.MY_PACKAGE_REPLACED")) {
            Log.d(str, "onReceive: ACTION_MY_PACKAGE_REPLACED");
        }
    }
}
