package com.motorola.buds.core.prefs;

import android.content.Context;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.datastore.core.handlers.ReplaceFileCorruptionHandler;
import androidx.datastore.preferences.core.PreferenceDataStore;
import androidx.datastore.preferences.core.PreferenceDataStoreFactory;
import com.motorola.buds.core.utils.PlatformContextHolder;
import defpackage.j;
import defpackage.k;
import defpackage.u0;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"buds-core_release"}, k = 2, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@JvmName
@SourceDebugExtension
public final class AndroidDataStoreFactory {
    public static final PreferenceDataStore a(Object obj, String str) {
        if (obj instanceof Context) {
            PlatformContextHolder.a = ((Context) obj).getApplicationContext();
            return PreferenceDataStoreFactory.a(new ReplaceFileCorruptionHandler(new k(3)), new u0(obj, 0, str));
        }
        j.x("Android DataStore requires a Context");
        return null;
    }
}
