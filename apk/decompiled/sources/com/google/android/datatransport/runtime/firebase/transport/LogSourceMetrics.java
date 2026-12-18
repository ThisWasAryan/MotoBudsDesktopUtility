package com.google.android.datatransport.runtime.firebase.transport;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public final class LogSourceMetrics {
    public static final /* synthetic */ int c = 0;
    public final String a;
    public final List b;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static final class Builder {
        public String a = "";
        public List b = new ArrayList();
    }

    static {
        Collections.unmodifiableList(new Builder().b);
    }

    public LogSourceMetrics(String str, List list) {
        this.a = str;
        this.b = list;
    }
}
