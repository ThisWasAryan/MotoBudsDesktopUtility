package defpackage;

import android.os.Bundle;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.SkippableUpdater;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.ui.layout.Measurable;
import androidx.sqlite.SQLite;
import androidx.sqlite.SQLiteConnection;
import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.proto.AtProtobuf;
import com.google.firebase.encoders.proto.Protobuf;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import kotlin.KotlinNothingValueException;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class l {
    public static void A(SQLiteConnection sQLiteConnection, SQLiteConnection sQLiteConnection2, String str, SQLiteConnection sQLiteConnection3, String str2) {
        sQLiteConnection.getClass();
        SQLite.a(sQLiteConnection2, str);
        SQLite.a(sQLiteConnection3, str2);
    }

    public static boolean B(String str, String str2, Bundle bundle) {
        bundle.getClass();
        str.getClass();
        return bundle.containsKey(str2);
    }

    public static boolean C(String str, Locale locale, String str2) {
        String lowerCase = str.toLowerCase(locale);
        lowerCase.getClass();
        return str2.equals(lowerCase);
    }

    public static int a(int i, int i2, int i3) {
        return (Integer.hashCode(i) + i2) * i3;
    }

    public static int b(int i, int i2, long j) {
        return (Long.hashCode(j) + i) * i2;
    }

    public static int c(int i, int i2, boolean z) {
        return (Boolean.hashCode(z) + i) * i2;
    }

    public static int d(Measurable measurable, long j, ArrayList arrayList, int i, int i2) {
        arrayList.add(measurable.v(j));
        return i + i2;
    }

    public static int e(String str, int i, int i2) {
        return (str.hashCode() + i) * i2;
    }

    public static int f(List list, int i, int i2) {
        return (list.hashCode() + i) * i2;
    }

    public static FieldDescriptor g(AtProtobuf atProtobuf, FieldDescriptor.Builder builder) {
        Protobuf protobufA = atProtobuf.a();
        if (builder.b == null) {
            builder.b = new HashMap();
        }
        builder.b.put(Protobuf.class, protobufA);
        return new FieldDescriptor(builder.a, builder.b == null ? Collections.EMPTY_MAP : Collections.unmodifiableMap(new HashMap(builder.b)));
    }

    public static Integer h(int i, HashMap map, Integer num, int i2) {
        map.put(num, Integer.valueOf(i));
        return Integer.valueOf(i2);
    }

    public static String i(long j, String str, StringBuilder sb) {
        sb.append(j);
        sb.append(str);
        return sb.toString();
    }

    public static String j(String str, String str2) {
        return str + str2;
    }

    public static String k(String str, String str2, String str3) {
        return str + str2 + str3;
    }

    public static String l(String str, String str2, String str3, String str4) {
        return str + str2 + str3 + str4;
    }

    public static String m(StringBuilder sb, float f, char c) {
        sb.append(f);
        sb.append(c);
        return sb.toString();
    }

    public static String n(StringBuilder sb, int i, char c) {
        sb.append(i);
        sb.append(c);
        return sb.toString();
    }

    public static String o(StringBuilder sb, String str, char c) {
        sb.append(str);
        sb.append(c);
        return sb.toString();
    }

    public static String p(StringBuilder sb, String str, String str2) {
        sb.append(str);
        sb.append(str2);
        return sb.toString();
    }

    public static String q(StringBuilder sb, boolean z, char c) {
        sb.append(z);
        sb.append(c);
        return sb.toString();
    }

    public static StringBuilder r(String str, String str2) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(str2);
        return sb;
    }

    public static StringBuilder s(String str, String str2, String str3) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(str2);
        sb.append(str3);
        return sb;
    }

    public static StringBuilder t(String str, String str2, String str3, String str4, String str5) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(str2);
        sb.append(str3);
        sb.append(str4);
        sb.append(str5);
        return sb;
    }

    public static KotlinNothingValueException u(Object obj) {
        ResultKt.b(obj);
        return new KotlinNothingValueException();
    }

    public static void v(int i, ComposerImpl composerImpl, int i2, Function2 function2) {
        composerImpl.C(Integer.valueOf(i));
        composerImpl.u(Integer.valueOf(i2), function2);
    }

    public static void w(int i, ComposableLambdaImpl composableLambdaImpl, SkippableUpdater skippableUpdater, Composer composer, int i2) {
        composableLambdaImpl.g(skippableUpdater, composer, Integer.valueOf(i));
        composer.e(i2);
    }

    public static void x(int i, ComposableLambdaImpl composableLambdaImpl, SkippableUpdater skippableUpdater, ComposerImpl composerImpl, int i2) {
        composableLambdaImpl.g(skippableUpdater, composerImpl, Integer.valueOf(i));
        composerImpl.e(i2);
    }

    public static void y(ComposerImpl composerImpl, ComposableLambdaImpl composableLambdaImpl, ComposerImpl composerImpl2, Integer num, int i) {
        composableLambdaImpl.g(new SkippableUpdater(composerImpl), composerImpl2, num);
        composerImpl.e(i);
    }

    public static void z(ComposerImpl composerImpl, boolean z, boolean z2, boolean z3, boolean z4) {
        composerImpl.T(z);
        composerImpl.T(z2);
        composerImpl.T(z3);
        composerImpl.T(z4);
    }
}
