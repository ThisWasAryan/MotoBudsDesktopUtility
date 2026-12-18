package com.google.android.gms.internal.base;

import com.google.android.gms.common.util.concurrent.NumberedThreadFactory;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public interface zam {
    ExecutorService a(NumberedThreadFactory numberedThreadFactory);

    ExecutorService b(int i, NumberedThreadFactory numberedThreadFactory);
}
