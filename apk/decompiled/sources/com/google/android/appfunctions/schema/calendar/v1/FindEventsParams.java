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
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/google/android/appfunctions/schema/calendar/v1/FindEventsParams;", "", "java.com.google.android.libraries.llm.appfunctions.appfunctions_schema2.src.com.google.android.appfunctions.schema.calendar.v1_v1"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
public final class FindEventsParams {
    public final DateTime a;
    public final DateTime b;
    public final String c;
    public final List d;
    public final int e;
    public final String f;

    public FindEventsParams(DateTime dateTime, DateTime dateTime2, String str, List list, int i, String str2) {
        this.a = dateTime;
        this.b = dateTime2;
        this.c = str;
        this.d = list;
        this.e = i;
        this.f = str2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof FindEventsParams)) {
            return false;
        }
        FindEventsParams findEventsParams = (FindEventsParams) obj;
        return Intrinsics.a(this.a, findEventsParams.a) && Intrinsics.a(this.b, findEventsParams.b) && Intrinsics.a(this.c, findEventsParams.c) && this.d.equals(findEventsParams.d) && this.e == findEventsParams.e && Intrinsics.a(this.f, findEventsParams.f);
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b, this.c, this.d, Integer.valueOf(this.e), this.f);
    }
}
