package com.google.android.appfunctions.schema.calendar.v1;

import androidx.appfunctions.AppFunctionSerializable;
import androidx.compose.foundation.layout.WindowInsetsSides;
import com.google.android.appfunctions.schema.types.v1.SetField;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@AppFunctionSerializable
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/google/android/appfunctions/schema/calendar/v1/UpdateEventParams;", "", "java.com.google.android.libraries.llm.appfunctions.appfunctions_schema2.src.com.google.android.appfunctions.schema.calendar.v1_v1"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
public final class UpdateEventParams {
    public final String a;
    public final SetField b;
    public final SetField c;
    public final SetField d;
    public final SetField e;
    public final SetField f;
    public final SetField g;
    public final SetField h;
    public final SetField i;
    public final SetField j;

    public UpdateEventParams(String str, SetField setField, SetField setField2, SetField setField3, SetField setField4, SetField setField5, SetField setField6, SetField setField7, SetField setField8, SetField setField9) {
        this.a = str;
        this.b = setField;
        this.c = setField2;
        this.d = setField3;
        this.e = setField4;
        this.f = setField5;
        this.g = setField6;
        this.h = setField7;
        this.i = setField8;
        this.j = setField9;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof UpdateEventParams)) {
            return false;
        }
        UpdateEventParams updateEventParams = (UpdateEventParams) obj;
        return this.a.equals(updateEventParams.a) && Intrinsics.a(this.b, updateEventParams.b) && Intrinsics.a(this.c, updateEventParams.c) && Intrinsics.a(this.d, updateEventParams.d) && Intrinsics.a(this.e, updateEventParams.e) && Intrinsics.a(this.f, updateEventParams.f) && Intrinsics.a(this.g, updateEventParams.g) && Intrinsics.a(this.h, updateEventParams.h) && Intrinsics.a(this.i, updateEventParams.i) && Intrinsics.a(this.j, updateEventParams.j);
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j);
    }
}
