package androidx.remotecallback;

import android.content.ContentProvider;
import android.content.Context;
import android.content.pm.ProviderInfo;
import android.os.Bundle;
import androidx.remotecallback.ContentProviderWithCallbacks;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ContentProviderWithCallbacks<T extends ContentProviderWithCallbacks> extends ContentProvider implements CallbackReceiver<T>, CallbackBase<T> {
    @Override // android.content.ContentProvider
    public final void attachInfo(Context context, ProviderInfo providerInfo) {
        super.attachInfo(context, providerInfo);
        String str = providerInfo.authority;
    }

    @Override // android.content.ContentProvider
    public final Bundle call(String str, String str2, Bundle bundle) {
        if (!"androidx.remotecallback.method.PROVIDER_CALLBACK".equals(str)) {
            return super.call(str, str2, bundle);
        }
        CallbackHandlerRegistry.b.c(getContext(), this, bundle);
        return null;
    }
}
