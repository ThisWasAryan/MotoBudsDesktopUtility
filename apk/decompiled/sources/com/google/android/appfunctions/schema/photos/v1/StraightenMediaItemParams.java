package com.google.android.appfunctions.schema.photos.v1;

import android.net.Uri;
import androidx.appfunctions.AppFunctionSerializable;
import androidx.compose.foundation.layout.WindowInsetsSides;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@AppFunctionSerializable
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/google/android/appfunctions/schema/photos/v1/StraightenMediaItemParams;", "", "java.com.google.android.libraries.llm.appfunctions.appfunctions_schema2.src.com.google.android.appfunctions.schema.photos.v1_v1"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
public final class StraightenMediaItemParams {
    public final String a;
    public final Uri b;
    public final Boolean c;
    public final Double d;

    public StraightenMediaItemParams(String str, Uri uri, Boolean bool, Double d) {
        this.a = str;
        this.b = uri;
        this.c = bool;
        this.d = d;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof StraightenMediaItemParams)) {
            return false;
        }
        StraightenMediaItemParams straightenMediaItemParams = (StraightenMediaItemParams) obj;
        if (!Intrinsics.a(this.a, straightenMediaItemParams.a) || !Intrinsics.a(this.b, straightenMediaItemParams.b) || !Intrinsics.a(this.c, straightenMediaItemParams.c)) {
            return false;
        }
        Double d = straightenMediaItemParams.d;
        Double d2 = this.d;
        if (d2 == null) {
            return d == null;
        }
        return d != null && d2.doubleValue() == d.doubleValue();
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b, this.c, this.d);
    }
}
