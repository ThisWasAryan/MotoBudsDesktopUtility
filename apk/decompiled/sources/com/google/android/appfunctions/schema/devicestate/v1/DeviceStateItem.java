package com.google.android.appfunctions.schema.devicestate.v1;

import androidx.appfunctions.AppFunctionSerializable;
import androidx.compose.foundation.layout.WindowInsetsSides;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@AppFunctionSerializable
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/google/android/appfunctions/schema/devicestate/v1/DeviceStateItem;", "", "java.com.google.android.libraries.llm.appfunctions.appfunctions_schema2.src.com.google.android.appfunctions.schema.devicestate.v1_v1"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
public final class DeviceStateItem {
    public final String a;
    public final String b;
    public final LocalizedString c;
    public final String d;
    public final Long e;
    public final String f;

    public DeviceStateItem(String str, String str2, LocalizedString localizedString, String str3, Long l, String str4) {
        this.a = str;
        this.b = str2;
        this.c = localizedString;
        this.d = str3;
        this.e = l;
        this.f = str4;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof DeviceStateItem)) {
            return false;
        }
        DeviceStateItem deviceStateItem = (DeviceStateItem) obj;
        return Intrinsics.a(this.a, deviceStateItem.a) && this.b.equals(deviceStateItem.b) && Intrinsics.a(this.c, deviceStateItem.c) && Intrinsics.a(this.d, deviceStateItem.d) && Intrinsics.a(this.e, deviceStateItem.e) && Intrinsics.a(this.f, deviceStateItem.f);
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b, this.c, this.d, this.e, this.f);
    }
}
