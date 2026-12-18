package com.google.android.datatransport.cct.internal;

import com.google.auto.value.AutoValue;
import com.google.firebase.encoders.annotations.Encodable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@AutoValue
@Encodable
public abstract class BatchedLogRequest {
    public static BatchedLogRequest a(ArrayList arrayList) {
        return new AutoValue_BatchedLogRequest(arrayList);
    }

    public abstract List b();
}
