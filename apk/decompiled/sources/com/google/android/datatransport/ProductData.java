package com.google.android.datatransport;

import com.google.auto.value.AutoValue;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@AutoValue
public abstract class ProductData {
    public static ProductData b(Integer num) {
        return new AutoValue_ProductData(num);
    }

    public abstract Integer a();
}
