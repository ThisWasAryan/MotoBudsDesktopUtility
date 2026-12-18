package androidx.window.core;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001¨\u0006\u0002"}, d2 = {"Landroidx/window/core/VerificationMode;", "", "window_release"}, k = 1, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
public final class VerificationMode {
    public static final VerificationMode f;
    public static final VerificationMode g;
    public static final VerificationMode h;
    public static final /* synthetic */ VerificationMode[] i;
    public static final /* synthetic */ EnumEntries j;

    static {
        VerificationMode verificationMode = new VerificationMode("STRICT", 0);
        f = verificationMode;
        VerificationMode verificationMode2 = new VerificationMode("LOG", 1);
        g = verificationMode2;
        VerificationMode verificationMode3 = new VerificationMode("QUIET", 2);
        h = verificationMode3;
        VerificationMode[] verificationModeArr = {verificationMode, verificationMode2, verificationMode3};
        i = verificationModeArr;
        j = EnumEntriesKt.a(verificationModeArr);
    }

    public static VerificationMode valueOf(String str) {
        return (VerificationMode) Enum.valueOf(VerificationMode.class, str);
    }

    public static VerificationMode[] values() {
        return (VerificationMode[]) i.clone();
    }
}
