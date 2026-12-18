package org.slf4j.helpers;

import java.util.HashMap;
import java.util.Map;
import org.slf4j.spi.MDCAdapter;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public class BasicMDCAdapter implements MDCAdapter {
    public final InheritableThreadLocal a;

    /* JADX INFO: renamed from: org.slf4j.helpers.BasicMDCAdapter$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public class AnonymousClass1 extends InheritableThreadLocal<Map<String, String>> {
        @Override // java.lang.InheritableThreadLocal
        public final Map<String, String> childValue(Map<String, String> map) {
            Map<String, String> map2 = map;
            if (map2 == null) {
                return null;
            }
            return new HashMap(map2);
        }
    }

    public BasicMDCAdapter() {
        new ThreadLocal();
        this.a = new AnonymousClass1();
    }

    @Override // org.slf4j.spi.MDCAdapter
    public final void a(Map map) {
        this.a.set(map != null ? new HashMap(map) : null);
    }

    @Override // org.slf4j.spi.MDCAdapter
    public final Map b() {
        Map map = (Map) this.a.get();
        if (map != null) {
            return new HashMap(map);
        }
        return null;
    }

    @Override // org.slf4j.spi.MDCAdapter
    public final void clear() {
        InheritableThreadLocal inheritableThreadLocal = this.a;
        Map map = (Map) inheritableThreadLocal.get();
        if (map != null) {
            map.clear();
            inheritableThreadLocal.remove();
        }
    }
}
