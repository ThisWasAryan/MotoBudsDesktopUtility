package com.motorola.uxcore.sdk.model;

import androidx.annotation.Keep;
import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.Serializable;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'MOTO_AI_ERROR_TRY_AGAIN' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByField(EnumVisitor.java:399)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByWrappedInsn(EnumVisitor.java:364)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:349)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInvoke(EnumVisitor.java:315)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:288)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:160)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Keep
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0019\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011¨\u0006\u0012"}, d2 = {"Lcom/motorola/uxcore/sdk/model/MotoAIErrorMessage;", "", "message", "", "isRecoverable", "", "(Ljava/lang/String;ILjava/lang/String;Z)V", "()Z", "getMessage", "()Ljava/lang/String;", "MOTO_AI_NOT_SUPPORTED", "MOTO_AI_INVALID_QUERY", "MOTO_AI_NOT_SETUP", "MOTO_AI_ERROR_TRY_AGAIN", "MOTO_AI_NOTIFICATION_PERMISSION_DENIED", "MOTO_AI_ON_LOCK_SCREEN_NOT_ENABLED", "MOTO_AI_NO_INTERNET", "ERROR_NO_NEW_NOTIFICATIONS", "moto_ai_sdk-8.02.0090_release"}, k = 1, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
@Serializable
public final class MotoAIErrorMessage {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ MotoAIErrorMessage[] $VALUES;
    public static final MotoAIErrorMessage ERROR_NO_NEW_NOTIFICATIONS;
    public static final MotoAIErrorMessage MOTO_AI_ERROR_TRY_AGAIN;
    private final boolean isRecoverable;

    @NotNull
    private final String message;
    public static final MotoAIErrorMessage MOTO_AI_NOT_SUPPORTED = new MotoAIErrorMessage("MOTO_AI_NOT_SUPPORTED", 0, "MotoAI not supported", false, 2, null);
    public static final MotoAIErrorMessage MOTO_AI_INVALID_QUERY = new MotoAIErrorMessage("MOTO_AI_INVALID_QUERY", 1, "MotoAI receives invalid query", false, 2, null);
    public static final MotoAIErrorMessage MOTO_AI_NOT_SETUP = new MotoAIErrorMessage("MOTO_AI_NOT_SETUP", 2, "MotoAI is not setup", true);
    public static final MotoAIErrorMessage MOTO_AI_NOTIFICATION_PERMISSION_DENIED = new MotoAIErrorMessage("MOTO_AI_NOTIFICATION_PERMISSION_DENIED", 4, "MotoAI notification permission denied", true);
    public static final MotoAIErrorMessage MOTO_AI_ON_LOCK_SCREEN_NOT_ENABLED = new MotoAIErrorMessage("MOTO_AI_ON_LOCK_SCREEN_NOT_ENABLED", 5, "MotoAI on lock screen not enabled", true);
    public static final MotoAIErrorMessage MOTO_AI_NO_INTERNET = new MotoAIErrorMessage("MOTO_AI_NO_INTERNET", 6, "No internet in phone", true);

    private static final /* synthetic */ MotoAIErrorMessage[] $values() {
        return new MotoAIErrorMessage[]{MOTO_AI_NOT_SUPPORTED, MOTO_AI_INVALID_QUERY, MOTO_AI_NOT_SETUP, MOTO_AI_ERROR_TRY_AGAIN, MOTO_AI_NOTIFICATION_PERMISSION_DENIED, MOTO_AI_ON_LOCK_SCREEN_NOT_ENABLED, MOTO_AI_NO_INTERNET, ERROR_NO_NEW_NOTIFICATIONS};
    }

    static {
        int i = 2;
        DefaultConstructorMarker defaultConstructorMarker = null;
        boolean z = false;
        MOTO_AI_ERROR_TRY_AGAIN = new MotoAIErrorMessage("MOTO_AI_ERROR_TRY_AGAIN", 3, "MotoAI error try again", z, i, defaultConstructorMarker);
        ERROR_NO_NEW_NOTIFICATIONS = new MotoAIErrorMessage("ERROR_NO_NEW_NOTIFICATIONS", 7, "No new notifications", z, i, defaultConstructorMarker);
        MotoAIErrorMessage[] motoAIErrorMessageArr$values = $values();
        $VALUES = motoAIErrorMessageArr$values;
        $ENTRIES = EnumEntriesKt.a(motoAIErrorMessageArr$values);
    }

    public /* synthetic */ MotoAIErrorMessage(String str, int i, String str2, boolean z, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i, str2, (i2 & 2) != 0 ? false : z);
    }

    @NotNull
    public static EnumEntries<MotoAIErrorMessage> getEntries() {
        return $ENTRIES;
    }

    public static MotoAIErrorMessage valueOf(String str) {
        return (MotoAIErrorMessage) Enum.valueOf(MotoAIErrorMessage.class, str);
    }

    public static MotoAIErrorMessage[] values() {
        return (MotoAIErrorMessage[]) $VALUES.clone();
    }

    @NotNull
    public final String getMessage() {
        return this.message;
    }

    /* JADX INFO: renamed from: isRecoverable, reason: from getter */
    public final boolean getIsRecoverable() {
        return this.isRecoverable;
    }

    private MotoAIErrorMessage(String str, int i, String str2, boolean z) {
        super(str, i);
        this.message = str2;
        this.isRecoverable = z;
    }
}
