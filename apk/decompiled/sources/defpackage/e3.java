package defpackage;

import android.util.Log;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.SkippableUpdater;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.ui.input.key.Key_androidKt;
import androidx.core.os.CancellationSignal;
import androidx.fragment.app.Fragment;
import com.motorola.motobuds.DeviceClientImpl;
import com.motorola.motobuds.common.MotoBudsPreferencesManager;
import com.motorola.motobuds.viewmodel.BudsDetailedInfoViewModel;
import java.util.ArrayList;
import kotlin.jvm.functions.Function2;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.internal.JsonExceptionsKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public abstract /* synthetic */ class e3 implements CancellationSignal.OnCancelListener {
    public static void A(String str, String str2, boolean z) {
        Log.d(str2, str + z);
    }

    public static void B(StringBuilder sb, String str, String str2, int i, String str3) {
        sb.append(str);
        sb.append(str2);
        sb.append(i);
        sb.append(str3);
    }

    public static void C(StringBuilder sb, boolean z, String str, boolean z2, String str2) {
        sb.append(z);
        sb.append(str);
        sb.append(z2);
        sb.append(str2);
    }

    public static float a(float f, float f2, float f3, float f4) {
        return ((f - f2) * f3) + f4;
    }

    public static int b(float f, int i, int i2) {
        return (Float.hashCode(f) + i) * i2;
    }

    public static int c(BudsDetailedInfoViewModel budsDetailedInfoViewModel, DeviceClientImpl deviceClientImpl, int i, int i2) {
        String address = budsDetailedInfoViewModel.B().getAddress();
        address.getClass();
        return deviceClientImpl.D(address, i, i2).intValue();
    }

    public static Object d(ArrayList arrayList, int i) {
        return arrayList.get(arrayList.size() - i);
    }

    public static String e(int i, int i2, String str, String str2) {
        return str + i + str2 + i2;
    }

    public static String f(long j, String str) {
        return str + j;
    }

    public static String g(BudsDetailedInfoViewModel budsDetailedInfoViewModel) {
        String address = budsDetailedInfoViewModel.B().getAddress();
        address.getClass();
        return address;
    }

    public static String h(Object obj, String str) {
        return str + obj;
    }

    public static String i(String str, int i, char c) {
        return str + i + c;
    }

    public static String j(String str, int i, String str2) {
        return str + i + str2;
    }

    public static String k(String str, Fragment fragment, String str2) {
        return str + fragment + str2;
    }

    public static String l(String str, String str2, String str3) {
        return str + str2 + str3;
    }

    public static String m(String str, String str2, String str3, String str4, String str5) {
        return str + str2 + str3 + str4 + str5;
    }

    public static String n(JsonElement jsonElement, int i) {
        return JsonExceptionsKt.e(jsonElement.toString(), i).toString();
    }

    public static StringBuilder o(String str) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        return sb;
    }

    public static StringBuilder p(String str, int i, String str2) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(i);
        sb.append(str2);
        return sb;
    }

    public static StringBuilder q(String str, int i, String str2, String str3, String str4) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(str2);
        sb.append(str3);
        sb.append(i);
        sb.append(str4);
        return sb;
    }

    public static void r(int i, int i2, int i3, int i4, int i5) {
        Key_androidKt.a(i);
        Key_androidKt.a(i2);
        Key_androidKt.a(i3);
        Key_androidKt.a(i4);
        Key_androidKt.a(i5);
    }

    public static void s(int i, int i2, String str, String str2, String str3) {
        Log.d(str3, str + i + str2 + i2);
    }

    public static void t(int i, Composer composer, int i2, Function2 function2) {
        composer.C(Integer.valueOf(i));
        composer.u(Integer.valueOf(i2), function2);
    }

    public static void u(int i, Function2 function2, ComposerImpl composerImpl, boolean z, boolean z2) {
        function2.invoke(composerImpl, Integer.valueOf(i));
        composerImpl.T(z);
        composerImpl.T(z2);
    }

    public static void v(Composer composer) {
        composer.G();
        composer.H();
        composer.G();
        composer.G();
    }

    public static void w(Composer composer, ComposableLambdaImpl composableLambdaImpl, Composer composer2, Integer num, int i) {
        composableLambdaImpl.g(new SkippableUpdater(composer), composer2, num);
        composer.e(i);
    }

    public static void x(MotoBudsPreferencesManager motoBudsPreferencesManager, String str, boolean z) {
        motoBudsPreferencesManager.f().edit().putBoolean(str, z).apply();
    }

    public static void y(String str, int i, String str2) {
        Log.d(str2, str + i);
    }

    public static void z(String str, String str2, String str3) {
        Log.d(str3, str + str2);
    }

    public abstract void D();
}
