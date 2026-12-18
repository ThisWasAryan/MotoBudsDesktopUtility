package com.motorola.motobuds.provider;

import android.content.ContentProvider;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.UriMatcher;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.motorola.motobuds.common.Logger;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NotImplementedError;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/motorola/motobuds/provider/CrystalTalkStatusProvider;", "Landroid/content/ContentProvider;", "<init>", "()V", "Companion", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class CrystalTalkStatusProvider extends ContentProvider {
    public static final String h;
    public static final String i;
    public static UriMatcher j;
    public SharedPreferences f;
    public Map g = new LinkedHashMap();

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0016\u0010\u0005\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0016\u0010\u0007\u001a\u00020\u00068\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u0018\u0010\n\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\u0004R\u0014\u0010\r\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\r\u0010\u0004R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/motorola/motobuds/provider/CrystalTalkStatusProvider$Companion;", "", "", "TAG", "Ljava/lang/String;", "AUTHORITY", "Landroid/net/Uri;", "BASE_URI", "Landroid/net/Uri;", "Landroid/content/UriMatcher;", "sUriMatcher", "Landroid/content/UriMatcher;", "SETTINGS_PREF_FILE", "KEY_MOTOBUDS_CRYSTALTALK_SWITCH_STATUS", "", "MATCH_MOTOBUDS_CRYSTALTALK_SWITCH_STATUS", "I", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
        public static Uri a(String str) {
            Uri uri = Uri.parse("content://" + CrystalTalkStatusProvider.i);
            uri.getClass();
            Uri uriBuild = uri.buildUpon().appendPath(str).appendPath("KEY_MOTOBUDS_CRYSTALTALK_SWITCH_STATUS").build();
            uriBuild.getClass();
            return uriBuild;
        }
    }

    static {
        boolean z = Logger.a;
        h = Logger.Companion.a();
        i = "com.motorola.motobuds.crystaltalk.provider";
    }

    public static void a(Context context, String str, boolean z) {
        Log.d(h, "Updated status for MAC Address: " + str + " -> Status: " + z);
        ContentResolver contentResolver = context.getContentResolver();
        if (contentResolver != null) {
            contentResolver.notifyChange(Companion.a(str), null);
        }
    }

    @Override // android.content.ContentProvider
    public final Bundle call(String str, String str2, Bundle bundle) {
        str.getClass();
        if (!str.equals("crsytalTalkSwitchStatus")) {
            return super.call(str, str2, bundle);
        }
        String string = bundle != null ? bundle.getString("address") : null;
        boolean z = bundle != null ? bundle.getBoolean("enabled") : false;
        Context context = getContext();
        if (string != null && context != null) {
            a(context, string, z);
        }
        return new Bundle();
    }

    @Override // android.content.ContentProvider
    public final int delete(Uri uri, String str, String[] strArr) {
        uri.getClass();
        throw new NotImplementedError("An operation is not implemented: Not yet implemented");
    }

    @Override // android.content.ContentProvider
    public final String getType(Uri uri) {
        uri.getClass();
        throw new NotImplementedError("An operation is not implemented: Not yet implemented");
    }

    @Override // android.content.ContentProvider
    public final Uri insert(Uri uri, ContentValues contentValues) {
        uri.getClass();
        throw new NotImplementedError("An operation is not implemented: Not yet implemented");
    }

    @Override // android.content.ContentProvider
    public final boolean onCreate() {
        if (j == null) {
            j = new UriMatcher(-1);
            StringBuilder sb = new StringBuilder("content://");
            String str = i;
            sb.append(str);
            Uri.parse(sb.toString()).getClass();
            UriMatcher uriMatcher = j;
            if (uriMatcher != null) {
                uriMatcher.addURI(str, "*/KEY_MOTOBUDS_CRYSTALTALK_SWITCH_STATUS", 101);
            }
        }
        Context context = getContext();
        this.f = context != null ? context.getSharedPreferences("settings_pref", 0) : null;
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r7v5 */
    @Override // android.content.ContentProvider
    public final Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        uri.getClass();
        String str3 = h;
        Log.d(str3, "Query URI: " + uri);
        List<String> pathSegments = uri.getPathSegments();
        if (pathSegments.size() >= 2) {
            String str4 = pathSegments.get(0);
            Log.d(str3, "Query for MAC Address: " + str4 + " and Key: " + pathSegments.get(1));
            UriMatcher uriMatcher = j;
            Integer numValueOf = uriMatcher != null ? Integer.valueOf(uriMatcher.match(uri)) : null;
            if (numValueOf != null && numValueOf.intValue() == 101) {
                Gson gson = new Gson();
                SharedPreferences sharedPreferences = this.f;
                Object objC = gson.c(sharedPreferences != null ? sharedPreferences.getString("crystal_talk_toggle_map", "{}") : null, new TypeToken(new CrystalTalkStatusProvider$loadMapPrefrence$type$1().b));
                objC.getClass();
                Map map = (Map) objC;
                this.g = map;
                Boolean bool = (Boolean) map.get(str4);
                ?? BooleanValue = bool != null ? bool.booleanValue() : 0;
                Log.d(str3, "Returning status for MAC Address: " + str4 + " -> Status: " + ((boolean) BooleanValue));
                MatrixCursor matrixCursor = new MatrixCursor(new String[]{"KEY_MOTOBUDS_CRYSTALTALK_SWITCH_STATUS"});
                matrixCursor.addRow(new Integer[]{Integer.valueOf((int) BooleanValue)});
                return matrixCursor;
            }
        }
        return null;
    }

    @Override // android.content.ContentProvider
    public final int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        uri.getClass();
        throw new NotImplementedError("An operation is not implemented: Not yet implemented");
    }
}
