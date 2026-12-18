package com.google.android.appfunctions.schema.clock.alarms.v1;

import androidx.appfunctions.AppFunctionSerializable;
import androidx.compose.foundation.layout.WindowInsetsSides;
import com.google.android.appfunctions.schema.types.v1.TimeOfDay;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@AppFunctionSerializable
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/google/android/appfunctions/schema/clock/alarms/v1/CreateAlarmParams;", "", "java.com.google.android.libraries.llm.appfunctions.appfunctions_schema2.src.com.google.android.appfunctions.schema.clock.alarms.v1_v1"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
public final class CreateAlarmParams {
    public final String a;
    public final TimeOfDay b;
    public final String c;
    public final DayPattern d;
    public final String e;

    public CreateAlarmParams(DayPattern dayPattern, TimeOfDay timeOfDay, String str, String str2, String str3) {
        this.a = str;
        this.b = timeOfDay;
        this.c = str2;
        this.d = dayPattern;
        this.e = str3;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof CreateAlarmParams)) {
            return false;
        }
        CreateAlarmParams createAlarmParams = (CreateAlarmParams) obj;
        return Intrinsics.a(this.a, createAlarmParams.a) && this.b.equals(createAlarmParams.b) && Intrinsics.a(this.c, createAlarmParams.c) && Intrinsics.a(this.d, createAlarmParams.d) && Intrinsics.a(this.e, createAlarmParams.e);
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b, this.c, this.d, this.e);
    }
}
