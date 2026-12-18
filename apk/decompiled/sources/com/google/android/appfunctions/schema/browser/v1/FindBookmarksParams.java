package com.google.android.appfunctions.schema.browser.v1;

import androidx.appfunctions.AppFunctionSerializable;
import androidx.compose.foundation.layout.WindowInsetsSides;
import com.google.android.appfunctions.schema.types.v1.DateTime;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@AppFunctionSerializable
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/google/android/appfunctions/schema/browser/v1/FindBookmarksParams;", "", "java.com.google.android.libraries.llm.appfunctions.appfunctions_schema2.src.com.google.android.appfunctions.schema.browser.v1_v1"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
public final class FindBookmarksParams {
    public final String a;
    public final DateTime b;
    public final DateTime c;
    public final int d;

    public FindBookmarksParams(int i, DateTime dateTime, DateTime dateTime2, String str) {
        this.a = str;
        this.b = dateTime;
        this.c = dateTime2;
        this.d = i;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof FindBookmarksParams)) {
            return false;
        }
        FindBookmarksParams findBookmarksParams = (FindBookmarksParams) obj;
        return Intrinsics.a(this.a, findBookmarksParams.a) && Intrinsics.a(this.b, findBookmarksParams.b) && Intrinsics.a(this.c, findBookmarksParams.c) && this.d == findBookmarksParams.d;
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b, this.c, Integer.valueOf(this.d));
    }
}
