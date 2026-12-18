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
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/google/android/appfunctions/schema/tasks/v1/CreateTaskParams;", "", "java.com.google.android.libraries.llm.appfunctions.appfunctions_schema2.src.com.google.android.appfunctions.schema.tasks.v1_v1"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
public final class CreateTaskParams {
    public final String a;
    public final String b;
    public final Boolean c;
    public final DateTime d;
    public final Boolean e;
    public final String f;
    public final String g;
    public final String h;

    public CreateTaskParams(DateTime dateTime, Boolean bool, Boolean bool2, String str, String str2, String str3, String str4, String str5) {
        this.a = str;
        this.b = str2;
        this.c = bool;
        this.d = dateTime;
        this.e = bool2;
        this.f = str3;
        this.g = str4;
        this.h = str5;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof CreateTaskParams)) {
            return false;
        }
        CreateTaskParams createTaskParams = (CreateTaskParams) obj;
        return this.a.equals(createTaskParams.a) && Intrinsics.a(this.b, createTaskParams.b) && Intrinsics.a(this.c, createTaskParams.c) && Intrinsics.a(this.d, createTaskParams.d) && Intrinsics.a(this.e, createTaskParams.e) && Intrinsics.a(this.f, createTaskParams.f) && Intrinsics.a(this.g, createTaskParams.g) && Intrinsics.a(this.h, createTaskParams.h);
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h);
    }
}
