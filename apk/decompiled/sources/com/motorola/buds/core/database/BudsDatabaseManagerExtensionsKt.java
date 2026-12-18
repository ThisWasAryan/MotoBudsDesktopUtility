package com.motorola.buds.core.database;

import android.content.Context;
import android.util.Log;
import androidx.compose.foundation.layout.WindowInsetsSides;
import com.google.gson.Gson;
import com.motorola.buds.core.database.entities.BudsEntity;
import com.motorola.buds.core.database.entities.HardwareDetails;
import com.motorola.motobuds.R;
import com.motorola.motobuds.common.Utils;
import defpackage.e3;
import defpackage.j;
import defpackage.l;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"MotoBuds_rowRelease"}, k = 2, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class BudsDatabaseManagerExtensionsKt {
    /* JADX WARN: Code duplicated, block: B:28:0x0075  */
    /* JADX WARN: Code duplicated, block: B:30:0x0086  */
    /* JADX WARN: Code duplicated, block: B:41:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:43:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:44:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:48:0x014e  */
    /* JADX WARN: Code duplicated, block: B:62:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:68:0x0099 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:73:0x0091 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:74:0x0092 A[EDGE_INSN: B:74:0x0092->B:34:0x0092 BREAK  A[LOOP:0: B:26:0x006f->B:76:?], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Instruction removed from duplicated block: B:48:0x014e, please report this as an issue */
    public static final Object a(BudsDatabaseManager budsDatabaseManager, Context context, String str, ContinuationImpl continuationImpl) throws JSONException {
        BudsDatabaseManagerExtensionsKt$saveVersionInfoForBug2go$1 budsDatabaseManagerExtensionsKt$saveVersionInfoForBug2go$1;
        BudsEntity budsEntity;
        String str2;
        JSONObject jSONObject;
        String str3;
        File file;
        FileOutputStream fileOutputStream;
        Iterator it;
        Object next;
        BudsEntity budsEntity2;
        if (continuationImpl instanceof BudsDatabaseManagerExtensionsKt$saveVersionInfoForBug2go$1) {
            budsDatabaseManagerExtensionsKt$saveVersionInfoForBug2go$1 = (BudsDatabaseManagerExtensionsKt$saveVersionInfoForBug2go$1) continuationImpl;
            int i = budsDatabaseManagerExtensionsKt$saveVersionInfoForBug2go$1.m;
            if ((i & Integer.MIN_VALUE) != 0) {
                budsDatabaseManagerExtensionsKt$saveVersionInfoForBug2go$1.m = i - Integer.MIN_VALUE;
            } else {
                budsDatabaseManagerExtensionsKt$saveVersionInfoForBug2go$1 = new BudsDatabaseManagerExtensionsKt$saveVersionInfoForBug2go$1(continuationImpl);
            }
        } else {
            budsDatabaseManagerExtensionsKt$saveVersionInfoForBug2go$1 = new BudsDatabaseManagerExtensionsKt$saveVersionInfoForBug2go$1(continuationImpl);
        }
        Object objA = budsDatabaseManagerExtensionsKt$saveVersionInfoForBug2go$1.l;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i2 = budsDatabaseManagerExtensionsKt$saveVersionInfoForBug2go$1.m;
        HardwareDetails hardwareDetails = null;
        if (i2 == 0) {
            ResultKt.b(objA);
            budsDatabaseManagerExtensionsKt$saveVersionInfoForBug2go$1.i = budsDatabaseManager;
            budsDatabaseManagerExtensionsKt$saveVersionInfoForBug2go$1.j = context;
            budsDatabaseManagerExtensionsKt$saveVersionInfoForBug2go$1.k = str;
            budsDatabaseManagerExtensionsKt$saveVersionInfoForBug2go$1.m = 1;
            objA = budsDatabaseManager.a(str, budsDatabaseManagerExtensionsKt$saveVersionInfoForBug2go$1);
            if (objA != coroutineSingletons) {
            }
            return coroutineSingletons;
        }
        if (i2 == 1) {
            str = budsDatabaseManagerExtensionsKt$saveVersionInfoForBug2go$1.k;
            context = budsDatabaseManagerExtensionsKt$saveVersionInfoForBug2go$1.j;
            budsDatabaseManager = budsDatabaseManagerExtensionsKt$saveVersionInfoForBug2go$1.i;
            ResultKt.b(objA);
        } else {
            if (i2 != 2) {
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            str2 = budsDatabaseManagerExtensionsKt$saveVersionInfoForBug2go$1.k;
            context = budsDatabaseManagerExtensionsKt$saveVersionInfoForBug2go$1.j;
            ResultKt.b(objA);
        }
        it = ((Iterable) objA).iterator();
        do {
            if (it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            budsEntity2 = (BudsEntity) next;
            if (!StringsKt.w(budsEntity2.getBleAddress(), str2, true)) {
                break;
            }
        } while (!StringsKt.w(budsEntity2.getBrEdrAddress(), str2, true));
        budsEntity = (BudsEntity) next;
        str = str2;
        if (budsEntity != null) {
            try {
                hardwareDetails = (HardwareDetails) new Gson().b(HardwareDetails.class, budsEntity.getHardwareInfo());
            } catch (Exception unused) {
            }
            jSONObject = new JSONObject();
            if (hardwareDetails != null) {
                if (Intrinsics.a(hardwareDetails.getLeftSerialNum(), hardwareDetails.getRightSerialNum())) {
                    jSONObject.put("sn", hardwareDetails.getLeftSerialNum());
                } else {
                    jSONObject.put("sn", l.l("L- ", hardwareDetails.getLeftSerialNum(), "| R- ", hardwareDetails.getRightSerialNum()));
                }
                jSONObject.put("firmware_version", hardwareDetails.getFwVersion());
            }
            jSONObject.put("buds_status", new Gson().g(budsEntity));
            jSONObject.put("app_version", Utils.d);
            jSONObject.put("app_name", context.getString(R.string.app_name));
            jSONObject.put("time_stamp_millis", String.valueOf(System.currentTimeMillis()));
            String path = context.getFilesDir().getPath();
            String str4 = File.separator;
            str3 = path + str4 + "log" + str4 + StringsKt.M(str, ":", "-") + str4;
            file = new File(str3);
            if (!file.exists()) {
                Log.d("BudsDatabaseManagerExt", "saveVersionInfo: created directories for path " + str3 + ": " + file.mkdirs());
            }
            Log.d("BudsDatabaseManagerExt", "saveVersionInfo: info path: " + str3 + ", info: " + jSONObject);
            try {
                fileOutputStream = new FileOutputStream(new File(file, "device_Info.json"));
                try {
                    String string = jSONObject.toString();
                    string.getClass();
                    byte[] bytes = string.getBytes(Charsets.a);
                    bytes.getClass();
                    fileOutputStream.write(bytes);
                    fileOutputStream.close();
                    Log.d("BudsDatabaseManagerExt", "saveVersionInfo: successfully saved device_Info.json!");
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        CloseableKt.a(fileOutputStream, th);
                        throw th2;
                    }
                }
            } catch (IOException e) {
                Log.e("BudsDatabaseManagerExt", "saveVersionInfo: error in saving json file!", e);
            }
        } else {
            e3.z("saveVersionInfoForBug2go: BudsEntity is null for address ", str, "BudsDatabaseManagerExt");
        }
        return Unit.a;
        budsEntity = (BudsEntity) objA;
        if (budsEntity == null) {
            budsDatabaseManagerExtensionsKt$saveVersionInfoForBug2go$1.i = null;
            budsDatabaseManagerExtensionsKt$saveVersionInfoForBug2go$1.j = context;
            budsDatabaseManagerExtensionsKt$saveVersionInfoForBug2go$1.k = str;
            budsDatabaseManagerExtensionsKt$saveVersionInfoForBug2go$1.m = 2;
            objA = budsDatabaseManager.a.a.g(budsDatabaseManagerExtensionsKt$saveVersionInfoForBug2go$1);
            if (objA != coroutineSingletons) {
                str2 = str;
                it = ((Iterable) objA).iterator();
                do {
                    if (it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    budsEntity2 = (BudsEntity) next;
                    if (!StringsKt.w(budsEntity2.getBleAddress(), str2, true)) {
                        break;
                        break;
                    }
                } while (!StringsKt.w(budsEntity2.getBrEdrAddress(), str2, true));
                budsEntity = (BudsEntity) next;
                str = str2;
            }
            return coroutineSingletons;
        }
        if (budsEntity != null) {
            hardwareDetails = (HardwareDetails) new Gson().b(HardwareDetails.class, budsEntity.getHardwareInfo());
            jSONObject = new JSONObject();
            if (hardwareDetails != null) {
                if (Intrinsics.a(hardwareDetails.getLeftSerialNum(), hardwareDetails.getRightSerialNum())) {
                    jSONObject.put("sn", hardwareDetails.getLeftSerialNum());
                } else {
                    jSONObject.put("sn", l.l("L- ", hardwareDetails.getLeftSerialNum(), "| R- ", hardwareDetails.getRightSerialNum()));
                }
                jSONObject.put("firmware_version", hardwareDetails.getFwVersion());
            }
            jSONObject.put("buds_status", new Gson().g(budsEntity));
            jSONObject.put("app_version", Utils.d);
            jSONObject.put("app_name", context.getString(R.string.app_name));
            jSONObject.put("time_stamp_millis", String.valueOf(System.currentTimeMillis()));
            String path2 = context.getFilesDir().getPath();
            String str5 = File.separator;
            str3 = path2 + str5 + "log" + str5 + StringsKt.M(str, ":", "-") + str5;
            file = new File(str3);
            if (!file.exists()) {
                Log.d("BudsDatabaseManagerExt", "saveVersionInfo: created directories for path " + str3 + ": " + file.mkdirs());
            }
            Log.d("BudsDatabaseManagerExt", "saveVersionInfo: info path: " + str3 + ", info: " + jSONObject);
            fileOutputStream = new FileOutputStream(new File(file, "device_Info.json"));
            String string2 = jSONObject.toString();
            string2.getClass();
            byte[] bytes2 = string2.getBytes(Charsets.a);
            bytes2.getClass();
            fileOutputStream.write(bytes2);
            fileOutputStream.close();
            Log.d("BudsDatabaseManagerExt", "saveVersionInfo: successfully saved device_Info.json!");
        } else {
            e3.z("saveVersionInfoForBug2go: BudsEntity is null for address ", str, "BudsDatabaseManagerExt");
        }
        return Unit.a;
    }
}
