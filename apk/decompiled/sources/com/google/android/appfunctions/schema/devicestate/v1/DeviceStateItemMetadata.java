package com.google.android.appfunctions.schema.devicestate.v1;

import androidx.appfunctions.AppFunctionSerializable;
import androidx.compose.foundation.layout.WindowInsetsSides;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@AppFunctionSerializable
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/google/android/appfunctions/schema/devicestate/v1/DeviceStateItemMetadata;", "", "java.com.google.android.libraries.llm.appfunctions.appfunctions_schema2.src.com.google.android.appfunctions.schema.devicestate.v1_v1"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
public final class DeviceStateItemMetadata {
    public final String a;
    public final String b;
    public final LocalizedString c;
    public final String d;
    public final Boolean e;
    public final String f;
    public final String g;

    public DeviceStateItemMetadata(String str, String str2, LocalizedString localizedString, String str3, Boolean bool, String str4, String str5) {
        this.a = str;
        this.b = str2;
        this.c = localizedString;
        this.d = str3;
        this.e = bool;
        this.f = str4;
        this.g = str5;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof DeviceStateItemMetadata)) {
            return false;
        }
        DeviceStateItemMetadata deviceStateItemMetadata = (DeviceStateItemMetadata) obj;
        return this.a.equals(deviceStateItemMetadata.a) && this.b.equals(deviceStateItemMetadata.b) && Intrinsics.a(this.c, deviceStateItemMetadata.c) && Intrinsics.a(this.d, deviceStateItemMetadata.d) && Intrinsics.a(this.e, deviceStateItemMetadata.e) && Intrinsics.a(this.f, deviceStateItemMetadata.f) && Intrinsics.a(this.g, deviceStateItemMetadata.g);
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b, this.c, this.d, this.e, this.f, this.g);
    }
}
