package org.slf4j;

import org.slf4j.helpers.BasicMarkerFactory;
import org.slf4j.helpers.Reporter;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public class MarkerFactory {
    static {
        if (LoggerFactory.c() != null) {
            return;
        }
        Reporter.b("Failed to find provider");
        Reporter.b("Defaulting to BasicMarkerFactory.");
        new BasicMarkerFactory();
    }
}
