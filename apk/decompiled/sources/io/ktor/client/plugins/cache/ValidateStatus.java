package io.ktor.client.plugins.cache;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/client/plugins/cache/ValidateStatus;", "", "ktor-client-core"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class ValidateStatus {
    public static final ValidateStatus f;
    public static final ValidateStatus g;
    public static final ValidateStatus h;
    public static final /* synthetic */ ValidateStatus[] i;
    public static final /* synthetic */ EnumEntries j;

    static {
        ValidateStatus validateStatus = new ValidateStatus("ShouldValidate", 0);
        f = validateStatus;
        ValidateStatus validateStatus2 = new ValidateStatus("ShouldNotValidate", 1);
        g = validateStatus2;
        ValidateStatus validateStatus3 = new ValidateStatus("ShouldWarn", 2);
        h = validateStatus3;
        ValidateStatus[] validateStatusArr = {validateStatus, validateStatus2, validateStatus3};
        i = validateStatusArr;
        j = EnumEntriesKt.a(validateStatusArr);
    }

    public static ValidateStatus valueOf(String str) {
        return (ValidateStatus) Enum.valueOf(ValidateStatus.class, str);
    }

    public static ValidateStatus[] values() {
        return (ValidateStatus[]) i.clone();
    }
}
