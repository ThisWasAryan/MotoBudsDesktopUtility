package com.motorola.uxcore.sdk;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.content.pm.SigningInfo;
import android.util.Log;
import androidx.annotation.Keep;
import androidx.compose.foundation.layout.WindowInsetsSides;
import com.motorola.uxcore.sdk.model.JsonConstants;
import com.motorola.uxcore.sdk.model.MotoAIErrorMessage;
import com.motorola.uxcore.sdk.model.URIType;
import defpackage.l;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.ArraysKt;
import kotlin.collections.MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.serialization.Serializable;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004¨\u0006\u0005"}, d2 = {"Lcom/motorola/uxcore/sdk/MotoAISDKUtil;", "", "AllMotoAIFeature", "AllMotoAIFeatures", "ErrorCode", "moto_ai_sdk-8.02.0090_release"}, k = 1, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class MotoAISDKUtil {
    public static final String[] a = {"com.motorola.uxcore", "com.motorola.aicore", "com.motorola.journal"};
    public static final Map b;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/uxcore/sdk/MotoAISDKUtil$AllMotoAIFeature;", "", "moto_ai_sdk-8.02.0090_release"}, k = 1, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
    public static final class AllMotoAIFeature {
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Keep
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, d2 = {"Lcom/motorola/uxcore/sdk/MotoAISDKUtil$AllMotoAIFeatures;", "", JsonConstants.KEY_REQUEST, "Lcom/motorola/uxcore/sdk/MotoAISDKUtil$AllMotoAIFeature;", "(Ljava/lang/String;ILcom/motorola/uxcore/sdk/MotoAISDKUtil$AllMotoAIFeature;)V", "getRequest", "()Lcom/motorola/uxcore/sdk/MotoAISDKUtil$AllMotoAIFeature;", "REQUEST_MOTO_AI_FEATURE_LIST", "REQUEST_MOTO_AI_PROMPT", "ASK_ANYTHING", "CATCH_ME_UP", "REMEMBER_THIS", "PAY_ATTENTION", "LAUNCH_FROM_HISTORY", "PERFORM_TEXT_TO_SPEECH", "moto_ai_sdk-8.02.0090_release"}, k = 1, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
    public enum AllMotoAIFeatures {
        REQUEST_MOTO_AI_FEATURE_LIST(new AllMotoAIFeature()),
        REQUEST_MOTO_AI_PROMPT(new AllMotoAIFeature()),
        ASK_ANYTHING(new AllMotoAIFeature()),
        CATCH_ME_UP(new AllMotoAIFeature()),
        REMEMBER_THIS(new AllMotoAIFeature()),
        PAY_ATTENTION(new AllMotoAIFeature()),
        LAUNCH_FROM_HISTORY(new AllMotoAIFeature()),
        PERFORM_TEXT_TO_SPEECH(new AllMotoAIFeature());

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.a(values());

        @NotNull
        private final AllMotoAIFeature request;

        AllMotoAIFeatures(AllMotoAIFeature allMotoAIFeature) {
            this.request = allMotoAIFeature;
        }

        @NotNull
        public static EnumEntries<AllMotoAIFeatures> getEntries() {
            return $ENTRIES;
        }

        @NotNull
        public final AllMotoAIFeature getRequest() {
            return this.request;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Keep
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b*\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&j\u0002\b'j\u0002\b(j\u0002\b)j\u0002\b*j\u0002\b+j\u0002\b,¨\u0006-"}, d2 = {"Lcom/motorola/uxcore/sdk/MotoAISDKUtil$ErrorCode;", "", "code", "", "(Ljava/lang/String;II)V", "getCode", "()I", "ERROR_NONE", "ERROR_UNKNOWN", "ERROR_NOT_LOGIN", "ERROR_AUTH_FAILURE", "ERROR_INPUT", "ERROR_CONTENT_SAFETY", "ERROR_INPUT_SMALL", "ERROR_INTERNET", "ERROR_LANG_SUPPORT", "ERROR_LIMIT", "ERROR_NO_NEW_NOTIFICATIONS", "ERROR_NOT_AVAILABLE", "UPDATE_AVAILABLE_UXCORE", "UPDATE_AVAILABLE_AICORE", "NOTIFICATION_PERMISSION_DENIED", "AI_SEARCH_DISABLED", "JOURNAL_NOT_AVAILABLE", "JOURNAL_DISABLED", "MOTO_AI_PERMISSION_DISABLED", "ERROR_VOICE_INPUT", "ONBOARDING_CATCH_ME_UP_NOT_LOGGED_IN", "ONBOARDING_CATCH_ME_UP_LOGGED_IN", "ONBOARDING_PAY_ATTENTION_NOT_LOGGED_IN", "ONBOARDING_PAY_ATTENTION_LOGGED_IN", "ONBOARDING_REMEMBER_THIS_NOT_LOGGED_IN", "ONBOARDING_REMEMBER_THIS_LOGGED_IN", "ONBOARDING_MAGIC_CANVAS_NOT_LOGGED_IN", "ONBOARDING_MAGIC_CANVAS_LOGGED_IN", "ONBOARDING_SEARCH_EDUCATIONAL_NOT_LOGGED_IN", "ERROR_USAGE_COMPLETE", "LOCAL_CMU_MODEL_NOT_DOWNLOADED", "LOCAL_CMU_MODEL_DOWNLOADING", "ERROR_FDA", "ERROR_QUERY_INTERRUPTED", "ERROR_TIMEOUT", "LOCAL_CMU_MODEL_UNSUPPORTED", "NOTIFICATIONS_ON_LOCKSCREEN_NOT_ENABLED", "MOTO_AI_ON_LOCKSCREEN_NOT_ENABLED", "moto_ai_sdk-8.02.0090_release"}, k = 1, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
    @Serializable
    public enum ErrorCode {
        ERROR_NONE(-1),
        ERROR_UNKNOWN(0),
        ERROR_NOT_LOGIN(1),
        ERROR_AUTH_FAILURE(2),
        ERROR_INPUT(3),
        ERROR_CONTENT_SAFETY(4),
        ERROR_INPUT_SMALL(5),
        ERROR_INTERNET(6),
        ERROR_LANG_SUPPORT(7),
        ERROR_LIMIT(8),
        ERROR_NO_NEW_NOTIFICATIONS(9),
        ERROR_NOT_AVAILABLE(10),
        UPDATE_AVAILABLE_UXCORE(11),
        UPDATE_AVAILABLE_AICORE(12),
        NOTIFICATION_PERMISSION_DENIED(13),
        AI_SEARCH_DISABLED(14),
        JOURNAL_NOT_AVAILABLE(15),
        JOURNAL_DISABLED(16),
        MOTO_AI_PERMISSION_DISABLED(17),
        ERROR_VOICE_INPUT(18),
        ONBOARDING_CATCH_ME_UP_NOT_LOGGED_IN(19),
        ONBOARDING_CATCH_ME_UP_LOGGED_IN(20),
        ONBOARDING_PAY_ATTENTION_NOT_LOGGED_IN(21),
        ONBOARDING_PAY_ATTENTION_LOGGED_IN(22),
        ONBOARDING_REMEMBER_THIS_NOT_LOGGED_IN(23),
        ONBOARDING_REMEMBER_THIS_LOGGED_IN(24),
        ONBOARDING_MAGIC_CANVAS_NOT_LOGGED_IN(25),
        ONBOARDING_MAGIC_CANVAS_LOGGED_IN(26),
        ONBOARDING_SEARCH_EDUCATIONAL_NOT_LOGGED_IN(27),
        ERROR_USAGE_COMPLETE(28),
        LOCAL_CMU_MODEL_NOT_DOWNLOADED(29),
        LOCAL_CMU_MODEL_DOWNLOADING(30),
        ERROR_FDA(31),
        ERROR_QUERY_INTERRUPTED(32),
        ERROR_TIMEOUT(33),
        LOCAL_CMU_MODEL_UNSUPPORTED(34),
        NOTIFICATIONS_ON_LOCKSCREEN_NOT_ENABLED(35),
        MOTO_AI_ON_LOCKSCREEN_NOT_ENABLED(36);

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.a(values());
        private final int code;

        ErrorCode(int i) {
            this.code = i;
        }

        @NotNull
        public static EnumEntries<ErrorCode> getEntries() {
            return $ENTRIES;
        }

        public final int getCode() {
            return this.code;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
    public /* synthetic */ class WhenMappings {
        static {
            int[] iArr = new int[URIType.values().length];
            try {
                iArr[URIType.AUDIO.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[URIType.IMAGE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    static {
        ErrorCode errorCode = ErrorCode.ERROR_NOT_LOGIN;
        MotoAIErrorMessage motoAIErrorMessage = MotoAIErrorMessage.MOTO_AI_NOT_SETUP;
        Pair pair = new Pair(errorCode, motoAIErrorMessage);
        ErrorCode errorCode2 = ErrorCode.ONBOARDING_CATCH_ME_UP_NOT_LOGGED_IN;
        Pair pair2 = new Pair(errorCode2, motoAIErrorMessage);
        Pair pair3 = new Pair(ErrorCode.UPDATE_AVAILABLE_UXCORE, motoAIErrorMessage);
        ErrorCode errorCode3 = ErrorCode.UPDATE_AVAILABLE_AICORE;
        Map mapG = MapsKt.g(pair, pair2, pair3, new Pair(errorCode3, motoAIErrorMessage), new Pair(errorCode2, motoAIErrorMessage), new Pair(ErrorCode.ONBOARDING_CATCH_ME_UP_LOGGED_IN, motoAIErrorMessage), new Pair(errorCode, motoAIErrorMessage), new Pair(errorCode3, motoAIErrorMessage), new Pair(ErrorCode.MOTO_AI_PERMISSION_DISABLED, motoAIErrorMessage), new Pair(ErrorCode.ERROR_TIMEOUT, MotoAIErrorMessage.MOTO_AI_ERROR_TRY_AGAIN), new Pair(ErrorCode.NOTIFICATION_PERMISSION_DENIED, MotoAIErrorMessage.MOTO_AI_NOTIFICATION_PERMISSION_DENIED), new Pair(ErrorCode.ERROR_INTERNET, MotoAIErrorMessage.MOTO_AI_NO_INTERNET), new Pair(ErrorCode.ERROR_NO_NEW_NOTIFICATIONS, MotoAIErrorMessage.ERROR_NO_NEW_NOTIFICATIONS), new Pair(ErrorCode.MOTO_AI_ON_LOCKSCREEN_NOT_ENABLED, MotoAIErrorMessage.MOTO_AI_ON_LOCK_SCREEN_NOT_ENABLED));
        b = mapG;
        Set<Map.Entry> setEntrySet = mapG.entrySet();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : setEntrySet) {
            MotoAIErrorMessage motoAIErrorMessage2 = (MotoAIErrorMessage) entry.getValue();
            Object arrayList = linkedHashMap.get(motoAIErrorMessage2);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(motoAIErrorMessage2, arrayList);
            }
            ((List) arrayList).add((ErrorCode) entry.getKey());
        }
    }

    public static String a(Context context, String str) {
        boolean z;
        String str2 = "";
        try {
            PackageInfo packageInfoB = b(context, str);
            if (packageInfoB == null) {
                Log.e("AI_S_U", "PackageInfo is null for ".concat(str));
                return "";
            }
            SigningInfo signingInfo = packageInfoB.signingInfo;
            if (signingInfo == null) {
                Log.e("AI_S_U", "SigningInfo is null for " + str + " on Android P+");
                return "";
            }
            Signature[] apkContentsSigners = signingInfo.hasMultipleSigners() ? signingInfo.getApkContentsSigners() : signingInfo.getSigningCertificateHistory();
            if (apkContentsSigners != null && apkContentsSigners.length != 0) {
                int length = apkContentsSigners.length;
                int i = 0;
                while (i < length) {
                    byte[] byteArray = apkContentsSigners[i].toByteArray();
                    byteArray.getClass();
                    String strC = c(byteArray);
                    if (strC != null) {
                        z = true;
                    } else {
                        strC = str2;
                        z = false;
                    }
                    if (z) {
                        return strC;
                    }
                    i++;
                    str2 = strC;
                }
                return str2;
            }
            Log.e("AI_S_U", "No signatures found for ".concat(str));
            return "";
        } catch (PackageManager.NameNotFoundException unused) {
            Log.e("AI_S_U", "Error to get the app signature - package not found: ".concat(str));
            return "";
        } catch (Exception e) {
            StringBuilder sbS = l.s("Unexpected error while getting app signature for ", str, ": ");
            sbS.append(e.getMessage());
            Log.e("AI_S_U", sbS.toString(), e);
            return "";
        }
    }

    public static PackageInfo b(Context context, String str) {
        try {
            return context.getPackageManager().getPackageInfo(str, 134217728);
        } catch (PackageManager.NameNotFoundException e) {
            StringBuilder sbS = l.s("PackageManager.NameNotFoundException for ", str, ": ");
            sbS.append(e.getMessage());
            Log.e("AI_S_U", sbS.toString());
            return null;
        }
    }

    public static String c(byte[] bArr) throws NoSuchAlgorithmException {
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        messageDigest.update(bArr);
        byte[] bArrDigest = messageDigest.digest();
        bArrDigest.getClass();
        if (bArrDigest.length == 0) {
            return null;
        }
        return ArraysKt.J(bArrDigest, "", MotoAISDKUtil$toHexString$1.g, 30);
    }
}
