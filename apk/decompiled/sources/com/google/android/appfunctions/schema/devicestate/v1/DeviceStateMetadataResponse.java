package com.google.android.appfunctions.schema.devicestate.v1;

import androidx.appfunctions.AppFunctionSerializable;
import androidx.compose.foundation.layout.WindowInsetsSides;
import java.util.List;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@AppFunctionSerializable
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/google/android/appfunctions/schema/devicestate/v1/DeviceStateMetadataResponse;", "", "java.com.google.android.libraries.llm.appfunctions.appfunctions_schema2.src.com.google.android.appfunctions.schema.devicestate.v1_v1"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
public final class DeviceStateMetadataResponse {
    public final List a;
    public final String b;
    public final String c;
    public final List d;
    public final String e;

    public DeviceStateMetadataResponse(String str, String str2, String str3, List list, List list2) {
        this.a = list;
        this.b = str;
        this.c = str2;
        this.d = list2;
        this.e = str3;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof DeviceStateMetadataResponse)) {
            return false;
        }
        DeviceStateMetadataResponse deviceStateMetadataResponse = (DeviceStateMetadataResponse) obj;
        return this.a.equals(deviceStateMetadataResponse.a) && this.b.equals(deviceStateMetadataResponse.b) && Intrinsics.a(this.c, deviceStateMetadataResponse.c) && this.d.equals(deviceStateMetadataResponse.d) && Intrinsics.a(this.e, deviceStateMetadataResponse.e);
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b, this.c, this.d, this.e);
    }
}
