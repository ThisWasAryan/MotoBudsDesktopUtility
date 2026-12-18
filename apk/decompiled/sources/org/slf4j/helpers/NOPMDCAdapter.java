package org.slf4j.helpers;

import java.util.Map;
import org.slf4j.spi.MDCAdapter;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public class NOPMDCAdapter implements MDCAdapter {
    @Override // org.slf4j.spi.MDCAdapter
    public final Map b() {
        return null;
    }

    @Override // org.slf4j.spi.MDCAdapter
    public final void clear() {
    }

    @Override // org.slf4j.spi.MDCAdapter
    public final void a(Map map) {
    }
}
