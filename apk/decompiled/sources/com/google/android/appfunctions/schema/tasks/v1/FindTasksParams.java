package com.google.android.appfunctions.schema.tasks.v1;

import androidx.appfunctions.AppFunctionSerializable;
import androidx.compose.foundation.layout.WindowInsetsSides;
import com.google.android.appfunctions.schema.types.v1.DateTime;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@AppFunctionSerializable
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/google/android/appfunctions/schema/tasks/v1/FindTasksParams;", "", "java.com.google.android.libraries.llm.appfunctions.appfunctions_schema2.src.com.google.android.appfunctions.schema.tasks.v1_v1"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
public final class FindTasksParams {
    public final String a;
    public final Boolean b;
    public final DateTime c;
    public final DateTime d;
    public final String e;
    public final int f;

    public FindTasksParams(String str, Boolean bool, DateTime dateTime, DateTime dateTime2, String str2, int i) {
        this.a = str;
        this.b = bool;
        this.c = dateTime;
        this.d = dateTime2;
        this.e = str2;
        this.f = i;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof FindTasksParams)) {
            return false;
        }
        FindTasksParams findTasksParams = (FindTasksParams) obj;
        return Intrinsics.a(this.a, findTasksParams.a) && Intrinsics.a(this.b, findTasksParams.b) && Intrinsics.a(this.c, findTasksParams.c) && Intrinsics.a(this.d, findTasksParams.d) && Intrinsics.a(this.e, findTasksParams.e) && this.f == findTasksParams.f;
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b, this.c, this.d, this.e, Integer.valueOf(this.f));
    }
}
