package com.google.android.appfunctions.schema.nearbysharing.v1;

import androidx.appfunctions.AppFunctionSerializable;
import androidx.compose.foundation.layout.WindowInsetsSides;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@AppFunctionSerializable
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/google/android/appfunctions/schema/nearbysharing/v1/FindNearbyDevicesParams;", "", "java.com.google.android.libraries.llm.appfunctions.appfunctions_schema2.src.com.google.android.appfunctions.schema.nearbysharing.v1_v1"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
public final class FindNearbyDevicesParams {
    public final String a;
    public final String b;
    public final Boolean c;
    public final Long d;
    public final int e;

    public FindNearbyDevicesParams(String str, String str2, Boolean bool, Long l, int i) {
        this.a = str;
        this.b = str2;
        this.c = bool;
        this.d = l;
        this.e = i;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof FindNearbyDevicesParams)) {
            return false;
        }
        FindNearbyDevicesParams findNearbyDevicesParams = (FindNearbyDevicesParams) obj;
        return Intrinsics.a(this.a, findNearbyDevicesParams.a) && Intrinsics.a(this.b, findNearbyDevicesParams.b) && Intrinsics.a(this.c, findNearbyDevicesParams.c) && Intrinsics.a(this.d, findNearbyDevicesParams.d) && this.e == findNearbyDevicesParams.e;
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b, this.c, this.d, Integer.valueOf(this.e));
    }
}
