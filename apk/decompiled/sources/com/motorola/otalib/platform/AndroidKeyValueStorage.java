package com.motorola.otalib.platform;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/otalib/platform/AndroidKeyValueStorage;", "Lcom/motorola/otalib/platform/IKeyValueStorage;", "shared-1.03.035_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
public final class AndroidKeyValueStorage implements IKeyValueStorage {
    public final SharedPreferences a;

    public AndroidKeyValueStorage(Context context) {
        this.a = context.getSharedPreferences("otalib_prefs", 0);
    }

    @Override // com.motorola.otalib.platform.IKeyValueStorage
    public final void a(String str, String str2) {
        str.getClass();
        str2.getClass();
        this.a.edit().putString(str, str2).apply();
    }

    @Override // com.motorola.otalib.platform.IKeyValueStorage
    public final String b(String str) {
        String string;
        SharedPreferences sharedPreferences = this.a;
        str.getClass();
        try {
            String string2 = sharedPreferences.getString(str, "");
            return string2 == null ? "" : string2;
        } catch (ClassCastException unused) {
            Object obj = sharedPreferences.getAll().get(str);
            return (obj == null || (string = obj.toString()) == null) ? "" : string;
        }
    }

    public final boolean c(String str) {
        Boolean bool;
        SharedPreferences sharedPreferences = this.a;
        try {
            return sharedPreferences.getBoolean(str, false);
        } catch (ClassCastException unused) {
            Object obj = sharedPreferences.getAll().get(str);
            if (obj instanceof Boolean) {
                return ((Boolean) obj).booleanValue();
            }
            if (!(obj instanceof String)) {
                return false;
            }
            String str2 = (String) obj;
            if (str2.equals("true")) {
                bool = Boolean.TRUE;
            } else {
                bool = str2.equals("false") ? Boolean.FALSE : null;
            }
            if (bool != null) {
                return bool.booleanValue();
            }
            return false;
        }
    }

    public final int d(String str) {
        Integer numD0;
        SharedPreferences sharedPreferences = this.a;
        str.getClass();
        int iIntValue = 0;
        try {
            return sharedPreferences.getInt(str, 0);
        } catch (ClassCastException unused) {
            Object obj = sharedPreferences.getAll().get(str);
            if (obj instanceof Number) {
                iIntValue = ((Number) obj).intValue();
            } else if ((obj instanceof String) && (numD0 = StringsKt.d0((String) obj)) != null) {
                iIntValue = numD0.intValue();
            }
            try {
                sharedPreferences.edit().putInt(str, iIntValue).apply();
            } catch (Exception unused2) {
            }
            return iIntValue;
        }
    }

    public final long e() {
        Long lE0;
        SharedPreferences sharedPreferences = this.a;
        long jLongValue = 0;
        try {
            return sharedPreferences.getLong("otalib.service.update.provisionTime", 0L);
        } catch (ClassCastException unused) {
            Object obj = sharedPreferences.getAll().get("otalib.service.update.provisionTime");
            if (obj instanceof Number) {
                jLongValue = ((Number) obj).longValue();
            } else if ((obj instanceof String) && (lE0 = StringsKt.e0((String) obj)) != null) {
                jLongValue = lE0.longValue();
            }
            try {
                sharedPreferences.edit().putLong("otalib.service.update.provisionTime", jLongValue).apply();
            } catch (Exception unused2) {
            }
            return jLongValue;
        }
    }

    public final void f(int i, String str) {
        str.getClass();
        this.a.edit().putInt(str, i).apply();
    }

    public final void g(long j) {
        this.a.edit().putLong("otalib.service.update.provisionTime", j).apply();
    }

    @Override // com.motorola.otalib.platform.IKeyValueStorage
    public final void remove(String str) {
        str.getClass();
        this.a.edit().remove(str).apply();
    }
}
