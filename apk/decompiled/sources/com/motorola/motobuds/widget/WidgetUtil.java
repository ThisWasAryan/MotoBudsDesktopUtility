package com.motorola.motobuds.widget;

import android.app.PendingIntent;
import android.appwidget.AppWidgetManager;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.util.Log;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.content.ContextCompat;
import com.google.gson.Gson;
import com.motorola.buds.core.database.BudsDatabaseManager;
import com.motorola.buds.core.database.entities.BudsEntity;
import com.motorola.buds.core.database.entities.ScanBudsEntity;
import com.motorola.budslib.kmp.models.CommonBluetoothDevice;
import com.motorola.budslib.kmp.models.CommonBluetoothDeviceAndroidKt;
import com.motorola.budslib.kmp.sdk.constant.configs.BudsConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.InEarStatusConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.NoiseConfig;
import com.motorola.budslib.kmp.sdk.constant.infos.BatteryInfo;
import com.motorola.budslib.kmp.sdk.constant.infos.BudsInfo;
import com.motorola.motobuds.DeviceClientImpl;
import com.motorola.motobuds.common.BluetoothUtils;
import com.motorola.motobuds.common.Logger;
import com.motorola.motobuds.common.MotoBudsModel;
import com.motorola.motobuds.common.MotoBudsPreferencesManager;
import com.motorola.motobuds.viewmodel.BudsDetailedInfoViewModel;
import defpackage.e3;
import defpackage.j;
import defpackage.l;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/motorola/motobuds/widget/WidgetUtil;", "", "BudData", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class WidgetUtil {
    public static final WidgetUtil a = new WidgetUtil();
    public static BudsDetailedInfoViewModel b;
    public static Pair c;

    static {
        int i = -1;
        c = new Pair(0L, new BudData(null, null, 0, new Triple(-1, -1, -1), i, i));
    }

    public static String b(Context context, BluetoothDevice bluetoothDevice) {
        if (bluetoothDevice == null || ContextCompat.a(context, "android.permission.BLUETOOTH_CONNECT") != 0) {
            return null;
        }
        String alias = bluetoothDevice.getAlias();
        if (alias != null && !StringsKt.B(alias)) {
            return bluetoothDevice.getAlias();
        }
        String name = bluetoothDevice.getName();
        return name == null ? "" : name;
    }

    public static String c(BudsDatabaseManager budsDatabaseManager, MotoBudsPreferencesManager motoBudsPreferencesManager, BudData budData) throws Throwable {
        budData.getClass();
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        if (budData.getAddress() != null) {
            BuildersKt.d(EmptyCoroutineContext.f, new WidgetUtil$getBudName$1(budsDatabaseManager, budData, objectRef, null));
        } else {
            objectRef.f = motoBudsPreferencesManager.c();
        }
        return (String) objectRef.f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Integer d(Triple triple) {
        if (triple == null) {
            return null;
        }
        int i = 0;
        ArrayList arrayListX = ArraysKt.x(new Integer[]{triple.f, triple.h});
        ArrayList arrayList = new ArrayList();
        int size = arrayListX.size();
        while (i < size) {
            Object obj = arrayListX.get(i);
            i++;
            if (((Number) obj).intValue() > -1) {
                arrayList.add(obj);
            }
        }
        return (Integer) CollectionsKt.K(arrayList);
    }

    public static PendingIntent e(int i, Context context, String str) {
        context.getClass();
        Intent intent = new Intent(context, (Class<?>) BudsResizeWidgetProvider.class);
        intent.setAction(str);
        intent.putExtra("click_id", i);
        intent.setPackage(context.getPackageName());
        PendingIntent broadcast = PendingIntent.getBroadcast(context, i, intent, 201326592);
        broadcast.getClass();
        return broadcast;
    }

    public static int[] f(Context context) {
        int[] appWidgetIds = AppWidgetManager.getInstance(context).getAppWidgetIds(new ComponentName(context, (Class<?>) BudsResizeWidgetProvider.class));
        appWidgetIds.getClass();
        return appWidgetIds;
    }

    public static int g(Context context, float f) {
        return MathKt.b(f / context.getResources().getDisplayMetrics().density);
    }

    public static void h(Context context, BluetoothDevice bluetoothDevice) {
        int[] iArrF = f(context);
        boolean z = Logger.a;
        e3.y("Query bud for widget ID size: ", iArrF.length, Logger.Companion.a());
        if (iArrF.length == 0) {
            return;
        }
        String strA = Logger.Companion.a();
        String string = Arrays.toString(iArrF);
        string.getClass();
        Log.d(strA, "Send broadcast to widget BudsResizeWidgetProvider of id ".concat(string));
        Intent intent = new Intent(context, (Class<?>) BudsResizeWidgetProvider.class);
        intent.setAction("android.appwidget.action.APPWIDGET_UPDATE");
        if (bluetoothDevice != null) {
            intent.putExtra("BT_DEVICE", bluetoothDevice);
        }
        intent.putExtra("appWidgetIds", iArrF);
        context.sendBroadcast(intent);
    }

    public static void i(Context context) {
        context.getClass();
        if (f(context).length == 0) {
            return;
        }
        boolean z = Logger.a;
        Log.d(Logger.Companion.a(), "sendUpdateBroadcastToWidget");
        Intent intent = new Intent(context, (Class<?>) BudsResizeWidgetProvider.class);
        intent.setAction("motorola.appwidget.action.APPWIDGET_DISCONNECTED");
        intent.setPackage(context.getPackageName());
        context.sendBroadcast(intent);
    }

    public static final void j(Context context, CommonBluetoothDevice commonBluetoothDevice) {
        context.getClass();
        Intent intent = new Intent("motorola.appwidget.action.APPWIDGET_UPDATE_ON_READY");
        intent.setPackage(context.getPackageName());
        intent.putExtra("BT_DEVICE", commonBluetoothDevice != null ? CommonBluetoothDeviceAndroidKt.a(commonBluetoothDevice) : null);
        context.sendBroadcast(intent);
    }

    public static boolean k(MotoBudsPreferencesManager motoBudsPreferencesManager) {
        String string = motoBudsPreferencesManager.f().getString("last_used_bud_model_id", "");
        MotoBudsModel.Companion companion = MotoBudsModel.i;
        return !Intrinsics.a(string, "XT2545-1");
    }

    public static void l(Context context, BluetoothDevice bluetoothDevice) {
        int i = -1;
        int[] iArrF = f(context);
        boolean z = Logger.a;
        e3.y("Disconnect current widget ID size: ", iArrF.length, Logger.Companion.a());
        if (iArrF.length == 0) {
            return;
        }
        String strA = Logger.Companion.a();
        String string = Arrays.toString(iArrF);
        string.getClass();
        Log.d(strA, "Send broadcast to widget BudsResizeWidgetProvider of id ".concat(string));
        Intent intent = new Intent(context, (Class<?>) BudsResizeWidgetProvider.class);
        intent.setAction("android.appwidget.action.APPWIDGET_UPDATE");
        intent.putExtra("BUD_DATA", new BudData(bluetoothDevice.getAddress(), b(context, bluetoothDevice), 0, new Triple(-1, -1, -1), i, i));
        intent.putExtra("appWidgetIds", iArrF);
        context.sendBroadcast(intent);
    }

    public static void m(Context context, BudData budData) {
        budData.getClass();
        int[] iArrF = f(context);
        boolean z = Logger.a;
        e3.y("Update bud for widget ID size: ", iArrF.length, Logger.Companion.a());
        if (iArrF.length == 0) {
            return;
        }
        String strA = Logger.Companion.a();
        String string = Arrays.toString(iArrF);
        string.getClass();
        Log.d(strA, "Send broadcast to widget BudsResizeWidgetProvider of id ".concat(string));
        BudsDetailedInfoViewModel budsDetailedInfoViewModel = b;
        if (budsDetailedInfoViewModel != null) {
            budsDetailedInfoViewModel.h0.i(Boolean.valueOf(budData.getBothInEar()));
        }
        Intent intent = new Intent(context, (Class<?>) BudsResizeWidgetProvider.class);
        intent.setAction("android.appwidget.action.APPWIDGET_UPDATE");
        intent.putExtra("BUD_DATA", budData);
        intent.putExtra("appWidgetIds", iArrF);
        context.sendBroadcast(intent);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01ce A[Catch: Exception -> 0x01eb, TRY_LEAVE, TryCatch #1 {Exception -> 0x01eb, blocks: (B:99:0x01bb, B:101:0x01ce), top: B:148:0x01bb }] */
    /* JADX WARN: Code duplicated, block: B:103:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:106:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:107:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:109:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:110:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:112:0x0201  */
    /* JADX WARN: Code duplicated, block: B:113:0x0204  */
    /* JADX WARN: Code duplicated, block: B:126:0x0228  */
    /* JADX WARN: Code duplicated, block: B:136:0x023e  */
    /* JADX WARN: Code duplicated, block: B:139:0x0270  */
    /* JADX WARN: Code duplicated, block: B:146:0x0128 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:148:0x01bb A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:35:0x00d5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:36:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:37:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:39:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:45:0x00f6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:46:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:47:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:49:0x0101  */
    /* JADX WARN: Code duplicated, block: B:51:0x0105  */
    /* JADX WARN: Code duplicated, block: B:52:0x0115  */
    /* JADX WARN: Code duplicated, block: B:58:0x012e A[Catch: all -> 0x0133, TRY_LEAVE, TryCatch #0 {all -> 0x0133, blocks: (B:56:0x0128, B:58:0x012e), top: B:146:0x0128 }] */
    /* JADX WARN: Code duplicated, block: B:62:0x0135  */
    /* JADX WARN: Code duplicated, block: B:66:0x0141  */
    /* JADX WARN: Code duplicated, block: B:69:0x0146  */
    /* JADX WARN: Code duplicated, block: B:71:0x014a  */
    /* JADX WARN: Code duplicated, block: B:73:0x0150  */
    /* JADX WARN: Code duplicated, block: B:74:0x0152  */
    /* JADX WARN: Code duplicated, block: B:76:0x0158  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code duplicated, block: B:83:0x016f  */
    /* JADX WARN: Code duplicated, block: B:84:0x0172  */
    /* JADX WARN: Code duplicated, block: B:86:0x0175  */
    /* JADX WARN: Code duplicated, block: B:87:0x0190  */
    /* JADX WARN: Code duplicated, block: B:95:0x01b1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:96:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:97:0x01b8  */
    public final Serializable a(Context context, String str, DeviceClientImpl deviceClientImpl, ContinuationImpl continuationImpl) {
        WidgetUtil$getBudData$1 widgetUtil$getBudData$1;
        Context context2;
        BudsEntity budsEntity;
        Object objC;
        String str2;
        ScanBudsEntity scanBudsEntity;
        MotoBudsPreferencesManager motoBudsPreferencesManager;
        String string;
        String str3;
        Integer num;
        BluetoothDevice bluetoothDeviceI;
        Object failure;
        BluetoothAdapter defaultAdapter;
        boolean z;
        BudsInfo budsInfoK;
        BatteryInfo batteryInfo;
        Triple triple;
        String batteryInfo2;
        BatteryInfo batteryInfo3;
        Triple triple2;
        BudsConfig budsConfigM;
        NoiseConfig noiseConfig;
        int ancMode;
        int ancType;
        InEarStatusConfig inEarStatusConfigW;
        boolean z2;
        String strB;
        String personalizedName;
        MotoBudsPreferencesManager motoBudsPreferencesManager2;
        String str4 = str;
        DeviceClientImpl deviceClientImpl2 = deviceClientImpl;
        if (continuationImpl instanceof WidgetUtil$getBudData$1) {
            widgetUtil$getBudData$1 = (WidgetUtil$getBudData$1) continuationImpl;
            int i = widgetUtil$getBudData$1.o;
            if ((i & Integer.MIN_VALUE) != 0) {
                widgetUtil$getBudData$1.o = i - Integer.MIN_VALUE;
            } else {
                widgetUtil$getBudData$1 = new WidgetUtil$getBudData$1(this, continuationImpl);
            }
        } else {
            widgetUtil$getBudData$1 = new WidgetUtil$getBudData$1(this, continuationImpl);
        }
        Object objA = widgetUtil$getBudData$1.m;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i2 = widgetUtil$getBudData$1.o;
        if (i2 == 0) {
            ResultKt.b(objA);
            if (str4 == null) {
                boolean z3 = Logger.a;
                Log.d(Logger.Companion.a(), "TWS client not connected to any bud");
                return new BudData(null, null, new Integer(0), new Triple(new Integer(-1), new Integer(-1), new Integer(-1)), new Integer(-1), new Integer(-1));
            }
            BudsDatabaseManager budsDatabaseManager = deviceClientImpl2.c;
            if (budsDatabaseManager == null) {
                Intrinsics.f("mBudsDatabaseManager");
                throw null;
            }
            context2 = context;
            widgetUtil$getBudData$1.i = context2;
            widgetUtil$getBudData$1.j = str4;
            widgetUtil$getBudData$1.k = deviceClientImpl2;
            widgetUtil$getBudData$1.o = 1;
            objA = budsDatabaseManager.a(str4, widgetUtil$getBudData$1);
            if (objA != coroutineSingletons) {
            }
            return coroutineSingletons;
        }
        if (i2 == 1) {
            DeviceClientImpl deviceClientImpl3 = widgetUtil$getBudData$1.k;
            String str5 = widgetUtil$getBudData$1.j;
            context2 = widgetUtil$getBudData$1.i;
            ResultKt.b(objA);
            deviceClientImpl2 = deviceClientImpl3;
            str4 = str5;
        } else {
            if (i2 != 2) {
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            BudsEntity budsEntity2 = widgetUtil$getBudData$1.l;
            deviceClientImpl2 = widgetUtil$getBudData$1.k;
            String str6 = widgetUtil$getBudData$1.j;
            Context context3 = widgetUtil$getBudData$1.i;
            ResultKt.b(objA);
            context2 = context3;
            str2 = str6;
            objC = objA;
            budsEntity = budsEntity2;
        }
        scanBudsEntity = (ScanBudsEntity) objC;
        if (budsEntity != null || (string = budsEntity.getModelId()) == null) {
            if (scanBudsEntity != null) {
                string = scanBudsEntity.getModelId();
            } else {
                motoBudsPreferencesManager = deviceClientImpl2.d;
                if (motoBudsPreferencesManager == null) {
                    Intrinsics.f("mMotoBudsPreferencesManager");
                    throw null;
                }
                string = motoBudsPreferencesManager.f().getString("last_used_bud_model_id", "");
            }
        }
        if (budsEntity == null && (colourCode = budsEntity.getColourCode()) != null) {
            str3 = colourCode;
        } else if (scanBudsEntity != null) {
            String colourCode = scanBudsEntity.getColourCode();
            str3 = colourCode;
        } else {
            str3 = null;
        }
        if (string != null) {
            motoBudsPreferencesManager2 = deviceClientImpl2.d;
            if (motoBudsPreferencesManager2 != null) {
                Intrinsics.f("mMotoBudsPreferencesManager");
                throw null;
            }
            motoBudsPreferencesManager2.f().edit().putString("last_used_bud_model_id", string).apply();
        }
        num = new Integer(deviceClientImpl2.n(str2));
        bluetoothDeviceI = deviceClientImpl2.i(str2);
        if (bluetoothDeviceI == null) {
            try {
                defaultAdapter = BluetoothAdapter.getDefaultAdapter();
                if (defaultAdapter != null) {
                    failure = defaultAdapter.getRemoteDevice(str2);
                } else {
                    failure = null;
                }
            } catch (Throwable th) {
                failure = new Result.Failure(th);
            }
            if (failure instanceof Result.Failure) {
                failure = null;
            }
            bluetoothDeviceI = (BluetoothDevice) failure;
        }
        if (bluetoothDeviceI == null) {
            z = false;
        } else {
            if (deviceClientImpl2.b != null) {
                Intrinsics.f("mBluetoothUtils");
                throw null;
            }
            if (BluetoothUtils.h(bluetoothDeviceI)) {
                z = true;
            } else {
                z = false;
            }
        }
        if (num.intValue() == 0 && z) {
            num = new Integer(2);
        }
        Integer num2 = num;
        budsInfoK = deviceClientImpl2.k(2, str2);
        if (budsInfoK instanceof BatteryInfo) {
            batteryInfo = (BatteryInfo) budsInfoK;
        } else {
            batteryInfo = null;
        }
        if (batteryInfo != null) {
            triple = new Triple(new Integer(batteryInfo.a), new Integer(batteryInfo.c), new Integer(batteryInfo.b));
        } else {
            triple = null;
        }
        if (triple != null || (((Number) triple.f).intValue() == -1 && ((Number) triple.g).intValue() == -1 && ((Number) triple.h).intValue() == -1)) {
            if (budsEntity != null) {
                batteryInfo2 = budsEntity.getBatteryInfo();
            } else {
                batteryInfo2 = null;
            }
            if (batteryInfo2 != null) {
                try {
                    batteryInfo3 = (BatteryInfo) new Gson().b(BatteryInfo.class, budsEntity.getBatteryInfo());
                    if (batteryInfo3 != null) {
                        triple2 = new Triple(new Integer(batteryInfo3.a), new Integer(batteryInfo3.c), new Integer(batteryInfo3.b));
                    } else {
                        triple2 = triple;
                    }
                } catch (Exception unused) {
                }
            } else {
                triple2 = triple;
            }
        } else {
            triple2 = triple;
        }
        budsConfigM = deviceClientImpl2.m(1, str2);
        if (budsConfigM instanceof NoiseConfig) {
            noiseConfig = (NoiseConfig) budsConfigM;
        } else {
            noiseConfig = null;
        }
        if (noiseConfig != null) {
            ancMode = noiseConfig.b;
        } else {
            ancMode = -1;
        }
        if (noiseConfig != null) {
            ancType = noiseConfig.c;
        } else {
            ancType = -1;
        }
        if (ancMode == -1 && budsEntity != null && budsEntity.getAncMode() != -1) {
            ancMode = budsEntity.getAncMode();
            ancType = budsEntity.getAncType();
        }
        inEarStatusConfigW = deviceClientImpl2.w(str2);
        if (inEarStatusConfigW == null && inEarStatusConfigW.b == 1 && inEarStatusConfigW.c == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (budsEntity != null || (personalizedName = budsEntity.getPersonalizedName()) == null) {
            strB = b(context2, bluetoothDeviceI);
        } else {
            strB = personalizedName.length() > 0 ? personalizedName : null;
            if (strB == null) {
                strB = b(context2, bluetoothDeviceI);
            }
        }
        BudData budData = new BudData(str2, strB, num2, triple2, new Integer(ancMode), new Integer(ancType), z2, string, str3);
        boolean z4 = Logger.a;
        Log.i(Logger.Companion.a(), "Bud data : " + budData);
        return budData;
        budsEntity = (BudsEntity) objA;
        BudsDatabaseManager budsDatabaseManager2 = deviceClientImpl2.c;
        if (budsDatabaseManager2 == null) {
            Intrinsics.f("mBudsDatabaseManager");
            throw null;
        }
        widgetUtil$getBudData$1.i = context2;
        widgetUtil$getBudData$1.j = str4;
        widgetUtil$getBudData$1.k = deviceClientImpl2;
        widgetUtil$getBudData$1.l = budsEntity;
        widgetUtil$getBudData$1.o = 2;
        objC = budsDatabaseManager2.c(str4, widgetUtil$getBudData$1);
        if (objC != coroutineSingletons) {
            str2 = str4;
            scanBudsEntity = (ScanBudsEntity) objC;
            if (budsEntity != null) {
                if (scanBudsEntity != null) {
                    string = scanBudsEntity.getModelId();
                } else {
                    motoBudsPreferencesManager = deviceClientImpl2.d;
                    if (motoBudsPreferencesManager == null) {
                        Intrinsics.f("mMotoBudsPreferencesManager");
                        throw null;
                    }
                    string = motoBudsPreferencesManager.f().getString("last_used_bud_model_id", "");
                }
            } else if (scanBudsEntity != null) {
                string = scanBudsEntity.getModelId();
            } else {
                motoBudsPreferencesManager = deviceClientImpl2.d;
                if (motoBudsPreferencesManager == null) {
                    Intrinsics.f("mMotoBudsPreferencesManager");
                    throw null;
                }
                string = motoBudsPreferencesManager.f().getString("last_used_bud_model_id", "");
            }
            if (budsEntity == null) {
                if (scanBudsEntity != null) {
                    String colourCode2 = scanBudsEntity.getColourCode();
                    str3 = colourCode2;
                } else {
                    str3 = null;
                }
            } else if (scanBudsEntity != null) {
                String colourCode3 = scanBudsEntity.getColourCode();
                str3 = colourCode3;
            } else {
                str3 = null;
            }
            if (string != null) {
                motoBudsPreferencesManager2 = deviceClientImpl2.d;
                if (motoBudsPreferencesManager2 != null) {
                    Intrinsics.f("mMotoBudsPreferencesManager");
                    throw null;
                }
                motoBudsPreferencesManager2.f().edit().putString("last_used_bud_model_id", string).apply();
            }
            num = new Integer(deviceClientImpl2.n(str2));
            bluetoothDeviceI = deviceClientImpl2.i(str2);
            if (bluetoothDeviceI == null) {
                defaultAdapter = BluetoothAdapter.getDefaultAdapter();
                if (defaultAdapter != null) {
                    failure = defaultAdapter.getRemoteDevice(str2);
                } else {
                    failure = null;
                }
                if (failure instanceof Result.Failure) {
                    failure = null;
                }
                bluetoothDeviceI = (BluetoothDevice) failure;
            }
            if (bluetoothDeviceI == null) {
                z = false;
            } else {
                if (deviceClientImpl2.b != null) {
                    Intrinsics.f("mBluetoothUtils");
                    throw null;
                }
                if (BluetoothUtils.h(bluetoothDeviceI)) {
                    z = true;
                } else {
                    z = false;
                }
            }
            if (num.intValue() == 0) {
                num = new Integer(2);
            }
            Integer num3 = num;
            budsInfoK = deviceClientImpl2.k(2, str2);
            if (budsInfoK instanceof BatteryInfo) {
                batteryInfo = (BatteryInfo) budsInfoK;
            } else {
                batteryInfo = null;
            }
            if (batteryInfo != null) {
                triple = new Triple(new Integer(batteryInfo.a), new Integer(batteryInfo.c), new Integer(batteryInfo.b));
            } else {
                triple = null;
            }
            if (triple != null) {
                if (budsEntity != null) {
                    batteryInfo2 = budsEntity.getBatteryInfo();
                } else {
                    batteryInfo2 = null;
                }
                if (batteryInfo2 != null) {
                    batteryInfo3 = (BatteryInfo) new Gson().b(BatteryInfo.class, budsEntity.getBatteryInfo());
                    if (batteryInfo3 != null) {
                        triple2 = new Triple(new Integer(batteryInfo3.a), new Integer(batteryInfo3.c), new Integer(batteryInfo3.b));
                    } else {
                        triple2 = triple;
                    }
                } else {
                    triple2 = triple;
                }
            } else {
                if (budsEntity != null) {
                    batteryInfo2 = budsEntity.getBatteryInfo();
                } else {
                    batteryInfo2 = null;
                }
                if (batteryInfo2 != null) {
                    batteryInfo3 = (BatteryInfo) new Gson().b(BatteryInfo.class, budsEntity.getBatteryInfo());
                    if (batteryInfo3 != null) {
                        triple2 = new Triple(new Integer(batteryInfo3.a), new Integer(batteryInfo3.c), new Integer(batteryInfo3.b));
                    } else {
                        triple2 = triple;
                    }
                } else {
                    triple2 = triple;
                }
            }
            budsConfigM = deviceClientImpl2.m(1, str2);
            if (budsConfigM instanceof NoiseConfig) {
                noiseConfig = (NoiseConfig) budsConfigM;
            } else {
                noiseConfig = null;
            }
            if (noiseConfig != null) {
                ancMode = noiseConfig.b;
            } else {
                ancMode = -1;
            }
            if (noiseConfig != null) {
                ancType = noiseConfig.c;
            } else {
                ancType = -1;
            }
            if (ancMode == -1) {
                ancMode = budsEntity.getAncMode();
                ancType = budsEntity.getAncType();
            }
            inEarStatusConfigW = deviceClientImpl2.w(str2);
            if (inEarStatusConfigW == null) {
                z2 = false;
            } else {
                z2 = false;
            }
            if (budsEntity != null) {
                strB = b(context2, bluetoothDeviceI);
            } else {
                strB = b(context2, bluetoothDeviceI);
            }
            BudData budData2 = new BudData(str2, strB, num3, triple2, new Integer(ancMode), new Integer(ancType), z2, string, str3);
            boolean z5 = Logger.a;
            Log.i(Logger.Companion.a(), "Bud data : " + budData2);
            return budData2;
        }
        return coroutineSingletons;
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @StabilityInferred
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R$\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006\"\u0004\b\t\u0010\nR\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR<\u0010\u0011\u001a\u001c\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0018\u00010\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R$\u0010\u0017\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\r\u001a\u0004\b\u0018\u0010\u000f\"\u0004\b\u0019\u0010\u001aR$\u0010\u001b\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\r\u001a\u0004\b\u001c\u0010\u000f\"\u0004\b\u001d\u0010\u001aR\"\u0010\u001f\u001a\u00020\u001e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R$\u0010%\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010\u0004\u001a\u0004\b&\u0010\u0006\"\u0004\b'\u0010\nR$\u0010(\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010\u0004\u001a\u0004\b)\u0010\u0006\"\u0004\b*\u0010\n¨\u0006+"}, d2 = {"Lcom/motorola/motobuds/widget/WidgetUtil$BudData;", "Ljava/io/Serializable;", "", "address", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "name", "i", "n", "(Ljava/lang/String;)V", "", "connectionStatus", "Ljava/lang/Integer;", "g", "()Ljava/lang/Integer;", "Lkotlin/Triple;", "batteryLevel", "Lkotlin/Triple;", "d", "()Lkotlin/Triple;", "l", "(Lkotlin/Triple;)V", "ancMode", "b", "j", "(Ljava/lang/Integer;)V", "ancType", "c", "k", "", "bothInEar", "Z", "e", "()Z", "m", "(Z)V", "modelId", "h", "setModelId", "colorId", "f", "setColorId", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final /* data */ class BudData implements Serializable {
        public static final int $stable = 8;

        @Nullable
        private final String address;

        @Nullable
        private Integer ancMode;

        @Nullable
        private Integer ancType;

        @Nullable
        private Triple<Integer, Integer, Integer> batteryLevel;
        private boolean bothInEar;

        @Nullable
        private String colorId;

        @Nullable
        private final Integer connectionStatus;

        @Nullable
        private String modelId;

        @Nullable
        private String name;

        public BudData(String str, String str2, Integer num, Triple triple, Integer num2, Integer num3, boolean z, String str3, String str4) {
            this.address = str;
            this.name = str2;
            this.connectionStatus = num;
            this.batteryLevel = triple;
            this.ancMode = num2;
            this.ancType = num3;
            this.bothInEar = z;
            this.modelId = str3;
            this.colorId = str4;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getAddress() {
            return this.address;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final Integer getAncMode() {
            return this.ancMode;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final Integer getAncType() {
            return this.ancType;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final Triple getBatteryLevel() {
            return this.batteryLevel;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final boolean getBothInEar() {
            return this.bothInEar;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof BudData)) {
                return false;
            }
            BudData budData = (BudData) obj;
            return Intrinsics.a(this.address, budData.address) && Intrinsics.a(this.name, budData.name) && Intrinsics.a(this.connectionStatus, budData.connectionStatus) && Intrinsics.a(this.batteryLevel, budData.batteryLevel) && Intrinsics.a(this.ancMode, budData.ancMode) && Intrinsics.a(this.ancType, budData.ancType) && this.bothInEar == budData.bothInEar && Intrinsics.a(this.modelId, budData.modelId) && Intrinsics.a(this.colorId, budData.colorId);
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final String getColorId() {
            return this.colorId;
        }

        /* JADX INFO: renamed from: g, reason: from getter */
        public final Integer getConnectionStatus() {
            return this.connectionStatus;
        }

        /* JADX INFO: renamed from: h, reason: from getter */
        public final String getModelId() {
            return this.modelId;
        }

        public final int hashCode() {
            String str = this.address;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.name;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            Integer num = this.connectionStatus;
            int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
            Triple<Integer, Integer, Integer> triple = this.batteryLevel;
            int iHashCode4 = (iHashCode3 + (triple == null ? 0 : triple.hashCode())) * 31;
            Integer num2 = this.ancMode;
            int iHashCode5 = (iHashCode4 + (num2 == null ? 0 : num2.hashCode())) * 31;
            Integer num3 = this.ancType;
            int iC = l.c((iHashCode5 + (num3 == null ? 0 : num3.hashCode())) * 31, 31, this.bothInEar);
            String str3 = this.modelId;
            int iHashCode6 = (iC + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.colorId;
            return iHashCode6 + (str4 != null ? str4.hashCode() : 0);
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final String getName() {
            return this.name;
        }

        public final void j(Integer num) {
            this.ancMode = num;
        }

        public final void k(Integer num) {
            this.ancType = num;
        }

        public final void l(Triple triple) {
            this.batteryLevel = triple;
        }

        public final void m(boolean z) {
            this.bothInEar = z;
        }

        public final void n(String str) {
            this.name = str;
        }

        public final String toString() {
            String str = this.address;
            String str2 = this.name;
            Integer num = this.connectionStatus;
            Triple<Integer, Integer, Integer> triple = this.batteryLevel;
            Integer num2 = triple != null ? (Integer) triple.f : null;
            Integer num3 = triple != null ? (Integer) triple.g : null;
            Integer num4 = triple != null ? (Integer) triple.h : null;
            Integer num5 = this.ancMode;
            Integer num6 = this.ancType;
            boolean z = this.bothInEar;
            StringBuilder sbT = l.t("Address: ", str, ", Name:", str2, " Connection status:");
            sbT.append(num);
            sbT.append("  leftLevel:");
            sbT.append(num2);
            sbT.append("  caseLevel:");
            sbT.append(num3);
            sbT.append("  rightLevel:");
            sbT.append(num4);
            sbT.append("  ancMode:");
            sbT.append(num5);
            sbT.append(" ancType:");
            sbT.append(num6);
            sbT.append(" bothInEar: ");
            sbT.append(z);
            return sbT.toString();
        }

        public /* synthetic */ BudData(String str, String str2, Integer num, Triple triple, Integer num2, Integer num3) {
            this(str, str2, num, triple, num2, num3, false, null, null);
        }
    }
}
