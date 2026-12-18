package androidx.remotecallback;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import androidx.remotecallback.CallbackReceiver;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public abstract class BroadcastReceiverWithCallbacks<T extends CallbackReceiver> extends BroadcastReceiver implements CallbackReceiver<T>, CallbackBase<T> {
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if ("androidx.remotecallback.action.BROADCAST_CALLBACK".equals(intent.getAction())) {
            CallbackHandlerRegistry callbackHandlerRegistry = CallbackHandlerRegistry.b;
            callbackHandlerRegistry.getClass();
            callbackHandlerRegistry.c(context, this, intent.getExtras());
        }
    }
}
