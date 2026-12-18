package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.Api.ApiOptions;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.TelemetryLoggingOptions;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public final class ApiKey<O extends Api.ApiOptions> {
    public final int a;
    public final Api b;
    public final String c;

    public ApiKey(Api api, String str) {
        this.b = api;
        this.c = str;
        this.a = Arrays.hashCode(new Object[]{api, TelemetryLoggingOptions.f, str});
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ApiKey)) {
            return false;
        }
        ApiKey apiKey = (ApiKey) obj;
        if (!Objects.a(this.b, apiKey.b)) {
            return false;
        }
        TelemetryLoggingOptions telemetryLoggingOptions = TelemetryLoggingOptions.f;
        return Objects.a(telemetryLoggingOptions, telemetryLoggingOptions) && Objects.a(this.c, apiKey.c);
    }

    public final int hashCode() {
        return this.a;
    }
}
