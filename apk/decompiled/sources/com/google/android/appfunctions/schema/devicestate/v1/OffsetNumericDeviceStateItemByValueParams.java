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
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/google/android/appfunctions/schema/devicestate/v1/OffsetNumericDeviceStateItemByValueParams;", "", "java.com.google.android.libraries.llm.appfunctions.appfunctions_schema2.src.com.google.android.appfunctions.schema.devicestate.v1_v1"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
public final class OffsetNumericDeviceStateItemByValueParams {
    public final String a;
    public final List b;
    public final double c;
    public final Boolean d;

    public OffsetNumericDeviceStateItemByValueParams(String str, List list, double d, Boolean bool) {
        this.a = str;
        this.b = list;
        this.c = d;
        this.d = bool;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof OffsetNumericDeviceStateItemByValueParams)) {
            return false;
        }
        OffsetNumericDeviceStateItemByValueParams offsetNumericDeviceStateItemByValueParams = (OffsetNumericDeviceStateItemByValueParams) obj;
        return this.a.equals(offsetNumericDeviceStateItemByValueParams.a) && this.b.equals(offsetNumericDeviceStateItemByValueParams.b) && this.c == offsetNumericDeviceStateItemByValueParams.c && Intrinsics.a(this.d, offsetNumericDeviceStateItemByValueParams.d);
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b, Double.valueOf(this.c), this.d);
    }
}
