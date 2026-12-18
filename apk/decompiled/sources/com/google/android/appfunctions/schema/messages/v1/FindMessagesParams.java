package com.google.android.appfunctions.schema.messages.v1;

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
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/google/android/appfunctions/schema/messages/v1/FindMessagesParams;", "", "java.com.google.android.libraries.llm.appfunctions.appfunctions_schema2.src.com.google.android.appfunctions.schema.messages.v1_v1"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
public final class FindMessagesParams {
    public final String a;
    public final List b;
    public final DateTime c;
    public final DateTime d;
    public final String e;
    public final Boolean f;
    public final int g;

    public FindMessagesParams(String str, List list, DateTime dateTime, DateTime dateTime2, String str2, Boolean bool, int i) {
        this.a = str;
        this.b = list;
        this.c = dateTime;
        this.d = dateTime2;
        this.e = str2;
        this.f = bool;
        this.g = i;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof FindMessagesParams)) {
            return false;
        }
        FindMessagesParams findMessagesParams = (FindMessagesParams) obj;
        return Intrinsics.a(this.a, findMessagesParams.a) && this.b.equals(findMessagesParams.b) && Intrinsics.a(this.c, findMessagesParams.c) && Intrinsics.a(this.d, findMessagesParams.d) && Intrinsics.a(this.e, findMessagesParams.e) && Intrinsics.a(this.f, findMessagesParams.f) && this.g == findMessagesParams.g;
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b, this.c, this.d, this.e, this.f, Integer.valueOf(this.g));
    }
}
