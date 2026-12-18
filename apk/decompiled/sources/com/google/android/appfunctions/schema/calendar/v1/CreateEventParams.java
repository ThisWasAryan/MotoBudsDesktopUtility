package com.google.android.appfunctions.schema.calendar.v1;

import androidx.appfunctions.AppFunctionSerializable;
import androidx.compose.foundation.layout.WindowInsetsSides;
import com.google.android.appfunctions.schema.types.v1.DateTime;
import java.util.List;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@AppFunctionSerializable
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/google/android/appfunctions/schema/calendar/v1/CreateEventParams;", "", "java.com.google.android.libraries.llm.appfunctions.appfunctions_schema2.src.com.google.android.appfunctions.schema.calendar.v1_v1"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
public final class CreateEventParams {
    public final String a;
    public final String b;
    public final DateTime c;
    public final DateTime d;
    public final List e;
    public final Boolean f;
    public final String g;
    public final String h;
    public final String i;
    public final String j;

    public CreateEventParams(String str, String str2, DateTime dateTime, DateTime dateTime2, List list, Boolean bool, String str3, String str4, String str5, String str6) {
        this.a = str;
        this.b = str2;
        this.c = dateTime;
        this.d = dateTime2;
        this.e = list;
        this.f = bool;
        this.g = str3;
        this.h = str4;
        this.i = str5;
        this.j = str6;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof CreateEventParams)) {
            return false;
        }
        CreateEventParams createEventParams = (CreateEventParams) obj;
        return this.a.equals(createEventParams.a) && Intrinsics.a(this.b, createEventParams.b) && this.c.equals(createEventParams.c) && this.d.equals(createEventParams.d) && this.e.equals(createEventParams.e) && Intrinsics.a(this.f, createEventParams.f) && Intrinsics.a(this.g, createEventParams.g) && Intrinsics.a(this.h, createEventParams.h) && Intrinsics.a(this.i, createEventParams.i) && Intrinsics.a(this.j, createEventParams.j);
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j);
    }
}
