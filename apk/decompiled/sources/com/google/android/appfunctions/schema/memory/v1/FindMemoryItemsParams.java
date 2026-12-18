package com.google.android.appfunctions.schema.memory.v1;

import androidx.appfunctions.AppFunctionSerializable;
import androidx.compose.foundation.layout.WindowInsetsSides;
import com.google.android.appfunctions.schema.types.v1.DateTime;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@AppFunctionSerializable
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/google/android/appfunctions/schema/memory/v1/FindMemoryItemsParams;", "", "java.com.google.android.libraries.llm.appfunctions.appfunctions_schema2.src.com.google.android.appfunctions.schema.memory.v1_v1"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
public final class FindMemoryItemsParams {
    public final String a;
    public final DateTime b;
    public final DateTime c;
    public final Integer d;
    public final String e;

    public FindMemoryItemsParams(String str, DateTime dateTime, DateTime dateTime2, Integer num, String str2) {
        this.a = str;
        this.b = dateTime;
        this.c = dateTime2;
        this.d = num;
        this.e = str2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof FindMemoryItemsParams)) {
            return false;
        }
        FindMemoryItemsParams findMemoryItemsParams = (FindMemoryItemsParams) obj;
        return this.a.equals(findMemoryItemsParams.a) && Intrinsics.a(this.b, findMemoryItemsParams.b) && Intrinsics.a(this.c, findMemoryItemsParams.c) && Intrinsics.a(this.d, findMemoryItemsParams.d) && Intrinsics.a(this.e, findMemoryItemsParams.e);
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b, this.c, this.d, this.e);
    }
}
