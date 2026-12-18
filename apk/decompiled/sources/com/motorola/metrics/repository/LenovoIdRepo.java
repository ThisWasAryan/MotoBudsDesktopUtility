package com.motorola.metrics.repository;

import android.content.Context;
import android.util.Log;
import androidx.compose.foundation.layout.WindowInsetsSides;
import com.lenovo.lsf.lenovoid.LenovoIDApi;
import com.lenovo.lsf.lenovoid.STInfo;
import com.motorola.metrics.common.FileLogger;
import com.motorola.metrics.common.Logger;
import defpackage.l;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.internal.ContextScope;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/metrics/repository/LenovoIdRepo;", "", "motometricssdk-v01.00.00.41_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class LenovoIdRepo {
    public static String a(Context context) {
        if (context == null) {
            Log.e(Logger.a(), "Error in fetching LenovoIdToken, Context is null.");
            return null;
        }
        STInfo stDataInfoEx = LenovoIDApi.getStDataInfoEx(context, "com.motorola.spaces");
        StringBuilder sb = new StringBuilder("LenovoIdToken: (status: ");
        sb.append(stDataInfoEx.isStinfo());
        sb.append(", token: ");
        sb.append(stDataInfoEx.getSt());
        sb.append("errorCode: ");
        String strO = l.o(sb, stDataInfoEx.getErrorCode(), ')');
        String strA = Logger.a();
        Log.d(strA, strO);
        ContextScope contextScope = FileLogger.a;
        FileLogger.b(context, strA + " DEBUG: " + strO);
        FileLogger.b(context, "LenovoIdToken: (status: " + stDataInfoEx.isStinfo() + ", token: " + stDataInfoEx.getSt() + "errorCode: " + stDataInfoEx.getErrorCode() + ')');
        if (stDataInfoEx.isStinfo()) {
            return "Bearer " + stDataInfoEx.getSt();
        }
        String str = "Error in fetching LenovoIdToken, ErrorCode: " + stDataInfoEx.getErrorCode();
        String strA2 = Logger.a();
        Log.e(strA2, str);
        FileLogger.b(context, strA2 + " ERROR: " + str);
        StringBuilder sb2 = new StringBuilder("Error in fetching LenovoIdToken, ErrorCode: ");
        sb2.append(stDataInfoEx.getErrorCode());
        FileLogger.b(context, sb2.toString());
        return null;
    }
}
