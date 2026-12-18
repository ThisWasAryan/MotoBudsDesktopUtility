package com.motorola.motobuds.iotsdk.provider;

import android.content.ContentProvider;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.AssetFileDescriptor;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.net.Uri;
import android.os.Binder;
import android.os.Process;
import android.text.TextUtils;
import android.util.Log;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import com.moto.smartconnect.iot.provider.IotProviderConstant;
import com.moto.smartconnect.iot.provider.UriMatcherWarpper;
import com.moto.smartconnect.iot.provider.bean.IotDevice;
import com.motorola.motobuds.iotsdk.database.IotDeviceDao;
import com.motorola.motobuds.iotsdk.database.IotDeviceDbManager;
import defpackage.e3;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/motorola/motobuds/iotsdk/provider/IotDeviceProvider;", "Landroid/content/ContentProvider;", "<init>", "()V", "Companion", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@Singleton
@SourceDebugExtension
public final class IotDeviceProvider extends ContentProvider {
    public static final Uri h;
    public final UriMatcherWarpper f;
    public IotDeviceDbManager g;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004¨\u0006\u0006"}, d2 = {"Lcom/motorola/motobuds/iotsdk/provider/IotDeviceProvider$Companion;", "", "", "TAG", "Ljava/lang/String;", "AUTHORITIES", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    static {
        Uri uri = Uri.parse("content://com.motorola.motobuds.iotsdk.provider");
        uri.getClass();
        h = uri;
    }

    public IotDeviceProvider() {
        UriMatcherWarpper uriMatcherWarpper = new UriMatcherWarpper(-1);
        uriMatcherWarpper.addURI("com.motorola.motobuds.iotsdk.provider", null, 1);
        uriMatcherWarpper.addURI("com.motorola.motobuds.iotsdk.provider", "image/*", 2);
        this.f = uriMatcherWarpper;
    }

    public static IotDevice a(ContentValues contentValues) {
        if (contentValues == null) {
            return null;
        }
        IotDevice.Builder modelId = new IotDevice.Builder().setDeviceAddress(contentValues.getAsString("address")).setModelId(contentValues.getAsString("model_Id"));
        Integer asInteger = contentValues.getAsInteger("color");
        IotDevice.Builder text4 = modelId.setColor(asInteger != null ? asInteger.intValue() : 0).setTitle(contentValues.getAsString("title")).setStatus(contentValues.getAsString("status")).setImage(contentValues.getAsString("image")).setBatteryIcon(contentValues.getAsString("battery_icon")).setText3(contentValues.getAsString("text3")).setText4(contentValues.getAsString("text4"));
        Integer asInteger2 = contentValues.getAsInteger("ui_style");
        IotDevice.Builder uiStyle = text4.setUiStyle(asInteger2 != null ? asInteger2.intValue() : 1);
        Integer asInteger3 = contentValues.getAsInteger("template");
        return uiStyle.setTemplate(asInteger3 != null ? asInteger3.intValue() : 2).setBatteryLevel(contentValues.getAsString("battery_level")).setIntentType(contentValues.getAsString("intent_type")).setIntentAction(contentValues.getAsString("intent_action")).setIntentPackage(contentValues.getAsString("intent_package")).setIntentClass(contentValues.getAsString("intent_class")).setExtraType(contentValues.getAsString("extra_type")).setExtraKey(contentValues.getAsString("extra_key")).setExtraValue(contentValues.getAsString("extra_value")).setText1(contentValues.getAsString("text1")).setText2(contentValues.getAsString("text2")).build();
    }

    public final void b() {
        Context context = getContext();
        if (context == null) {
            throw new SecurityException("Context is null");
        }
        Set set = SecurityVerification.a;
        int callingUid = Binder.getCallingUid();
        if (callingUid == Process.myUid() || callingUid == context.getApplicationInfo().uid) {
            return;
        }
        if (callingUid != Process.myUid() && callingUid != context.getApplicationInfo().uid) {
            PackageManager packageManager = context.getPackageManager();
            String[] packagesForUid = packageManager.getPackagesForUid(callingUid);
            if (packagesForUid == null || packagesForUid.length == 0) {
                Log.w("SecurityVerification", "isCallerAuthorized: No packages found for calling UID " + callingUid);
            } else {
                for (String str : packagesForUid) {
                    if (SecurityVerification.a.contains(str)) {
                        str.getClass();
                        if (SecurityVerification.d(packageManager, str, context)) {
                            Log.d("SecurityVerification", "isCallerAuthorized: Caller " + str + " with UID " + callingUid + " is authorized.");
                        }
                    }
                }
                Log.w("SecurityVerification", "isCallerAuthorized: Unauthorized caller UID " + callingUid + " with packages " + ArraysKt.I(63, packagesForUid));
            }
            String[] packagesForUid2 = context.getPackageManager().getPackagesForUid(callingUid);
            throw new SecurityException("Unauthorized access to IotDeviceProvider: Calling UID " + callingUid + " (" + (packagesForUid2 != null ? ArraysKt.I(63, packagesForUid2) : "unknown") + ") is not trusted.");
        }
        context.enforceCallingPermission("com.moto.smartconnect.permission.CONNECT_PLUGIN", "Permission com.moto.smartconnect.permission.CONNECT_PLUGIN is required.");
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0023  */
    @Override // android.content.ContentProvider
    public final int delete(Uri uri, String str, String[] strArr) {
        int iIntValue;
        ContentResolver contentResolver;
        IotDeviceDao iotDeviceDao;
        uri.getClass();
        b();
        if (str == null) {
            iIntValue = 0;
        } else {
            IotDeviceDbManager iotDeviceDbManager = this.g;
            Integer numValueOf = (iotDeviceDbManager == null || (iotDeviceDao = iotDeviceDbManager.a) == null) ? null : Integer.valueOf(iotDeviceDao.delete(str));
            if (numValueOf != null) {
                iIntValue = numValueOf.intValue();
            } else {
                iIntValue = 0;
            }
        }
        e3.y("device delete count ", iIntValue, "IotDeviceProvider");
        if (iIntValue <= 0) {
            return 0;
        }
        Context context = getContext();
        if (context != null && (contentResolver = context.getContentResolver()) != null) {
            contentResolver.notifyChange(uri, null);
        }
        return iIntValue;
    }

    @Override // android.content.ContentProvider
    public final String getType(Uri uri) {
        uri.getClass();
        return null;
    }

    @Override // android.content.ContentProvider
    public final Uri insert(Uri uri, ContentValues contentValues) {
        ContentResolver contentResolver;
        IotDeviceDbManager iotDeviceDbManager;
        IotDeviceDao iotDeviceDao;
        uri.getClass();
        b();
        IotDevice iotDeviceA = a(contentValues);
        String strValueOf = iotDeviceA != null ? iotDeviceA.address : null;
        if (strValueOf != null && !StringsKt.B(strValueOf)) {
            Long lValueOf = (iotDeviceA == null || (iotDeviceDbManager = this.g) == null || (iotDeviceDao = iotDeviceDbManager.a) == null) ? null : Long.valueOf(iotDeviceDao.updateIotDeviceEntity(iotDeviceA));
            if (lValueOf != null && (lValueOf.longValue() > 0 || lValueOf.longValue() == -1)) {
                Context context = getContext();
                if (context != null && (contentResolver = context.getContentResolver()) != null) {
                    contentResolver.notifyChange(uri, null);
                }
                if (lValueOf.longValue() > 0) {
                    strValueOf = String.valueOf(lValueOf.longValue());
                }
                return Uri.withAppendedPath(uri, strValueOf);
            }
        }
        return null;
    }

    @Override // android.content.ContentProvider
    public final boolean onCreate() {
        Context context = getContext();
        this.g = context != null ? IotDeviceDbManager.Companion.a(context) : null;
        return true;
    }

    @Override // android.content.ContentProvider
    public final AssetFileDescriptor openAssetFile(Uri uri, String str) {
        uri.getClass();
        str.getClass();
        b();
        for (String str2 : uri.getPathSegments()) {
            str2.getClass();
            if (StringsKt.m(str2, "..", false) || StringsKt.m(str2, "\\", false) || StringsKt.m(str2, "\u0000", false)) {
                Log.e("IotDeviceProvider", "Path traversal attempt detected in asset URI: " + uri);
                throw new SecurityException("Unauthorized asset access attempt.");
            }
        }
        int iMatch = this.f.match(uri);
        UriMatcherWarpper.ResultCode resultCode = (iMatch < 0 || iMatch >= UriMatcherWarpper.ResultCode.values().length) ? UriMatcherWarpper.ResultCode.f : UriMatcherWarpper.ResultCode.values()[iMatch];
        resultCode.getClass();
        if (resultCode == UriMatcherWarpper.ResultCode.g) {
            Context context = getContext();
            if (context == null) {
                throw new SecurityException("Context is null");
            }
            String path = uri.getPath();
            if (!TextUtils.isEmpty(path) && path.startsWith("/image/") && path.length() != 7) {
                try {
                    return context.getAssets().openFd(path.substring(7));
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }
        return null;
    }

    @Override // android.content.ContentProvider
    public final Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        IotDeviceDao iotDeviceDao;
        uri.getClass();
        b();
        IotDeviceDbManager iotDeviceDbManager = this.g;
        List<IotDevice> arrayList = null;
        if (iotDeviceDbManager != null && (iotDeviceDao = iotDeviceDbManager.a) != null) {
            arrayList = iotDeviceDao.getAllIotDevices();
        }
        if (arrayList == null) {
            arrayList = new ArrayList<>();
        }
        MatrixCursor matrixCursor = new MatrixCursor(IotProviderConstant.IotColumn.a, arrayList.size());
        for (Iterator<IotDevice> it = arrayList.iterator(); it.hasNext(); it = it) {
            IotDevice next = it.next();
            matrixCursor.addRow(new Object[]{next.address, next.model_Id, Integer.valueOf(next.color), Integer.valueOf(next.ui_style), Integer.valueOf(next.template), next.image, next.title, next.subTitle, next.status, next.battery_icon, next.battery_level, next.intent_type, next.intent_action, next.intent_package, next.intent_class, next.extra_type, next.extra_key, next.extra_value, next.text1, next.text2, next.text3, next.text4, next.text5, next.text6, next.text7, next.text8, next.text9, next.text10, next.text11, next.text12, next.text13, next.text14, next.text15, next.text16, next.text17, next.text18, next.text19, next.text20});
        }
        return matrixCursor;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0045  */
    @Override // android.content.ContentProvider
    public final int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        String str2;
        long jLongValue;
        ContentResolver contentResolver;
        IotDeviceDao iotDeviceDao;
        uri.getClass();
        b();
        IotDevice iotDeviceA = a(contentValues);
        if (iotDeviceA == null || (str2 = iotDeviceA.address) == null || StringsKt.B(str2)) {
            return 0;
        }
        IotDeviceDbManager iotDeviceDbManager = this.g;
        if (((iotDeviceDbManager == null || (iotDeviceDao = iotDeviceDbManager.a) == null) ? null : iotDeviceDao.getIotDeviceWithAddress(str2)) == null) {
            return 0;
        }
        IotDeviceDbManager iotDeviceDbManager2 = this.g;
        if (iotDeviceDbManager2 == null) {
            jLongValue = 0;
        } else {
            IotDeviceDao iotDeviceDao2 = iotDeviceDbManager2.a;
            Long lValueOf = iotDeviceDao2 != null ? Long.valueOf(iotDeviceDao2.updateIotDeviceEntity(iotDeviceA)) : null;
            if (lValueOf != null) {
                jLongValue = lValueOf.longValue();
            } else {
                jLongValue = 0;
            }
        }
        if (jLongValue != -1 && jLongValue <= 0) {
            return 0;
        }
        Context context = getContext();
        if (context == null || (contentResolver = context.getContentResolver()) == null) {
            return 1;
        }
        contentResolver.notifyChange(uri, null);
        return 1;
    }
}
