package org.slf4j.helpers;

import org.slf4j.Logger;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class MarkerIgnoringBase extends NamedLoggerBase implements Logger {
    @Override // org.slf4j.helpers.NamedLoggerBase, org.slf4j.Logger
    public final /* bridge */ /* synthetic */ String getName() {
        return null;
    }

    public final String toString() {
        return getClass().getName().concat("(null)");
    }
}
