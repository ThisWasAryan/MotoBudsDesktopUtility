package com.motorola.motobuds.moto.ai;

import android.content.Context;
import android.util.Log;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import com.google.gson.Gson;
import com.motorola.motobuds.common.Logger;
import com.motorola.motobuds.common.MotoBudsPreferencesManager;
import com.motorola.motobuds.common.Utils;
import com.motorola.uxcore.sdk.IMotoAiCallback;
import com.motorola.uxcore.sdk.IUxCoreService;
import com.motorola.uxcore.sdk.MotoAiManager;
import com.motorola.uxcore.sdk.MotoAiServiceClient;
import com.motorola.uxcore.sdk.model.ClientResultType;
import com.motorola.uxcore.sdk.model.JsonConstants;
import com.motorola.uxcore.sdk.model.MotoAIErrorMessage;
import com.motorola.uxcore.sdk.model.MotoAIMessage;
import com.motorola.uxcore.sdk.model.QueryRequest;
import com.motorola.uxcore.sdk.model.ResultResponse;
import com.motorola.uxcore.sdk.result.CommandResult;
import com.motorola.uxcore.sdk.result.DisplayResult;
import com.motorola.uxcore.sdk.result.Result;
import com.motorola.uxcore.sdk.result.StatusResult;
import defpackage.e3;
import defpackage.y5;
import java.util.Collection;
import java.util.Set;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntProgressionIterator;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/motorola/motobuds/moto/ai/MotoAiSdkManager;", "", "OperationType", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@Singleton
@SourceDebugExtension
public final class MotoAiSdkManager {
    public final Context a;
    public MotoAiManager b;
    public MotoBudsPreferencesManager c;
    public Function1 d;
    public MotoAiPromptStateCallback e;
    public final MotoAiSdkManager$motoAICallback$1 f = new IMotoAiCallback() { // from class: com.motorola.motobuds.moto.ai.MotoAiSdkManager$motoAICallback$1
        @Override // com.motorola.uxcore.sdk.IMotoAiCallback
        public final void a(Pair pair, ClientResultType clientResultType, Result result) {
            ResultResponse resultResponse;
            clientResultType.getClass();
            boolean z = Logger.a;
            Log.i(Logger.Companion.a(), "motoAICallback onResult. jobId: " + pair + ", resultType: " + clientResultType + "  result " + result + "\t operationType : ");
            MotoAiSdkManager motoAiSdkManager = this.a;
            Function1 function1 = motoAiSdkManager.d;
            if (function1 != null) {
                function1.i(Boolean.TRUE);
            }
            if (result instanceof CommandResult) {
                e3.z("onResult. CommandResult: ", ((CommandResult) result).getCommand(), Logger.Companion.a());
                return;
            }
            if (result instanceof DisplayResult) {
                e3.z("onResult. DisplayResult: ", ((DisplayResult) result).getDisplay(), Logger.Companion.a());
                return;
            }
            if (!(result instanceof StatusResult)) {
                y5.d();
                return;
            }
            StatusResult statusResult = (StatusResult) result;
            Log.d(Logger.Companion.a(), "onResult. StatusResult: " + statusResult.getMessage() + " \toperation type : ");
            try {
                resultResponse = (ResultResponse) new Gson().b(ResultResponse.class, ((StatusResult) result).getMessage());
            } catch (Exception e) {
                boolean z2 = Logger.a;
                Log.e(Logger.Companion.a(), "Error parsing result.message to ResultResponse", e);
                resultResponse = null;
            }
            boolean z3 = Logger.a;
            Log.d(Logger.Companion.a(), "onResult. resultResponse: " + resultResponse);
            String resultStatus = resultResponse != null ? resultResponse.getResultStatus() : null;
            boolean zM = false;
            if (Intrinsics.a(resultStatus, MotoAIMessage.MOTO_AI_FEATURE_LIST.getMessage())) {
                try {
                    Object objOpt = new JSONObject(statusResult.getMessage()).opt("result");
                    if (objOpt != null) {
                        if (objOpt instanceof String) {
                            MotoAiUtils.MotoAiFeature[] motoAiFeatureArr = MotoAiUtils.MotoAiFeature.f;
                            zM = StringsKt.m((CharSequence) objOpt, "REQUEST_MOTO_AI_PROMPT", false);
                        } else if (objOpt instanceof JSONArray) {
                            Iterable iterableI = RangesKt.i(0, ((JSONArray) objOpt).length());
                            if (!(iterableI instanceof Collection) || !((Collection) iterableI).isEmpty()) {
                                IntProgressionIterator it = iterableI.iterator();
                                while (it.h) {
                                    String string = ((JSONArray) objOpt).getString(it.nextInt());
                                    MotoAiUtils.MotoAiFeature[] motoAiFeatureArr2 = MotoAiUtils.MotoAiFeature.f;
                                    if (Intrinsics.a(string, "REQUEST_MOTO_AI_PROMPT")) {
                                        zM = true;
                                        break;
                                    }
                                }
                            }
                        }
                    }
                } catch (Exception unused) {
                }
                boolean z4 = Logger.a;
                Log.i(Logger.Companion.a(), "isMotoAISupported: " + zM);
                MotoBudsPreferencesManager motoBudsPreferencesManager = motoAiSdkManager.c;
                if (motoBudsPreferencesManager == null) {
                    Intrinsics.f("mMotoBudsPreferencesManager");
                    throw null;
                }
                e3.x(motoBudsPreferencesManager, "is_moto_ai_registered_on_device", true);
                if (zM) {
                    MotoBudsPreferencesManager motoBudsPreferencesManager2 = motoAiSdkManager.c;
                    if (motoBudsPreferencesManager2 != null) {
                        motoBudsPreferencesManager2.k(true);
                        return;
                    } else {
                        Intrinsics.f("mMotoBudsPreferencesManager");
                        throw null;
                    }
                }
                return;
            }
            if (Intrinsics.a(resultStatus, MotoAIErrorMessage.MOTO_AI_NOT_SETUP.getMessage()) || Intrinsics.a(resultStatus, MotoAIErrorMessage.MOTO_AI_NO_INTERNET.getMessage()) || Intrinsics.a(resultStatus, MotoAIErrorMessage.MOTO_AI_ERROR_TRY_AGAIN.getMessage())) {
                Log.d(Logger.Companion.a(), "Moto AI not setup/error try again");
                return;
            }
            if (Intrinsics.a(resultStatus, MotoAIErrorMessage.MOTO_AI_NOT_SUPPORTED.getMessage())) {
                Log.d(Logger.Companion.a(), "Moto AI not supported");
                MotoBudsPreferencesManager motoBudsPreferencesManager3 = motoAiSdkManager.c;
                if (motoBudsPreferencesManager3 != null) {
                    motoBudsPreferencesManager3.k(false);
                    return;
                } else {
                    Intrinsics.f("mMotoBudsPreferencesManager");
                    throw null;
                }
            }
            if (Intrinsics.a(resultStatus, MotoAIErrorMessage.MOTO_AI_INVALID_QUERY.getMessage())) {
                Log.d(Logger.Companion.a(), "Moto AI invalid query");
                return;
            }
            if (Intrinsics.a(resultStatus, MotoAIMessage.MOTO_AI_RESULT_STATUS.getMessage())) {
                Log.d(Logger.Companion.a(), "Moto AI result status : " + statusResult.getMessage() + " \tresult : " + result);
                return;
            }
            if (!Intrinsics.a(resultStatus, MotoAIMessage.MOTO_AI_PROMPT_STATUS.getMessage())) {
                Log.d(Logger.Companion.a(), "Result is of other type");
                return;
            }
            try {
                JSONArray jSONArray = new JSONObject(new JSONObject(statusResult.getMessage()).getString("result")).getJSONArray(JsonConstants.KEY_RESPONSE);
                Iterable iterableI2 = RangesKt.i(0, jSONArray.length());
                if (!(iterableI2 instanceof Collection) || !((Collection) iterableI2).isEmpty()) {
                    IntProgressionIterator it2 = iterableI2.iterator();
                    while (it2.h) {
                        String strOptString = jSONArray.getJSONObject(it2.nextInt()).optString(JsonConstants.KEY_PROMPT_EVENT);
                        MotoAiUtils.MotoAiFeature[] motoAiFeatureArr3 = MotoAiUtils.MotoAiFeature.f;
                        if (Intrinsics.a(strOptString, "PROMPT_DISMISS")) {
                            zM = true;
                            break;
                        }
                    }
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            boolean z5 = Logger.a;
            Log.d(Logger.Companion.a(), "Moto AI prompt status : isPromptDismissed : " + zM + "\t promptStateListener : " + motoAiSdkManager.e);
            MotoAiPromptStateCallback motoAiPromptStateCallback = motoAiSdkManager.e;
            if (motoAiPromptStateCallback != null) {
                motoAiPromptStateCallback.a(zM);
            }
        }
    };

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/motobuds/moto/ai/MotoAiSdkManager$OperationType;", "", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class OperationType {
        public static final /* synthetic */ OperationType[] f;
        public static final /* synthetic */ EnumEntries g;

        /* JADX INFO: Fake field, exist only in values array */
        OperationType EF5;

        static {
            OperationType[] operationTypeArr = {new OperationType("REGISTER", 0), new OperationType("QUERY", 1)};
            f = operationTypeArr;
            g = EnumEntriesKt.a(operationTypeArr);
        }

        public static OperationType valueOf(String str) {
            return (OperationType) Enum.valueOf(OperationType.class, str);
        }

        public static OperationType[] values() {
            return (OperationType[]) f.clone();
        }
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [com.motorola.motobuds.moto.ai.MotoAiSdkManager$motoAICallback$1] */
    public MotoAiSdkManager(Context context) {
        this.a = context;
    }

    public final void a() {
        synchronized (this) {
            try {
                if (this.b == null) {
                    boolean z = Logger.a;
                    Log.d(Logger.Companion.a(), "Initializing MotoAiManager");
                    this.b = new MotoAiManager(this.a);
                } else {
                    boolean z2 = Logger.a;
                    Log.d(Logger.Companion.a(), "MotoAiManager is already initialized");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b(String str, Function1 function1) {
        Set set = Utils.a;
        if (Utils.w()) {
            boolean z = Logger.a;
            Log.d(Logger.Companion.a(), "Moto Ai Not supported on PRC flavor");
            return;
        }
        try {
            this.d = function1;
            if (this.b == null) {
                a();
            }
            QueryRequest queryRequestA = str != null ? MotoAiUtils.a(str) : MotoAiUtils.a(null);
            boolean z2 = Logger.a;
            Log.d(Logger.Companion.a(), "sendQueryToMotoAI. queryRequest: " + queryRequestA);
            MotoAiManager motoAiManager = this.b;
            if (motoAiManager != null) {
                motoAiManager.b(queryRequestA, this.f);
            }
        } catch (Exception e) {
            boolean z3 = Logger.a;
            String strA = Logger.Companion.a();
            e.printStackTrace();
            Log.d(strA, "exception in sendQueryToMotoAI : " + Unit.a);
        }
    }

    public final void c() {
        boolean z = Logger.a;
        Log.d(Logger.Companion.a(), "In unregisterMotoAi() ");
        Set set = Utils.a;
        if (Utils.w()) {
            Log.d(Logger.Companion.a(), "Moto Ai Not supported on PRC flavor");
            return;
        }
        try {
            this.d = null;
            this.e = null;
            MotoAiManager motoAiManager = this.b;
            if (motoAiManager != null) {
                Log.d("AI_M_M", "unBindToMotoAI");
                if (motoAiManager.g) {
                    motoAiManager.g = false;
                    IUxCoreService iUxCoreService = motoAiManager.b;
                    if (iUxCoreService == null || !iUxCoreService.H1(motoAiManager.a.getPackageName())) {
                        return;
                    }
                    MotoAiServiceClient motoAiServiceClient = motoAiManager.f;
                    if (motoAiServiceClient != null) {
                        motoAiServiceClient.b();
                    } else {
                        Intrinsics.f("mMotoAiServiceClient");
                        throw null;
                    }
                }
            }
        } catch (Exception e) {
            boolean z2 = Logger.a;
            String strA = Logger.Companion.a();
            e.printStackTrace();
            Log.d(strA, "exception in unregisterMotoAi : " + Unit.a);
        }
    }
}
