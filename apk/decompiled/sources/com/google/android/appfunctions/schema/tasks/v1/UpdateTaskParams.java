package com.google.android.appfunctions.schema.tasks.v1;

import androidx.appfunctions.AppFunctionSerializable;
import androidx.compose.foundation.layout.WindowInsetsSides;
import com.google.android.appfunctions.schema.types.v1.SetField;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@AppFunctionSerializable
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/google/android/appfunctions/schema/tasks/v1/UpdateTaskParams;", "", "java.com.google.android.libraries.llm.appfunctions.appfunctions_schema2.src.com.google.android.appfunctions.schema.tasks.v1_v1"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
public final class UpdateTaskParams {
    public final String a;
    public final SetField b;
    public final SetField c;
    public final SetField d;
    public final SetField e;
    public final SetField f;
    public final SetField g;

    public UpdateTaskParams(String str, SetField setField, SetField setField2, SetField setField3, SetField setField4, SetField setField5, SetField setField6) {
        this.a = str;
        this.b = setField;
        this.c = setField2;
        this.d = setField3;
        this.e = setField4;
        this.f = setField5;
        this.g = setField6;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof UpdateTaskParams)) {
            return false;
        }
        UpdateTaskParams updateTaskParams = (UpdateTaskParams) obj;
        return this.a.equals(updateTaskParams.a) && Intrinsics.a(this.b, updateTaskParams.b) && Intrinsics.a(this.c, updateTaskParams.c) && Intrinsics.a(this.d, updateTaskParams.d) && Intrinsics.a(this.e, updateTaskParams.e) && Intrinsics.a(this.f, updateTaskParams.f) && Intrinsics.a(this.g, updateTaskParams.g);
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b, this.c, this.d, this.e, this.f, this.g);
    }
}
