package com.motorola.buds.core.firmware;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.datastore.preferences.core.PreferenceDataStore;
import androidx.datastore.preferences.core.Preferences;
import androidx.datastore.preferences.core.PreferencesKt;
import defpackage.l;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/motorola/buds/core/firmware/FirmwareRepository;", "", "Companion", "buds-core_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class FirmwareRepository {
    public static final Preferences.Key b = new Preferences.Key("last_check_in_time");
    public final PreferenceDataStore a;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005R\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0005¨\u0006\b"}, d2 = {"Lcom/motorola/buds/core/firmware/FirmwareRepository$Companion;", "", "Landroidx/datastore/preferences/core/Preferences$Key;", "", "LAST_CHECK_IN_TIME", "Landroidx/datastore/preferences/core/Preferences$Key;", "", "GLOBAL_OTA_PROGRESS", "buds-core_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
        public static final Preferences.Key a(String str) {
            Preferences.Key key = FirmwareRepository.b;
            return new Preferences.Key(l.k("last_version_", str, "_is_critical"));
        }

        public static final Preferences.Key b(String str) {
            Preferences.Key key = FirmwareRepository.b;
            return new Preferences.Key(l.k("last_version_", str, "_MD5"));
        }

        public static final Preferences.Key c(String str) {
            Preferences.Key key = FirmwareRepository.b;
            return new Preferences.Key(l.k("last_version_", str, "_notes"));
        }

        public static final Preferences.Key d(String str) {
            Preferences.Key key = FirmwareRepository.b;
            return new Preferences.Key(str + "_progress");
        }

        public static final Preferences.Key e(String str) {
            Preferences.Key key = FirmwareRepository.b;
            return new Preferences.Key(l.k("last_version_", str, "_size"));
        }

        public static final Preferences.Key f(String str) {
            Preferences.Key key = FirmwareRepository.b;
            return new Preferences.Key(l.k("last_version_", str, "_l"));
        }
    }

    static {
        new Preferences.Key("global_ota_progress");
    }

    public FirmwareRepository(PreferenceDataStore preferenceDataStore) {
        this.a = preferenceDataStore;
        preferenceDataStore.a.getD();
    }

    public final Object a(String str, int i, SuspendLambda suspendLambda) {
        Object objA = PreferencesKt.a(this.a, new FirmwareRepository$updateOtaProgress$2(str, i, null), suspendLambda);
        return objA == CoroutineSingletons.f ? objA : Unit.a;
    }
}
