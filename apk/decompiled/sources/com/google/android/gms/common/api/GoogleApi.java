package com.google.android.gms.common.api;

import android.accounts.Account;
import android.content.Context;
import android.os.Looper;
import androidx.collection.ArraySet;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.Api.ApiOptions;
import com.google.android.gms.common.api.internal.ApiExceptionMapper;
import com.google.android.gms.common.api.internal.ApiKey;
import com.google.android.gms.common.api.internal.GoogleApiManager;
import com.google.android.gms.common.api.internal.StatusExceptionMapper;
import com.google.android.gms.common.internal.ClientSettings;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.TelemetryLoggingOptions;
import com.google.android.gms.internal.base.zaq;
import java.lang.reflect.InvocationTargetException;
import java.util.Collection;
import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@KeepForSdk
public abstract class GoogleApi<O extends Api.ApiOptions> implements HasApiKey<O> {
    public final Context a;
    public final String b;
    public final Api c;
    public final TelemetryLoggingOptions d;
    public final ApiKey e;
    public final int f;
    public final StatusExceptionMapper g;
    public final GoogleApiManager h;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @KeepForSdk
    public static class Settings {
        public static final Settings b;
        public final StatusExceptionMapper a;

        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        @KeepForSdk
        public static class Builder {
            public ApiExceptionMapper a;
            public Looper b;
        }

        static {
            Builder builder = new Builder();
            if (builder.a == null) {
                builder.a = new ApiExceptionMapper();
            }
            if (builder.b == null) {
                builder.b = Looper.getMainLooper();
            }
            b = new Settings(builder.a, builder.b);
        }

        public Settings(StatusExceptionMapper statusExceptionMapper, Looper looper) {
            this.a = statusExceptionMapper;
        }
    }

    public GoogleApi(Context context, Api api, Settings settings) {
        Preconditions.g(context, "Null context is not permitted.");
        Preconditions.g(api, "Api must not be null.");
        Preconditions.g(settings, "Settings must not be null; use Settings.DEFAULT_SETTINGS instead.");
        this.a = context.getApplicationContext();
        String str = null;
        try {
            str = (String) Context.class.getMethod("getAttributionTag", null).invoke(context, null);
        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
        }
        this.b = str;
        this.c = api;
        this.d = TelemetryLoggingOptions.f;
        this.e = new ApiKey(api, str);
        GoogleApiManager googleApiManagerE = GoogleApiManager.e(this.a);
        this.h = googleApiManagerE;
        this.f = googleApiManagerE.h.getAndIncrement();
        this.g = settings.a;
        zaq zaqVar = googleApiManagerE.n;
        zaqVar.sendMessage(zaqVar.obtainMessage(7, this));
    }

    public final ClientSettings.Builder a() {
        GoogleSignInAccount googleSignInAccountA;
        GoogleSignInAccount googleSignInAccountA2;
        ClientSettings.Builder builder = new ClientSettings.Builder();
        Api.ApiOptions.NotRequiredOptions notRequiredOptions = this.d;
        boolean z = notRequiredOptions instanceof Api.ApiOptions.HasGoogleSignInAccountOptions;
        Account accountC = null;
        if (z && (googleSignInAccountA2 = ((Api.ApiOptions.HasGoogleSignInAccountOptions) notRequiredOptions).a()) != null) {
            String str = googleSignInAccountA2.i;
            if (str != null) {
                accountC = new Account(str, "com.google");
            }
        } else if (notRequiredOptions instanceof Api.ApiOptions.HasAccountOptions) {
            accountC = ((Api.ApiOptions.HasAccountOptions) notRequiredOptions).c();
        }
        builder.a = accountC;
        Collection collectionD = (!z || (googleSignInAccountA = ((Api.ApiOptions.HasGoogleSignInAccountOptions) notRequiredOptions).a()) == null) ? Collections.EMPTY_SET : googleSignInAccountA.d();
        if (builder.b == null) {
            builder.b = new ArraySet(0);
        }
        builder.b.addAll(collectionD);
        Context context = this.a;
        builder.d = context.getClass().getName();
        builder.c = context.getPackageName();
        return builder;
    }
}
