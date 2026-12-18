package com.google.android.appfunctions.schema.clock.alarms.v1;

import androidx.appfunctions.AppFunctionSerializable;
import androidx.compose.foundation.layout.WindowInsetsSides;
import com.google.android.appfunctions.schema.types.v1.DateTime;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@AppFunctionSerializable
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/google/android/appfunctions/schema/clock/alarms/v1/FindAlarmsParams;", "", "Companion", "java.com.google.android.libraries.llm.appfunctions.appfunctions_schema2.src.com.google.android.appfunctions.schema.clock.alarms.v1_v1"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
public final class FindAlarmsParams {
    public final DateTime a;
    public final DateTime b;
    public final String c;
    public final String d;
    public final DayPattern e;
    public final int f;
    public final String g;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001:\u0001\u0006R\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004¨\u0006\u0007"}, d2 = {"Lcom/google/android/appfunctions/schema/clock/alarms/v1/FindAlarmsParams$Companion;", "", "", "SORTING_ORDER_START_TIME_ASCENDING", "Ljava/lang/String;", "SORTING_ORDER_START_TIME_DESCENDING", "AlarmSortingOrder", "java.com.google.android.libraries.llm.appfunctions.appfunctions_schema2.src.com.google.android.appfunctions.schema.clock.alarms.v1_v1"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {

        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0000\b\u0081\u0002\u0018\u00002\u00020\u0001B\u0000¨\u0006\u0002"}, d2 = {"Lcom/google/android/appfunctions/schema/clock/alarms/v1/FindAlarmsParams$Companion$AlarmSortingOrder;", "", "java.com.google.android.libraries.llm.appfunctions.appfunctions_schema2.src.com.google.android.appfunctions.schema.clock.alarms.v1_v1"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
        @Retention(RetentionPolicy.SOURCE)
        @kotlin.annotation.Retention
        public @interface AlarmSortingOrder {
        }
    }

    public FindAlarmsParams(DateTime dateTime, DateTime dateTime2, String str, String str2, DayPattern dayPattern, int i, String str3) {
        this.a = dateTime;
        this.b = dateTime2;
        this.c = str;
        this.d = str2;
        this.e = dayPattern;
        this.f = i;
        this.g = str3;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof FindAlarmsParams)) {
            return false;
        }
        FindAlarmsParams findAlarmsParams = (FindAlarmsParams) obj;
        return Intrinsics.a(this.a, findAlarmsParams.a) && Intrinsics.a(this.b, findAlarmsParams.b) && Intrinsics.a(this.c, findAlarmsParams.c) && Intrinsics.a(this.d, findAlarmsParams.d) && Intrinsics.a(this.e, findAlarmsParams.e) && this.f == findAlarmsParams.f && Intrinsics.a(this.g, findAlarmsParams.g);
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b, this.c, this.d, this.e, Integer.valueOf(this.f), this.g);
    }
}
