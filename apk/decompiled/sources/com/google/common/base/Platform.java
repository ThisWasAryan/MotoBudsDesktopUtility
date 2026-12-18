package com.google.common.base;

import com.google.common.annotations.GwtCompatible;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
final class Platform {
    public static final JdkPatternCompiler a;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static final class JdkPatternCompiler implements PatternCompiler {
    }

    static {
        Logger.getLogger(Platform.class.getName());
        a = new JdkPatternCompiler();
    }
}
