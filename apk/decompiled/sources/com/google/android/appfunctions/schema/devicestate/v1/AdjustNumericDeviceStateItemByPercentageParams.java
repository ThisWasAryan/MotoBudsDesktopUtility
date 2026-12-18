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
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/google/android/appfunctions/schema/devicestate/v1/AdjustNumericDeviceStateItemByPercentageParams;", "", "java.com.google.android.libraries.llm.appfunctions.appfunctions_schema2.src.com.google.android.appfunctions.schema.devicestate.v1_v1"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
public final class AdjustNumericDeviceStateItemByPercentageParams {
    public final String a;
    public final List b;
    public final int c;
    public final Boolean d;

    public AdjustNumericDeviceStateItemByPercentageParams(String str, List list, int i, Boolean bool) {
        this.a = str;
        this.b = list;
        this.c = i;
        this.d = bool;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof AdjustNumericDeviceStateItemByPercentageParams)) {
            return false;
        }
        AdjustNumericDeviceStateItemByPercentageParams adjustNumericDeviceStateItemByPercentageParams = (AdjustNumericDeviceStateItemByPercentageParams) obj;
        return this.a.equals(adjustNumericDeviceStateItemByPercentageParams.a) && this.b.equals(adjustNumericDeviceStateItemByPercentageParams.b) && this.c == adjustNumericDeviceStateItemByPercentageParams.c && Intrinsics.a(this.d, adjustNumericDeviceStateItemByPercentageParams.d);
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b, Integer.valueOf(this.c), this.d);
    }
}
