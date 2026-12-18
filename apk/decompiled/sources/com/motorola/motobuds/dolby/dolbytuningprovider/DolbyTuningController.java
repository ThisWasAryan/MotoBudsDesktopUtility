package com.motorola.motobuds.dolby.dolbytuningprovider;

import android.content.Context;
import android.content.res.AssetManager;
import android.util.Log;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import com.motorola.buds.core.utils.PermissionUtils;
import com.motorola.motobuds.R;
import com.motorola.motobuds.common.Logger;
import com.motorola.motobuds.common.MotoBudsPreferencesManager;
import com.motorola.motobuds.dolby.contract.State;
import defpackage.e3;
import defpackage.wa;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.scheduling.DefaultIoScheduler;
import kotlinx.coroutines.scheduling.DefaultScheduler;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserFactory;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/motorola/motobuds/dolby/dolbytuningprovider/DolbyTuningController;", "", "Companion", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@Singleton
@SourceDebugExtension
public final class DolbyTuningController {
    public static boolean e;
    public static boolean f;
    public final Context a;
    public MotoBudsPreferencesManager b;
    public String c = "";
    public final String d;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0016\u0010\u0003\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0016\u0010\u0005\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004¨\u0006\u0006"}, d2 = {"Lcom/motorola/motobuds/dolby/dolbytuningprovider/DolbyTuningController$Companion;", "", "", "isWaitingForReply", "Z", "isFailed", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    public DolbyTuningController(Context context) {
        this.a = context;
        boolean z = Logger.a;
        this.d = Logger.Companion.a();
    }

    public static String a(String str, String str2) {
        List listC0;
        String string;
        HashMap map = new HashMap();
        List listH = new Regex(";").h(str2);
        boolean zIsEmpty = listH.isEmpty();
        List listC1 = EmptyList.f;
        if (zIsEmpty) {
            listC0 = listC1;
            break;
        }
        ListIterator listIterator = listH.listIterator(listH.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                listC0 = listC1;
                break;
            }
            if (((String) listIterator.previous()).length() != 0) {
                listC0 = CollectionsKt.c0(listIterator.nextIndex() + 1, listH);
                break;
            }
        }
        int i = 0;
        for (String str3 : (String[]) listC0.toArray(new String[0])) {
            BluetoothTuningInfo bluetoothTuningInfo = new BluetoothTuningInfo(str3);
            String str4 = bluetoothTuningInfo.a;
            str4.getClass();
            if (str4.length() != 0) {
                map.put(bluetoothTuningInfo.a, bluetoothTuningInfo);
            }
        }
        StringBuilder sb = new StringBuilder();
        ArrayList arrayList = new ArrayList();
        List listH2 = new Regex(";").h(str);
        if (!listH2.isEmpty()) {
            ListIterator listIterator2 = listH2.listIterator(listH2.size());
            while (listIterator2.hasPrevious()) {
                if (((String) listIterator2.previous()).length() != 0) {
                    listC1 = CollectionsKt.c0(listIterator2.nextIndex() + 1, listH2);
                    break;
                }
            }
        }
        String[] strArr = (String[]) listC1.toArray(new String[0]);
        int length = strArr.length;
        while (i < length) {
            BluetoothTuningInfo bluetoothTuningInfo2 = new BluetoothTuningInfo(strArr[i]);
            String str5 = bluetoothTuningInfo2.a;
            str5.getClass();
            if (str5.length() == 0) {
                map = map;
                i = i;
                strArr = strArr;
            } else if (map.get(bluetoothTuningInfo2.a) != null) {
                if (!bluetoothTuningInfo2.toString().equals(String.valueOf(map.get(bluetoothTuningInfo2.a)))) {
                    sb.append("\nUpdated: ");
                    BluetoothTuningInfo bluetoothTuningInfo3 = (BluetoothTuningInfo) map.get(bluetoothTuningInfo2.a);
                    String str6 = bluetoothTuningInfo2.e;
                    String str7 = bluetoothTuningInfo2.d;
                    int i2 = bluetoothTuningInfo2.c;
                    int i3 = bluetoothTuningInfo2.b;
                    String str8 = bluetoothTuningInfo2.a;
                    StringBuilder sb2 = new StringBuilder(str8);
                    String str9 = bluetoothTuningInfo3.a;
                    String str10 = bluetoothTuningInfo3.e;
                    String str11 = bluetoothTuningInfo3.d;
                    int i4 = bluetoothTuningInfo3.c;
                    int i5 = bluetoothTuningInfo3.b;
                    if (str8.equals(str9)) {
                        sb2.append(":");
                        if (i3 != i5) {
                            sb2.append(wa.d(i3, i5, "index:", ">", ";"));
                        }
                        if (i2 != i4) {
                            sb2.append(wa.d(i2, i4, "tuningVersion:", ">", ";"));
                        }
                        if (!str7.equals(str11)) {
                            sb2.append(e3.m("formatVersion:", str7, ">", str11, ";"));
                        }
                        if (!str6.equals(str10)) {
                            sb2.append(e3.m("modelId:", str6, ">", str10, ";"));
                        }
                        string = sb2.toString();
                    } else {
                        string = null;
                    }
                    sb.append(string);
                }
                arrayList.add(bluetoothTuningInfo2.a);
            } else {
                map = map;
                i = i;
                strArr = strArr;
                sb.append("\nRemoved: ");
                sb.append(bluetoothTuningInfo2.toString());
            }
            i++;
            strArr = strArr;
            map = map;
        }
        for (Map.Entry entry : map.entrySet()) {
            String str12 = (String) entry.getKey();
            BluetoothTuningInfo bluetoothTuningInfo4 = (BluetoothTuningInfo) entry.getValue();
            if (!arrayList.contains(str12)) {
                sb.append("\nAdded: ");
                sb.append(String.valueOf(bluetoothTuningInfo4));
            }
        }
        return sb.toString();
    }

    public final MotoBudsPreferencesManager b() {
        MotoBudsPreferencesManager motoBudsPreferencesManager = this.b;
        if (motoBudsPreferencesManager != null) {
            return motoBudsPreferencesManager;
        }
        Intrinsics.f("sharedPreferencesManager");
        throw null;
    }

    public final HashMap c(AssetManager assetManager, String str) {
        String strConcat = "parseAllDeviceData: formatVersion=".concat(str);
        String str2 = this.d;
        Log.d(str2, strConcat);
        HashMap map = new HashMap();
        try {
            String[] list = assetManager.list("dolbytuning");
            list.getClass();
            for (String str3 : list) {
                str3.getClass();
                if (StringsKt.S(str3, "dax-moto_", false) && StringsKt.t(str3, ".xml", false)) {
                    InputStream inputStreamOpen = assetManager.open("dolbytuning/" + str3);
                    inputStreamOpen.getClass();
                    Log.d(str2, "Parsing " + str3);
                    BluetoothTuningInfo bluetoothTuningInfoD = d(inputStreamOpen);
                    if (bluetoothTuningInfoD != null) {
                        String str4 = bluetoothTuningInfoD.a;
                        str4.getClass();
                        if (str4.length() != 0 && bluetoothTuningInfoD.d.equals(str)) {
                            bluetoothTuningInfoD.f = str3;
                            map.put(str4, bluetoothTuningInfoD);
                        }
                    }
                    inputStreamOpen.close();
                }
            }
            return map;
        } catch (Exception e2) {
            e2.printStackTrace();
            return map;
        }
    }

    public final BluetoothTuningInfo d(InputStream inputStream) {
        try {
            StringBuilder sb = new StringBuilder();
            XmlPullParserFactory xmlPullParserFactoryNewInstance = XmlPullParserFactory.newInstance();
            xmlPullParserFactoryNewInstance.setNamespaceAware(true);
            XmlPullParser xmlPullParserNewPullParser = xmlPullParserFactoryNewInstance.newPullParser();
            xmlPullParserNewPullParser.setInput(inputStream, "UTF-8");
            String str = null;
            String str2 = null;
            int i = -1;
            int i2 = -1;
            for (int eventType = xmlPullParserNewPullParser.getEventType(); eventType != 1; eventType = xmlPullParserNewPullParser.next()) {
                if (eventType == 2) {
                    String name = xmlPullParserNewPullParser.getName();
                    if ("format_version".equals(name)) {
                        sb.append(xmlPullParserNewPullParser.getAttributeValue(null, "major"));
                        sb.append(".");
                        sb.append(xmlPullParserNewPullParser.getAttributeValue(null, "minor"));
                        sb.append(".");
                        sb.append(xmlPullParserNewPullParser.getAttributeValue(null, "maintenance"));
                    } else if ("global_setting".equals(name)) {
                        String attributeValue = xmlPullParserNewPullParser.getAttributeValue(null, "device_name");
                        if (attributeValue != null) {
                            str = attributeValue;
                        }
                        String attributeValue2 = xmlPullParserNewPullParser.getAttributeValue(null, "device_index");
                        if (attributeValue2 != null) {
                            i = Integer.parseInt(attributeValue2);
                        }
                        String attributeValue3 = xmlPullParserNewPullParser.getAttributeValue(null, "tuning_version");
                        if (attributeValue3 != null) {
                            i2 = Integer.parseInt(attributeValue3);
                        }
                        String attributeValue4 = xmlPullParserNewPullParser.getAttributeValue(null, "model_id");
                        if (attributeValue4 != null) {
                            str2 = attributeValue4;
                        }
                    }
                }
            }
            str.getClass();
            if (str.length() != 0 && i > -1 && i2 > -1) {
                String string = sb.toString();
                BluetoothTuningInfo bluetoothTuningInfo = new BluetoothTuningInfo();
                bluetoothTuningInfo.a = str;
                bluetoothTuningInfo.b = i;
                bluetoothTuningInfo.c = i2;
                bluetoothTuningInfo.d = string;
                bluetoothTuningInfo.e = str2;
                Log.d(this.d, "Parsed info:" + bluetoothTuningInfo);
                return bluetoothTuningInfo;
            }
            return null;
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public final void e() {
        Context context = this.a;
        PermissionUtils permissionUtils = new PermissionUtils(context);
        if (context.getResources().getBoolean(R.bool.IS_DOLBY_TUNING_ENABLED)) {
            if (permissionUtils.a(PermissionUtils.d) || permissionUtils.a(PermissionUtils.e)) {
                Log.d(this.d, "dolby version is " + State.c(context) + " isAppUpdated() " + b().i() + " isTuningNeeded " + b().f().getBoolean("need_dolby_tuning_state_update", true));
                DefaultScheduler defaultScheduler = Dispatchers.a;
                BuildersKt.c(CoroutineScopeKt.a(DefaultIoScheduler.h), null, null, new DolbyTuningController$updateDolbyTuning$1(this, null), 3);
            }
        }
    }
}
