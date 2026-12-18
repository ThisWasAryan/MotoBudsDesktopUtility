package androidx.work.impl.utils;

import android.app.Application;
import android.content.Context;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.work.Configuration;
import androidx.work.Logger;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"work-runtime_release"}, k = 2, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@JvmName
@SourceDebugExtension
public final class ProcessUtils {
    static {
        Logger.g("ProcessUtils");
    }

    public static final boolean a(Context context, Configuration configuration) {
        context.getClass();
        configuration.getClass();
        String processName = Application.getProcessName();
        processName.getClass();
        return processName.equals(context.getApplicationInfo().processName);
    }
}
