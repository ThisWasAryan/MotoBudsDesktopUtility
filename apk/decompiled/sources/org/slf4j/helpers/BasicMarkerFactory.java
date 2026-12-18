package org.slf4j.helpers;

import java.util.concurrent.ConcurrentHashMap;
import org.slf4j.IMarkerFactory;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public class BasicMarkerFactory implements IMarkerFactory {
    public BasicMarkerFactory() {
        new ConcurrentHashMap();
    }
}
