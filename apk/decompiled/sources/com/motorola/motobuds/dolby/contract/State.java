package com.motorola.motobuds.dolby.contract;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.util.Log;
import android.util.Pair;
import com.motorola.motobuds.R;
import com.motorola.motobuds.common.Logger;
import com.motorola.motobuds.dolby.DolbyException;
import com.motorola.motobuds.dolby.contract.v6.DsCommon;
import com.motorola.motobuds.dolby.dolbyprovider.v3.DolbyProviderContract;
import defpackage.e3;
import defpackage.j;
import defpackage.wa;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public class State {
    public static final String a;
    public static Integer b;
    public static HashMap c;
    public static int d;
    public static final HashSet e;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static class ProfileInfo {
        public final int a;
        public final String b;

        public ProfileInfo(int i, String str) {
            this.a = i;
            this.b = str;
        }
    }

    static {
        boolean z = Logger.a;
        a = Logger.Companion.a();
        b = -2;
        d = -1;
        HashSet hashSet = new HashSet();
        e = hashSet;
        HashMap map = new HashMap();
        wa.j(R.string.dynamic, map, "dynamic", R.string.music, "music");
        wa.j(R.string.movie, map, "movie", R.string.game, "game");
        wa.j(R.string.voice, map, "voice", R.string.spatial_audio, "spatial");
        map.put("custom", Integer.valueOf(R.string.custom));
        hashSet.add("sofia");
        hashSet.add("sofiap");
        hashSet.add("sofiar");
        hashSet.add("def");
    }

    public static int a(Context context) {
        try {
            return ((Integer) b(context).second).intValue();
        } catch (DolbyException e2) {
            Log.e(a, "unable to get dolby profile", e2);
            return -1;
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x003b A[PHI: r0
  0x003b: PHI (r0v3 boolean) = (r0v1 boolean), (r0v5 boolean) binds: [B:5:0x0017, B:14:0x0034] A[DONT_GENERATE, DONT_INLINE]] */
    public static Pair b(Context context) throws DolbyException {
        int i;
        Uri uri = DolbyProviderContract.DolbyState.a;
        Cursor cursorQuery = context.getContentResolver().query(uri, null, null, null, null);
        boolean z = false;
        if (cursorQuery != null) {
            try {
                if (cursorQuery.getCount() == 1) {
                    cursorQuery.moveToNext();
                    int columnIndex = cursorQuery.getColumnIndex("dolby_status");
                    if (columnIndex >= 0 && cursorQuery.getInt(columnIndex) != 0) {
                        z = true;
                    }
                    int columnIndex2 = cursorQuery.getColumnIndex("dolby_profile");
                    if (columnIndex2 >= 0) {
                        i = cursorQuery.getInt(columnIndex2);
                    } else {
                        i = -1;
                    }
                } else {
                    i = -1;
                }
                cursorQuery.close();
            } catch (Throwable th) {
                cursorQuery.close();
                throw th;
            }
        } else {
            Log.e(a, "getDolbyStatus, unexpected null cursor for URI: " + uri);
            i = -1;
        }
        if (i != -1) {
            return new Pair(Boolean.valueOf(z), Integer.valueOf(i));
        }
        throw new DolbyException("unable to get dolby complete status");
    }

    /* JADX WARN: Code duplicated, block: B:19:0x003d  */
    public static int c(Context context) {
        int i;
        Integer num = b;
        if (num != null && num.intValue() != -2) {
            return b.intValue();
        }
        try {
            Cursor cursorQuery = context.getContentResolver().query(DolbyProviderContract.DolbyState.b, null, null, null, null);
            if (cursorQuery != null) {
                try {
                    if (cursorQuery.getCount() == 1) {
                        cursorQuery.moveToNext();
                        int columnIndex = cursorQuery.getColumnIndex("dolby_version");
                        if (columnIndex >= 0) {
                            i = cursorQuery.getInt(columnIndex);
                        } else {
                            i = Integer.MIN_VALUE;
                        }
                    } else {
                        i = Integer.MIN_VALUE;
                    }
                    cursorQuery.close();
                } catch (Throwable th) {
                    cursorQuery.close();
                    throw th;
                }
            } else {
                i = Integer.MIN_VALUE;
            }
            if (i == Integer.MIN_VALUE) {
                throw new DolbyException("unable to get attribute value for column: dolby_version");
            }
            b = Integer.valueOf(i);
            return b.intValue();
        } catch (Throwable th2) {
            Log.e(a, "unable to get dolby version", th2);
            b = -1;
        }
    }

    public static boolean d(Context context) {
        Cursor cursorQuery = context.getContentResolver().query(com.motorola.motobuds.dolby.dolbyprovider.v7.DolbyProviderContract.DolbyState.f, null, null, null);
        if (cursorQuery != null && cursorQuery.getCount() > 0) {
            cursorQuery.moveToNext();
            int columnIndex = cursorQuery.getColumnIndex("enabled");
            if (columnIndex >= 0) {
                return DolbyProviderContract.DolbyState.d.equals(cursorQuery.getString(columnIndex));
            }
            j.m("Invalid cursor value. Missing column: enabled");
        }
        return false;
    }

    public static boolean e(Context context) {
        Cursor cursorQuery = context.getContentResolver().query(com.motorola.motobuds.dolby.dolbyprovider.v7.DolbyProviderContract.DolbyState.e, null, null, null);
        if (cursorQuery != null && cursorQuery.getCount() > 0) {
            cursorQuery.moveToNext();
            int columnIndex = cursorQuery.getColumnIndex("supported");
            if (columnIndex >= 0) {
                return "1".equals(cursorQuery.getString(columnIndex));
            }
            j.m("Invalid cursor value. Missing column: supported");
        }
        return false;
    }

    public static void f(Context context) {
        HashMap map;
        HashMap map2;
        HashMap map3 = c;
        if (map3 == null || map3.size() <= 0) {
            int iC = c(context);
            int i = DsCommon.a;
            int i2 = 0;
            if (iC < 6) {
                map2 = new HashMap();
                map2.put(0, new ProfileInfo(0, "dynamic"));
                map2.put(2, new ProfileInfo(2, "music"));
                map2.put(1, new ProfileInfo(1, "movie"));
                if (e.contains(Build.DEVICE.toLowerCase(Locale.US))) {
                    map2.put(4, new ProfileInfo(4, "game"));
                }
                map2.put(3, new ProfileInfo(3, "custom"));
            } else {
                int i3 = com.motorola.motobuds.dolby.contract.v7.DsCommon.b;
                if (iC < 7) {
                    map = new HashMap();
                    Cursor cursorQuery = context.getContentResolver().query(DolbyProviderContract.DolbyState.c, null, null, null, null);
                    if (cursorQuery != null) {
                        try {
                            if (cursorQuery.getCount() > 0) {
                                cursorQuery.moveToNext();
                                int columnIndex = cursorQuery.getColumnIndex("dolby_profile");
                                int columnIndex2 = cursorQuery.getColumnIndex("dolby_profile_name");
                                if (columnIndex < 0) {
                                    throw new IllegalStateException("Invalid cursor value. Missing column: dolby_profile");
                                }
                                if (columnIndex2 < 0) {
                                    throw new IllegalStateException("Invalid cursor value. Missing column: dolby_profile_name");
                                }
                                do {
                                    int i4 = cursorQuery.getInt(columnIndex);
                                    map.put(Integer.valueOf(i4), new ProfileInfo(i4, cursorQuery.getString(columnIndex2)));
                                    if (!l(i4) && !k(i4) && !j(i4) && !i(i4) && !n(i4)) {
                                        g(i4);
                                    }
                                } while (cursorQuery.moveToNext());
                            }
                            cursorQuery.close();
                        } catch (Throwable th) {
                            cursorQuery.close();
                            throw th;
                        }
                    }
                } else {
                    map = new HashMap();
                    Cursor cursorQuery2 = context.getContentResolver().query(DolbyProviderContract.DolbyState.c, null, null, null, null);
                    if (cursorQuery2 != null) {
                        try {
                            if (cursorQuery2.getCount() > 0) {
                                cursorQuery2.moveToNext();
                                int columnIndex3 = cursorQuery2.getColumnIndex("dolby_profile");
                                int columnIndex4 = cursorQuery2.getColumnIndex("dolby_profile_name");
                                if (columnIndex3 < 0) {
                                    throw new IllegalStateException("Invalid cursor value. Missing column: dolby_profile");
                                }
                                if (columnIndex4 < 0) {
                                    throw new IllegalStateException("Invalid cursor value. Missing column: dolby_profile_name");
                                }
                                do {
                                    int i5 = cursorQuery2.getInt(columnIndex3);
                                    map.put(Integer.valueOf(i5), new ProfileInfo(i5, cursorQuery2.getString(columnIndex4)));
                                    if (!l(i5) && !k(i5) && !j(i5) && !i(i5) && !n(i5)) {
                                        if (m(i5)) {
                                            d = i5;
                                        } else {
                                            g(i5);
                                        }
                                    }
                                } while (cursorQuery2.moveToNext());
                            }
                            cursorQuery2.close();
                        } catch (Throwable th2) {
                            cursorQuery2.close();
                            throw th2;
                        }
                    }
                }
                map2 = map;
            }
            StringBuilder sbP = e3.p("populateSupportedProfiles: dolbyVersion=", iC, ", identified ");
            sbP.append(map2.size());
            sbP.append(" profile(s).");
            String string = sbP.toString();
            String str = a;
            Log.d(str, string);
            String[] strArr = new String[map2.size()];
            for (ProfileInfo profileInfo : map2.values()) {
                strArr[i2] = profileInfo.a + "-" + profileInfo.b;
                i2++;
            }
            Log.d(str, "populateSupportedProfiles, profiles: " + Arrays.toString(strArr));
            c = map2;
        }
    }

    public static void g(int i) {
        int iIntValue = b.intValue();
        int i2 = com.motorola.motobuds.dolby.contract.v7.DsCommon.b;
        if (iIntValue >= 7) {
            return;
        }
        b.intValue();
        int i3 = DsCommon.a;
    }

    public static boolean h(Context context) {
        try {
            return ((Boolean) b(context).first).booleanValue();
        } catch (DolbyException e2) {
            Log.e(a, "unable to get dolby status", e2);
            return false;
        }
    }

    public static boolean i(int i) {
        int iIntValue = b.intValue();
        int i2 = com.motorola.motobuds.dolby.contract.v7.DsCommon.b;
        if (iIntValue >= 7) {
            return i == 8;
        }
        int iIntValue2 = b.intValue();
        int i3 = DsCommon.a;
        if (iIntValue2 == 6) {
            return i == 8;
        }
        return i == 4;
    }

    public static boolean j(int i) {
        int iIntValue = b.intValue();
        int i2 = com.motorola.motobuds.dolby.contract.v7.DsCommon.b;
        if (iIntValue >= 7) {
            return i == 1;
        }
        int iIntValue2 = b.intValue();
        int i3 = DsCommon.a;
        if (iIntValue2 == 6) {
            return i == 1;
        }
        return i == 1;
    }

    public static boolean k(int i) {
        int iIntValue = b.intValue();
        int i2 = com.motorola.motobuds.dolby.contract.v7.DsCommon.b;
        if (iIntValue >= 7) {
            return i == 2;
        }
        int iIntValue2 = b.intValue();
        int i3 = DsCommon.a;
        if (iIntValue2 == 6) {
            return i == 2;
        }
        return i == 2;
    }

    public static boolean l(int i) {
        int iIntValue = b.intValue();
        int i2 = com.motorola.motobuds.dolby.contract.v7.DsCommon.b;
        if (iIntValue >= 7) {
            return i == 0;
        }
        int iIntValue2 = b.intValue();
        int i3 = DsCommon.a;
        if (iIntValue2 == 6) {
            return i == 0;
        }
        return i == 0;
    }

    public static boolean m(int i) {
        int iIntValue = b.intValue();
        int i2 = com.motorola.motobuds.dolby.contract.v7.DsCommon.b;
        return iIntValue >= 7 && i == 4;
    }

    public static boolean n(int i) {
        int iIntValue = b.intValue();
        int i2 = com.motorola.motobuds.dolby.contract.v7.DsCommon.b;
        if (iIntValue >= 7) {
            return i == 9;
        }
        int iIntValue2 = b.intValue();
        int i3 = DsCommon.a;
        return iIntValue2 == 6 && i == 9;
    }
}
