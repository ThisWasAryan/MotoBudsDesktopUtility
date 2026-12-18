package com.google.android.datatransport.runtime.firebase.transport;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public final class ClientMetrics {
    public static final /* synthetic */ int e = 0;
    public final TimeWindow a;
    public final List b;
    public final GlobalMetrics c;
    public final String d;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static final class Builder {
        public TimeWindow a = null;
        public final ArrayList b = new ArrayList();
        public GlobalMetrics c = null;
        public String d = "";
    }

    static {
        Collections.unmodifiableList(new Builder().b);
    }

    public ClientMetrics(TimeWindow timeWindow, List list, GlobalMetrics globalMetrics, String str) {
        this.a = timeWindow;
        this.b = list;
        this.c = globalMetrics;
        this.d = str;
    }
}
