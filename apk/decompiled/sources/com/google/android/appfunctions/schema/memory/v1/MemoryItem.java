package com.google.android.appfunctions.schema.memory.v1;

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
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/google/android/appfunctions/schema/memory/v1/MemoryItem;", "", "java.com.google.android.libraries.llm.appfunctions.appfunctions_schema2.src.com.google.android.appfunctions.schema.memory.v1_v1"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
public final class MemoryItem {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final List e;
    public final DateTime f;
    public final DateTime g;
    public final String h;

    public MemoryItem(String str, String str2, String str3, String str4, List list, DateTime dateTime, DateTime dateTime2, String str5) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = list;
        this.f = dateTime;
        this.g = dateTime2;
        this.h = str5;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof MemoryItem)) {
            return false;
        }
        MemoryItem memoryItem = (MemoryItem) obj;
        return this.a.equals(memoryItem.a) && Intrinsics.a(this.b, memoryItem.b) && Intrinsics.a(this.c, memoryItem.c) && this.d.equals(memoryItem.d) && this.e.equals(memoryItem.e) && this.f.equals(memoryItem.f) && this.g.equals(memoryItem.g) && Intrinsics.a(this.h, memoryItem.h);
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h);
    }
}
