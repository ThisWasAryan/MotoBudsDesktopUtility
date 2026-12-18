package com.motorola.metrics.common;

import android.content.Context;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.provider.Settings;
import android.util.Base64;
import android.util.Log;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.work.WorkInfo;
import androidx.work.impl.WorkManagerImpl;
import androidx.work.impl.utils.StatusRunnable;
import com.motorola.metrics.data.ActivationDataSource;
import com.motorola.metrics.data.MetricsDataSource;
import com.motorola.metrics.data.OptinDataSource;
import com.motorola.metrics.data.RegistrationDataSource;
import com.motorola.metrics.data.SettingsDataSource;
import com.motorola.metrics.livedata.LiveDataRepo;
import com.motorola.metrics.repository.MetricsRepository;
import defpackage.wa;
import java.nio.charset.Charset;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.JobImpl;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.internal.ContextScope;
import kotlinx.coroutines.scheduling.DefaultIoScheduler;
import kotlinx.coroutines.scheduling.DefaultScheduler;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/metrics/common/Utils;", "", "motometricssdk-v01.00.00.41_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class Utils {
    public static String a;

    public static String a(Context context, String str) {
        str.getClass();
        context.getClass();
        try {
            Charset charsetForName = Charset.forName("UTF-8");
            charsetForName.getClass();
            byte[] bytes = "el127rUvMdX7a2HvrtTlmxlbpbQtd8Zc5qVtL0PL5DGE5286kzEccCg2VzsZ4wrB".getBytes(charsetForName);
            bytes.getClass();
            Charset charsetForName2 = Charset.forName("UTF-8");
            charsetForName2.getClass();
            byte[] bytes2 = str.getBytes(charsetForName2);
            bytes2.getClass();
            SecretKeySpec secretKeySpec = new SecretKeySpec(bytes, "HmacSHA256");
            Mac mac = Mac.getInstance("HmacSHA256");
            mac.init(secretKeySpec);
            return "00" + Base64.encodeToString(mac.doFinal(bytes2), 2);
        } catch (Exception e) {
            String str2 = "Error generating HMAC-SHA256: " + e;
            String strA = Logger.a();
            Log.e(strA, str2);
            ContextScope contextScope = FileLogger.a;
            wa.l(context, strA, " ERROR: ", str2);
            return "50c0152c2952082aeaf427885a2f617d67cf6de183a8816c0955ea5b875a216b";
        }
    }

    public static String b(Context context) {
        context.getClass();
        String string = Settings.Secure.getString(context.getContentResolver(), "android_id");
        string.getClass();
        return string;
    }

    public static void c() {
        Build.VERSION.RELEASE.getClass();
    }

    public static String d() {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.ROOT);
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
        String str = simpleDateFormat.format(new Date());
        str.getClass();
        return str;
    }

    public static String e(Context context) {
        context.getClass();
        String str = a;
        if (str != null) {
            return str;
        }
        boolean z = false;
        try {
            try {
                z = context.getPackageManager().getApplicationInfo("com.motorola.ccc.mainplm", 0).enabled;
            } catch (Exception unused) {
                return null;
            }
        } catch (PackageManager.NameNotFoundException unused2) {
        }
        Uri uri = Uri.parse(z ? "content://com.motorola.ccc.plm.misc/settings" : "content://com.motorola.ccc.devicemanagement.misc/settings");
        uri.getClass();
        String strJ = j(context, uri, new String[]{"blur.service.mmapi.cred.deviceID"});
        a = strJ;
        return strJ;
    }

    public static String f() {
        try {
            return Build.SKU;
        } catch (Exception e) {
            Log.d(Logger.a(), "Exception in retrieving device SKU, Exception " + e.getMessage());
            return null;
        }
    }

    public static MetricsRepository g(Context context) {
        context.getClass();
        MetricsDataSource metricsDataSourceA = MetricsDataSource.b.a(context);
        SettingsDataSource settingsDataSourceA = SettingsDataSource.b.a(context);
        RegistrationDataSource registrationDataSource = RegistrationDataSource.c;
        if (registrationDataSource == null) {
            registrationDataSource = new RegistrationDataSource(context);
            RegistrationDataSource.c = registrationDataSource;
        }
        return MetricsRepository.Companion.b(metricsDataSourceA, settingsDataSourceA, registrationDataSource, OptinDataSource.b.a(context), ActivationDataSource.b.a(context), LiveDataRepo.INSTANCE.getInstance());
    }

    public static void h(Context context) {
        DefaultScheduler defaultScheduler = Dispatchers.a;
        DefaultIoScheduler defaultIoScheduler = DefaultIoScheduler.h;
        JobImpl jobImplA = JobKt.a();
        defaultIoScheduler.getClass();
        BuildersKt.c(CoroutineScopeKt.a(CoroutineContext.Element.DefaultImpls.c(defaultIoScheduler, jobImplA)), null, null, new Utils$logMetricsDbs$1(context, null), 3);
    }

    public static void i(Context context, String str) {
        context.getClass();
        WorkManagerImpl workManagerImplC = WorkManagerImpl.c(context);
        workManagerImplC.getClass();
        List list = (List) StatusRunnable.a(workManagerImplC.c, workManagerImplC.d, str).get();
        if (list.isEmpty()) {
            String strConcat = str.concat(": work list is empty.");
            String strA = Logger.a();
            Log.i(strA, strConcat);
            ContextScope contextScope = FileLogger.a;
            wa.l(context, strA, " INFO: ", strConcat);
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str2 = str + ": workInfo: " + ((WorkInfo) it.next());
            String strA2 = Logger.a();
            Log.i(strA2, str2);
            ContextScope contextScope2 = FileLogger.a;
            wa.l(context, strA2, " INFO: ", str2);
        }
    }

    public static String j(Context context, Uri uri, String[] strArr) {
        try {
            Cursor cursorQuery = context.getContentResolver().query(uri, null, "key = ?", strArr, null);
            while (cursorQuery != null) {
                try {
                    if (!cursorQuery.moveToNext()) {
                        break;
                    }
                    if (Intrinsics.a(cursorQuery.getString(0), "blur.service.mmapi.cred.deviceID")) {
                        String string = cursorQuery.getString(1);
                        cursorQuery.close();
                        return string;
                    }
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        CloseableKt.a(cursorQuery, th);
                        throw th2;
                    }
                }
                Log.d(Logger.a(), "Exception in retrieving motoDeviceID, Exception " + e);
                return null;
            }
            CloseableKt.a(cursorQuery, null);
            return null;
        } catch (Exception e) {
            Log.d(Logger.a(), "Exception in retrieving motoDeviceID, Exception " + e);
            return null;
        }
    }
}
