package com.google.android.appfunctions.schema.browser.v1;

import androidx.appfunctions.AppFunctionSerializable;
import androidx.compose.foundation.layout.WindowInsetsSides;
import com.google.android.appfunctions.schema.types.v1.SetField;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@AppFunctionSerializable
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/google/android/appfunctions/schema/browser/v1/UpdateBookmarkParams;", "", "java.com.google.android.libraries.llm.appfunctions.appfunctions_schema2.src.com.google.android.appfunctions.schema.browser.v1_v1"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
public final class UpdateBookmarkParams {
    public final String a;
    public final SetField b;
    public final SetField c;

    public UpdateBookmarkParams(String str, SetField setField, SetField setField2) {
        this.a = str;
        this.b = setField;
        this.c = setField2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof UpdateBookmarkParams)) {
            return false;
        }
        UpdateBookmarkParams updateBookmarkParams = (UpdateBookmarkParams) obj;
        return this.a.equals(updateBookmarkParams.a) && Intrinsics.a(this.b, updateBookmarkParams.b) && Intrinsics.a(this.c, updateBookmarkParams.c);
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b, this.c);
    }
}
