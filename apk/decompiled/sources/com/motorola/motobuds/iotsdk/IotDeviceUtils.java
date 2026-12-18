package com.motorola.motobuds.iotsdk;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.util.Log;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import com.moto.smartconnect.iot.provider.bean.IotDevice;
import com.motorola.motobuds.common.Logger;
import com.motorola.motobuds.iotsdk.database.IotDeviceDao;
import com.motorola.motobuds.iotsdk.database.IotDeviceDbManager;
import com.motorola.motobuds.iotsdk.provider.IotDeviceProvider;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/motobuds/iotsdk/IotDeviceUtils;", "", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class IotDeviceUtils {
    public static final String a;

    static {
        boolean z = Logger.a;
        a = Logger.Companion.a();
    }

    public static void a(Context context, String str, Map map) {
        String strValueOf;
        String str2;
        IotDeviceDao iotDeviceDao;
        IotDeviceDbManager iotDeviceDbManagerA = IotDeviceDbManager.Companion.a(context);
        iotDeviceDbManagerA.getClass();
        IotDeviceDao iotDeviceDao2 = iotDeviceDbManagerA.a;
        IotDevice iotDeviceWithAddress = iotDeviceDao2 != null ? iotDeviceDao2.getIotDeviceWithAddress(str) : null;
        String str3 = a;
        if (iotDeviceWithAddress == null) {
            Log.d(str3, "updateIotDb: Device " + str + " not in IoT database, skipping update");
            return;
        }
        ContentValues contentValues = new ContentValues();
        IotDeviceDbManager iotDeviceDbManagerA2 = IotDeviceDbManager.Companion.a(context);
        IotDevice iotDeviceWithAddress2 = (iotDeviceDbManagerA2 == null || (iotDeviceDao = iotDeviceDbManagerA2.a) == null) ? null : iotDeviceDao.getIotDeviceWithAddress(str);
        contentValues.put("image", iotDeviceWithAddress2 != null ? iotDeviceWithAddress2.image : null);
        contentValues.put("battery_icon", iotDeviceWithAddress2 != null ? iotDeviceWithAddress2.battery_icon : null);
        contentValues.put("ui_style", (Integer) 1);
        contentValues.put("template", (Integer) 2);
        contentValues.put("text3", iotDeviceWithAddress2 != null ? iotDeviceWithAddress2.text3 : null);
        contentValues.put("text4", iotDeviceWithAddress2 != null ? iotDeviceWithAddress2.text4 : null);
        if (iotDeviceWithAddress2 != null && (str2 = iotDeviceWithAddress2.address) != null) {
            str = str2;
        }
        contentValues.put("address", str);
        contentValues.put("model_Id", iotDeviceWithAddress2 != null ? iotDeviceWithAddress2.model_Id : null);
        contentValues.put("color", iotDeviceWithAddress2 != null ? Integer.valueOf(iotDeviceWithAddress2.color) : null);
        contentValues.put("title", iotDeviceWithAddress2 != null ? iotDeviceWithAddress2.title : null);
        contentValues.put("status", iotDeviceWithAddress2 != null ? iotDeviceWithAddress2.status : null);
        contentValues.put("battery_level", iotDeviceWithAddress2 != null ? iotDeviceWithAddress2.battery_level : null);
        contentValues.put("intent_type", "com.motorola.mobiledesktop.iot.INTENT_TYPE_ACTIVITY");
        contentValues.put("intent_action", "com.motorola.mobiledesktop.BUDS_DETAIL");
        contentValues.put("intent_package", iotDeviceWithAddress2 != null ? iotDeviceWithAddress2.intent_package : null);
        contentValues.put("intent_class", iotDeviceWithAddress2 != null ? iotDeviceWithAddress2.intent_class : null);
        contentValues.put("extra_type", "com.motorola.mobiledesktop.iot.EXTRA_TYPE_STRING");
        contentValues.put("extra_key", iotDeviceWithAddress2 != null ? iotDeviceWithAddress2.extra_key : null);
        contentValues.put("extra_value", iotDeviceWithAddress2 != null ? iotDeviceWithAddress2.extra_value : null);
        contentValues.put("text1", iotDeviceWithAddress2 != null ? iotDeviceWithAddress2.text1 : null);
        contentValues.put("text2", iotDeviceWithAddress2 != null ? iotDeviceWithAddress2.text2 : null);
        for (Map.Entry entry : map.entrySet()) {
            contentValues.put((String) entry.getKey(), (String) entry.getValue());
        }
        ContentResolver contentResolver = context.getContentResolver();
        Integer numValueOf = contentResolver != null ? Integer.valueOf(contentResolver.update(IotDeviceProvider.h, contentValues, null)) : null;
        if (numValueOf == null || (strValueOf = String.valueOf(numValueOf.intValue())) == null) {
            strValueOf = "NULL";
        }
        Log.d(str3, "Update new uri = ".concat(strValueOf));
    }
}
