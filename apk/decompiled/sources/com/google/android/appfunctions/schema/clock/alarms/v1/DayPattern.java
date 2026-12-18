package com.google.android.appfunctions.schema.clock.alarms.v1;

import androidx.appfunctions.AppFunctionSerializable;
import androidx.compose.foundation.layout.WindowInsetsSides;
import com.google.android.appfunctions.schema.types.v1.Date;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@AppFunctionSerializable
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/google/android/appfunctions/schema/clock/alarms/v1/DayPattern;", "", "java.com.google.android.libraries.llm.appfunctions.appfunctions_schema2.src.com.google.android.appfunctions.schema.clock.alarms.v1_v1"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
public final class DayPattern {
    public final Date a;
    public final String b;

    public DayPattern(Date date, String str) {
        this.a = date;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof DayPattern)) {
            return false;
        }
        DayPattern dayPattern = (DayPattern) obj;
        return Intrinsics.a(this.a, dayPattern.a) && Intrinsics.a(this.b, dayPattern.b);
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b);
    }
}
