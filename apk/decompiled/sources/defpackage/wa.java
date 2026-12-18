package defpackage;

import android.content.Context;
import androidx.compose.ui.graphics.Color;
import com.google.android.appfunctions.schema.internal.dependencies.zzac;
import com.motorola.metrics.common.FileLogger;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.HashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class wa {
    public static int a(int i, int i2, int i3) {
        return zzac.b(i) + i2 + i3;
    }

    public static int b(int i, int i2, int i3, int i4) {
        return zzac.b(i) + i2 + i3 + i4;
    }

    public static String c(char c, String str, String str2) {
        return str + str2 + c;
    }

    public static String d(int i, int i2, String str, String str2, String str3) {
        return str + i + str2 + i2 + str3;
    }

    public static String e(int i, String str) {
        return str + i;
    }

    public static String f(long j, String str, String str2) {
        return str + j + str2;
    }

    public static String g(StringBuilder sb, int i, String str) {
        sb.append(i);
        sb.append(str);
        return sb.toString();
    }

    public static StringBuilder h(int i, int i2, String str, String str2, String str3) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(i);
        sb.append(str2);
        sb.append(i2);
        sb.append(str3);
        return sb;
    }

    public static StringBuilder i(long j, String str, String str2) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(j);
        sb.append(str2);
        return sb;
    }

    public static void j(int i, HashMap map, String str, int i2, String str2) {
        map.put(str, Integer.valueOf(i));
        map.put(str2, Integer.valueOf(i2));
    }

    public static void k(long j, String str, StringBuilder sb) {
        sb.append((Object) Color.i(j));
        sb.append(str);
    }

    public static void l(Context context, String str, String str2, String str3) {
        FileLogger.b(context, str + str2 + str3);
    }

    public static /* synthetic */ void m(AutoCloseable autoCloseable) throws Exception {
        boolean zIsTerminated;
        if (autoCloseable instanceof AutoCloseable) {
            autoCloseable.close();
            return;
        }
        if (!(autoCloseable instanceof ExecutorService)) {
            yb.g();
            return;
        }
        ExecutorService executorService = (ExecutorService) autoCloseable;
        if (executorService == ForkJoinPool.commonPool() || (zIsTerminated = executorService.isTerminated())) {
            return;
        }
        executorService.shutdown();
        boolean z = false;
        while (!zIsTerminated) {
            try {
                zIsTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
            } catch (InterruptedException unused) {
                if (!z) {
                    executorService.shutdownNow();
                    z = true;
                }
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
    }

    public static void n(StringBuilder sb, int i, String str, int i2, String str2) {
        sb.append(i);
        sb.append(str);
        sb.append(i2);
        sb.append(str2);
    }

    public static void o(StringBuilder sb, String str, String str2, String str3, String str4) {
        sb.append(str);
        sb.append(str2);
        sb.append(str3);
        sb.append(str4);
    }

    public static boolean p(Class cls, Method method, Class cls2) {
        cls.getClass();
        return method.getReturnType().equals(cls2);
    }

    public static boolean q(Method method) {
        method.getClass();
        return Modifier.isPublic(method.getModifiers());
    }
}
