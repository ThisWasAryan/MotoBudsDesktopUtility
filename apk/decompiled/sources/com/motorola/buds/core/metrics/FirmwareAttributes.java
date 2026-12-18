package com.motorola.buds.core.metrics;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 com.motorola.buds.core.metrics.FirmwareAttributes[], still in use, count: 1, list:
  (r0v1 com.motorola.buds.core.metrics.FirmwareAttributes[]) from 0x005a: INVOKE (r0v1 com.motorola.buds.core.metrics.FirmwareAttributes[]) STATIC call: kotlin.enums.EnumEntriesKt.a(java.lang.Enum[]):kotlin.enums.EnumEntries A[MD:(java.lang.Enum[]):kotlin.enums.EnumEntries (m), WRAPPED] (LINE:91)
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
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/motorola/buds/core/metrics/FirmwareAttributes;", "", "Companion", "buds-core_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class FirmwareAttributes {
    j(56, "BUD_ADDR", "bud_addr"),
    k(56, "BUD_SERIAL", "bud_serial"),
    l(56, "FIRMWARE", "firmware"),
    m(56, "BUD_MODEL", "bud_model"),
    n(24, "FW_DATA", "fw_data");

    public static final Companion i;
    public static final /* synthetic */ EnumEntries p;
    public final String f;
    public final int g;
    public final int h;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/motorola/buds/core/metrics/FirmwareAttributes$Companion;", "", "", "TAG", "Ljava/lang/String;", "buds-core_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
        public static boolean a(FirmwareAttributes firmwareAttributes, String str) {
            firmwareAttributes.getClass();
            TYPE type = TYPE.f;
            return str != null && str.length() != 0 && str.length() >= firmwareAttributes.g && str.length() <= firmwareAttributes.h;
        }
    }

    static {
        TYPE type = TYPE.f;
        CATEGORY[] categoryArr = CATEGORY.f;
        p = EnumEntriesKt.a(firmwareAttributesArr);
        i = new Companion();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FirmwareAttributes(int i2, String str, String str2) {
        super(str, i);
        TYPE type = TYPE.f;
        int i3 = (i2 & 32) != 0 ? 0 : 1;
        this.f = str2;
        this.g = i3;
        this.h = i;
    }

    public static FirmwareAttributes valueOf(String str) {
        return (FirmwareAttributes) Enum.valueOf(FirmwareAttributes.class, str);
    }

    public static FirmwareAttributes[] values() {
        return (FirmwareAttributes[]) o.clone();
    }
}
