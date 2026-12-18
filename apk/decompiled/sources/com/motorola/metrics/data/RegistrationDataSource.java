package com.motorola.metrics.data;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.i8;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/motorola/metrics/data/RegistrationDataSource;", "", "Companion", "motometricssdk-v01.00.00.41_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class RegistrationDataSource {
    public static RegistrationDataSource c;
    public final Lazy a;
    public List b;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0018\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/motorola/metrics/data/RegistrationDataSource$Companion;", "", "Lcom/motorola/metrics/data/RegistrationDataSource;", "inst", "Lcom/motorola/metrics/data/RegistrationDataSource;", "motometricssdk-v01.00.00.41_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    @SourceDebugExtension
    public static final class Companion {
    }

    public RegistrationDataSource(Context context) {
        context.getClass();
        this.a = LazyKt.b(new i8(context, 3));
    }

    public final SharedPreferences a() {
        return (SharedPreferences) this.a.getValue();
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void b(String str, Long l) {
        switch (str.hashCode()) {
            case -1817815130:
                if (str.equals("user_consent")) {
                    a().edit().putLong("user_consent_request_interval", l != null ? l.longValue() : -1L).commit();
                    break;
                }
                break;
            case 3005864:
                if (str.equals("auth")) {
                    a().edit().putLong("auth_request_interval", l != null ? l.longValue() : -1L).commit();
                    break;
                }
                break;
            case 105962264:
                if (str.equals("optin")) {
                    a().edit().putLong("optin_request_interval", l != null ? l.longValue() : -1L).commit();
                    break;
                }
                break;
            case 2041217302:
                if (str.equals("activation")) {
                    a().edit().putLong("activation_request_interval", l != null ? l.longValue() : -1L).commit();
                    break;
                }
                break;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void c(String str, Long l) {
        switch (str.hashCode()) {
            case -1817815130:
                if (str.equals("user_consent")) {
                    a().edit().putLong("user_consent_request_limit", l != null ? l.longValue() : -1L).commit();
                    break;
                }
                break;
            case 3005864:
                if (str.equals("auth")) {
                    a().edit().putLong("auth_request_limit", l != null ? l.longValue() : -1L).commit();
                    break;
                }
                break;
            case 105962264:
                if (str.equals("optin")) {
                    a().edit().putLong("optin_request_limit", l != null ? l.longValue() : -1L).commit();
                    break;
                }
                break;
            case 2041217302:
                if (str.equals("activation")) {
                    a().edit().putLong("activation_request_limit", l != null ? l.longValue() : -1L).commit();
                    break;
                }
                break;
        }
    }
}
