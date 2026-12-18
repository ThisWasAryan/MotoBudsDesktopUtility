package com.motorola.uxcore.sdk;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.net.Uri;
import android.os.Build;
import android.util.Log;
import androidx.compose.foundation.layout.WindowInsetsSides;
import com.google.gson.Gson;
import com.motorola.uxcore.sdk.actions.Actions;
import com.motorola.uxcore.sdk.model.ClientResultType;
import com.motorola.uxcore.sdk.model.JsonConstants;
import com.motorola.uxcore.sdk.model.MotoAIErrorMessage;
import com.motorola.uxcore.sdk.model.QueryRequest;
import com.motorola.uxcore.sdk.model.ResultResponse;
import com.motorola.uxcore.sdk.result.StatusResult;
import defpackage.e3;
import defpackage.l;
import java.util.UUID;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Singleton
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/motorola/uxcore/sdk/MotoAiManager;", "Lcom/motorola/uxcore/sdk/IMotoAiManager;", "Companion", "moto_ai_sdk-8.02.0090_release"}, k = 1, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class MotoAiManager implements IMotoAiManager {
    public final Context a;
    public IUxCoreService b;
    public IMotoAiCallback c;
    public String d;
    public Function1 e;
    public MotoAiServiceClient f;
    public boolean g;
    public final MotoAiManager$listener$1 h = new MotoAiManager$listener$1(this);
    public final MotoAiManager$mIUxCoreServiceCallback$1 i = new MotoAiManager$mIUxCoreServiceCallback$1(this);

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/motorola/uxcore/sdk/MotoAiManager$Companion;", "", "", "TAG", "Ljava/lang/String;", "moto_ai_sdk-8.02.0090_release"}, k = 1, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    public MotoAiManager(Context context) {
        this.a = context;
    }

    public final void a(long j, String str) {
        Log.d("AI_M_M", "sendFailureResponse: " + str);
        String str2 = this.d;
        if (str2 == null) {
            Intrinsics.f("mSessionId");
            throw null;
        }
        ResultResponseParcelable resultResponseParcelable = new ResultResponseParcelable(str2, j, "STATUS", str);
        ResultResponse resultResponse = new ResultResponse(resultResponseParcelable.getSessionId(), resultResponseParcelable.getJobId(), resultResponseParcelable.getResultType(), resultResponseParcelable.getResult(), str);
        IMotoAiCallback iMotoAiCallback = this.c;
        if (iMotoAiCallback == null) {
            Intrinsics.f("mIMotoAiCallback");
            throw null;
        }
        String str3 = this.d;
        if (str3 == null) {
            Intrinsics.f("mSessionId");
            throw null;
        }
        Pair pair = new Pair(str3, Long.valueOf(j));
        ClientResultType clientResultType = ClientResultType.STATUS;
        String strG = new Gson().g(resultResponse);
        strG.getClass();
        iMotoAiCallback.a(pair, clientResultType, new StatusResult(strG));
    }

    public final void b(QueryRequest queryRequest, IMotoAiCallback iMotoAiCallback) throws JSONException, PackageManager.NameNotFoundException {
        ServiceInfo serviceInfo;
        this.c = iMotoAiCallback;
        String sessionId = queryRequest.getSessionId();
        if (sessionId == null) {
            sessionId = UUID.randomUUID().toString();
            queryRequest.setSessionId(sessionId);
        }
        this.d = sessionId;
        Log.d("AI_M_M", "isBound : " + this.g);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (this.g) {
            String str = this.d;
            if (str == null) {
                Intrinsics.f("mSessionId");
                throw null;
            }
            c(str, jCurrentTimeMillis, queryRequest);
        } else {
            MotoAiManager$sendQueryToMotoAI$1 motoAiManager$sendQueryToMotoAI$1 = new MotoAiManager$sendQueryToMotoAI$1(this, jCurrentTimeMillis, queryRequest);
            Log.d("AI_M_M", "bindToService");
            this.e = motoAiManager$sendQueryToMotoAI$1;
            Context context = this.a;
            this.f = new MotoAiServiceClient(context);
            Actions actions = Actions.MOTO_AI_SERVICE;
            Intent intent = new Intent(actions.getIntent());
            intent.setPackage(actions.getPackageName());
            boolean zBindService = false;
            ResolveInfo resolveInfoResolveService = context.getPackageManager().resolveService(intent, 0);
            boolean z = (resolveInfoResolveService == null || (serviceInfo = resolveInfoResolveService.serviceInfo) == null || !serviceInfo.isEnabled()) ? false : true;
            e3.A("isServiceAvailable: ", "AI_M_M", z);
            if (z) {
                MotoAiServiceClient motoAiServiceClient = this.f;
                if (motoAiServiceClient == null) {
                    Intrinsics.f("mMotoAiServiceClient");
                    throw null;
                }
                motoAiServiceClient.c = this.h;
                motoAiServiceClient.d = jCurrentTimeMillis;
                Context context2 = motoAiServiceClient.a;
                Actions actions2 = Actions.MOTO_KNOWN_SIGNER_SERVICE;
                Intent intent2 = new Intent(actions2.getIntent());
                intent2.setPackage(actions2.getPackageName());
                if (MotoAiServiceClient.a(context2, intent2, actions2) != 0) {
                    intent2 = new Intent(actions.getIntent());
                    intent2.setPackage(actions.getPackageName());
                    if (MotoAiServiceClient.a(context2, intent2, actions) != 0) {
                        intent2 = null;
                    }
                }
                StringBuilder sb = new StringBuilder("Identified intent action: ");
                sb.append(intent2 != null ? intent2.getAction() : null);
                Log.i("AI_M_SC", sb.toString());
                if (intent2 != null) {
                    zBindService = context2.bindService(intent2, motoAiServiceClient.b, Build.VERSION.SDK_INT >= 34 ? 513 : 1);
                }
                motoAiServiceClient.g = zBindService;
                if (zBindService) {
                    BuildersKt.c(motoAiServiceClient.e, null, null, new MotoAiServiceClient$bindMotoAiService$1(motoAiServiceClient, null), 3);
                } else {
                    MotoAiManager$listener$1 motoAiManager$listener$1 = motoAiServiceClient.c;
                    if (motoAiManager$listener$1 != null) {
                        motoAiManager$listener$1.a(motoAiServiceClient.d, MotoAIErrorMessage.MOTO_AI_NOT_SUPPORTED.getMessage());
                    }
                }
            } else {
                a(jCurrentTimeMillis, MotoAIErrorMessage.MOTO_AI_NOT_SUPPORTED.getMessage());
            }
        }
        if (this.d != null) {
            return;
        }
        Intrinsics.f("mSessionId");
        throw null;
    }

    public final void c(String str, long j, QueryRequest queryRequest) throws JSONException, PackageManager.NameNotFoundException {
        String strG = new Gson().g(queryRequest);
        JSONObject jSONObject = new JSONObject(queryRequest.getUserQuery()).getJSONArray(JsonConstants.KEY_REQUEST).getJSONObject(0);
        jSONObject.getClass();
        String string = jSONObject.has(JsonConstants.KEY_ADDITIONAL_INPUT) ? jSONObject.getString(JsonConstants.KEY_ADDITIONAL_INPUT) : null;
        Context context = this.a;
        if (string != null) {
            Uri uri = Uri.parse(string);
            StringBuilder sbS = l.s("URI as string: ", string, ", Authority: ");
            sbS.append(uri.getAuthority());
            Log.d("AI_M_M", sbS.toString());
            String[] strArr = MotoAISDKUtil.a;
            for (int i = 0; i < 3; i++) {
                String str2 = strArr[i];
                ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(str2, 0);
                applicationInfo.getClass();
                int i2 = applicationInfo.flags;
                boolean z = (i2 & 1) != 0;
                boolean z2 = (i2 & 128) != 0;
                if (z || z2) {
                    context.grantUriPermission(str2, uri, 65);
                }
            }
        }
        Log.d("AI_M_M", "performAction: " + strG);
        QueryRequestParcelable queryRequestParcelable = new QueryRequestParcelable(queryRequest.getClientType(), queryRequest.getCapability(), j, str, context.getPackageName(), strG);
        IUxCoreService iUxCoreService = this.b;
        iUxCoreService.getClass();
        iUxCoreService.z(queryRequestParcelable);
    }
}
