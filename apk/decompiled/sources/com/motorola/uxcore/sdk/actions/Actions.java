package com.motorola.uxcore.sdk.actions;

import androidx.annotation.Keep;
import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Keep
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u001f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\bj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lcom/motorola/uxcore/sdk/actions/Actions;", "", "packageName", "", "intent", "minSupportedVersion", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getIntent", "()Ljava/lang/String;", "getMinSupportedVersion", "getPackageName", "MOTO_AI_SERVICE", "MOTO_KNOWN_SIGNER_SERVICE", "moto_ai_sdk-8.02.0090_release"}, k = 1, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
public enum Actions {
    MOTO_AI_SERVICE("com.motorola.uxcore", "com.motorola.ai.MOTO_AI_SERVICE", "8.02.XXXX"),
    MOTO_KNOWN_SIGNER_SERVICE("com.motorola.uxcore", "com.motorola.uxcore.action.BIND_UXCORE_SERVICE", "8.02.XXXX");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.a(values());

    @NotNull
    private final String intent;

    @NotNull
    private final String minSupportedVersion;

    @NotNull
    private final String packageName;

    Actions(String str, String str2, String str3) {
        this.packageName = str;
        this.intent = str2;
        this.minSupportedVersion = str3;
    }

    @NotNull
    public static EnumEntries<Actions> getEntries() {
        return $ENTRIES;
    }

    @NotNull
    public final String getIntent() {
        return this.intent;
    }

    @NotNull
    public final String getMinSupportedVersion() {
        return this.minSupportedVersion;
    }

    @NotNull
    public final String getPackageName() {
        return this.packageName;
    }
}
