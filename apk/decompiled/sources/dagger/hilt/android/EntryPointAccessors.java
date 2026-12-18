package dagger.hilt.android;

import android.content.Context;
import androidx.compose.foundation.layout.WindowInsetsSides;
import dagger.hilt.EntryPoints;
import dagger.hilt.android.internal.Contexts;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Ldagger/hilt/android/EntryPointAccessors;", "", "hilt-android_main_java_dagger_hilt_android-entry_point_accessors_internal_kt"}, k = 1, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
public final class EntryPointAccessors {
    public static final Object a(Context context, Class cls) {
        context.getClass();
        return EntryPoints.a(Contexts.a(context.getApplicationContext()), cls);
    }
}
