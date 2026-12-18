package com.motorola.otalib.main.Settings;

import androidx.compose.foundation.layout.WindowInsetsSides;
import com.motorola.otalib.common.settings.ISetting;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 com.motorola.otalib.main.Settings.LibConfigs[], still in use, count: 1, list:
  (r0v1 com.motorola.otalib.main.Settings.LibConfigs[]) from 0x004c: INVOKE (r0v1 com.motorola.otalib.main.Settings.LibConfigs[]) STATIC call: kotlin.enums.EnumEntriesKt.a(java.lang.Enum[]):kotlin.enums.EnumEntries A[MD:(java.lang.Enum[]):kotlin.enums.EnumEntries (m), WRAPPED] (LINE:77)
	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002¨\u0006\u0003"}, d2 = {"Lcom/motorola/otalib/main/Settings/LibConfigs;", "Lcom/motorola/otalib/common/settings/ISetting;", "", "shared-1.03.035_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
public final class LibConfigs implements ISetting {
    /* JADX INFO: Fake field, exist only in values array */
    PROVISION_TIME("otalib.service.update.provisionTime"),
    /* JADX INFO: Fake field, exist only in values array */
    CHECK_FOR_UPGRADE_URL("ota.service.update.check.url"),
    /* JADX INFO: Fake field, exist only in values array */
    OTA_CONTEXT("ota.service.update.context"),
    /* JADX INFO: Fake field, exist only in values array */
    BACKOFF_VALUES("otalib.service.update.backoff_values"),
    /* JADX INFO: Fake field, exist only in values array */
    OTA_LIB_DOWNLOAD_RETRY_ATTEMPTS("otalib.service.update.retry_attempts"),
    /* JADX INFO: Fake field, exist only in values array */
    OTA_LIB_DOWNLOAD_EXCEPTION_RETRY_ATTEMPTS("otalib.service.update.exception_retry_attempts"),
    /* JADX INFO: Fake field, exist only in values array */
    UPDATE_SESSION_MAPPER("com.motorola.ccc.ota.UPDATE_SESSION_MAPPER");

    public static final /* synthetic */ EnumEntries g;

    static {
        g = EnumEntriesKt.a(libConfigsArr);
    }

    public LibConfigs(String str) {
        super(str, i);
    }

    public static LibConfigs valueOf(String str) {
        return (LibConfigs) Enum.valueOf(LibConfigs.class, str);
    }

    public static LibConfigs[] values() {
        return (LibConfigs[]) f.clone();
    }
}
