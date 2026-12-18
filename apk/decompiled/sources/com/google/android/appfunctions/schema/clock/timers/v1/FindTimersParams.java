package com.google.android.appfunctions.schema.clock.timers.v1;

import androidx.appfunctions.AppFunctionSerializable;
import androidx.compose.foundation.layout.WindowInsetsSides;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@AppFunctionSerializable
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/google/android/appfunctions/schema/clock/timers/v1/FindTimersParams;", "", "Companion", "java.com.google.android.libraries.llm.appfunctions.appfunctions_schema2.src.com.google.android.appfunctions.schema.clock.timers.v1_v1"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
public final class FindTimersParams {
    public final String a;
    public final String b;
    public final int c;
    public final String d;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001:\u0001\u0006R\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004¨\u0006\u0007"}, d2 = {"Lcom/google/android/appfunctions/schema/clock/timers/v1/FindTimersParams$Companion;", "", "", "SORTING_ORDER_EXPIRE_TIME_ASCENDING", "Ljava/lang/String;", "SORTING_ORDER_EXPIRE_TIME_DESCENDING", "TimerSortingOrder", "java.com.google.android.libraries.llm.appfunctions.appfunctions_schema2.src.com.google.android.appfunctions.schema.clock.timers.v1_v1"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {

        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0000\b\u0081\u0002\u0018\u00002\u00020\u0001B\u0000¨\u0006\u0002"}, d2 = {"Lcom/google/android/appfunctions/schema/clock/timers/v1/FindTimersParams$Companion$TimerSortingOrder;", "", "java.com.google.android.libraries.llm.appfunctions.appfunctions_schema2.src.com.google.android.appfunctions.schema.clock.timers.v1_v1"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
        @Retention(RetentionPolicy.SOURCE)
        @kotlin.annotation.Retention
        public @interface TimerSortingOrder {
        }
    }

    public FindTimersParams(int i, String str, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = i;
        this.d = str3;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof FindTimersParams)) {
            return false;
        }
        FindTimersParams findTimersParams = (FindTimersParams) obj;
        return Intrinsics.a(this.a, findTimersParams.a) && Intrinsics.a(this.b, findTimersParams.b) && this.c == findTimersParams.c && Intrinsics.a(this.d, findTimersParams.d);
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b, Integer.valueOf(this.c), this.d);
    }
}
