package com.motorola.motobuds.dolby.dolbytuningprovider;

import android.content.Context;
import android.content.Intent;
import android.content.res.AssetManager;
import android.database.Cursor;
import android.net.Uri;
import android.util.Log;
import androidx.compose.foundation.layout.WindowInsetsSides;
import com.motorola.motobuds.dolby.contract.State;
import defpackage.e3;
import defpackage.j;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "com.motorola.motobuds.dolby.dolbytuningprovider.DolbyTuningController$updateDolbyTuning$1", f = "DolbyTuningController.kt", l = {62}, m = "invokeSuspend", v = 2)
final class DolbyTuningController$updateDolbyTuning$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int j;
    public final /* synthetic */ DolbyTuningController k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DolbyTuningController$updateDolbyTuning$1(DolbyTuningController dolbyTuningController, Continuation continuation) {
        super(2, continuation);
        this.k = dolbyTuningController;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new DolbyTuningController$updateDolbyTuning$1(this.k, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DolbyTuningController$updateDolbyTuning$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:29:0x00a3  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v23, types: [int] */
    /* JADX WARN: Type inference failed for: r6v25 */
    /* JADX WARN: Type inference failed for: r6v4 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String str;
        boolean z;
        String string;
        String str2;
        String str3;
        String str4;
        boolean z2;
        boolean z3;
        ?? r6;
        List listC0;
        String str5;
        String str6;
        String str7;
        Iterator it;
        DolbyTuningController dolbyTuningController = this.k;
        String str8 = dolbyTuningController.d;
        Context context = dolbyTuningController.a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i = this.j;
        String str9 = "need_dolby_tuning_state_update";
        String str10 = "tws_tuning_info";
        String str11 = "content://com.dolby.daxservice.dolbyprovider/9/tws_tuning_info";
        int i2 = 0;
        boolean z4 = true;
        if (i == 0) {
            ResultKt.b(obj);
            if (!dolbyTuningController.b().i() && !dolbyTuningController.b().f().getBoolean("need_dolby_tuning_state_update", true)) {
                str = "need_dolby_tuning_state_update";
                z = true;
            } else if (State.c(context) > 8) {
                if (DolbyTuningController.e) {
                    Log.d(str8, "Broadcast sent already waiting for reply");
                    str2 = "need_dolby_tuning_state_update";
                    str3 = "tws_tuning_info";
                    str4 = "content://com.dolby.daxservice.dolbyprovider/9/tws_tuning_info";
                    z2 = false;
                    r6 = 1;
                } else {
                    Cursor cursorQuery = context.getContentResolver().query(Uri.parse("content://com.dolby.daxservice.dolbyprovider/9/tws_tuning_info"), null, null, null, null);
                    if (cursorQuery != null) {
                        try {
                            if (cursorQuery.getCount() == 1) {
                                cursorQuery.moveToNext();
                                int columnIndex = cursorQuery.getColumnIndex("tws_tuning_info");
                                if (columnIndex >= 0) {
                                    string = cursorQuery.getString(columnIndex);
                                    Log.d(str8, "Got tws tuning info from DaxService: onDevInfo=" + string);
                                } else {
                                    string = null;
                                }
                            } else {
                                string = null;
                            }
                            cursorQuery.close();
                        } catch (Throwable th) {
                            cursorQuery.close();
                            throw th;
                        }
                    } else {
                        string = null;
                    }
                    if (string == null || string.length() == 0) {
                        str2 = "need_dolby_tuning_state_update";
                        str3 = "tws_tuning_info";
                        str4 = "content://com.dolby.daxservice.dolbyprovider/9/tws_tuning_info";
                        z2 = false;
                        z3 = true;
                        if (string == null || string.length() == 0) {
                            Log.w(str8, "onDevInfo is null, feature not supported Got tws tuning info from DaxService FAILED!");
                            DolbyTuningController.f = true;
                        }
                    } else {
                        List listH = new Regex(";").h(string);
                        boolean zIsEmpty = listH.isEmpty();
                        List listC1 = EmptyList.f;
                        if (!zIsEmpty) {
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
                        } else {
                            listC0 = listC1;
                            break;
                        }
                        BluetoothTuningInfo bluetoothTuningInfo = new BluetoothTuningInfo(((String[]) listC0.toArray(new String[0]))[0]);
                        String str12 = bluetoothTuningInfo.d;
                        if (str12 == null || str12.length() == 0) {
                            str2 = "need_dolby_tuning_state_update";
                            str3 = "tws_tuning_info";
                            str4 = "content://com.dolby.daxservice.dolbyprovider/9/tws_tuning_info";
                            z2 = false;
                            z3 = true;
                        } else {
                            AssetManager assets = context.getAssets();
                            assets.getClass();
                            HashMap map = new HashMap();
                            try {
                                String str13 = bluetoothTuningInfo.d;
                                str13.getClass();
                                map = dolbyTuningController.c(assets, str13);
                            } catch (Exception e) {
                                e.printStackTrace();
                            }
                            if (map.size() > 0) {
                                HashMap map2 = new HashMap();
                                List listH2 = new Regex(";").h(string);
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
                                HashSet hashSet = new HashSet();
                                int length = strArr.length;
                                z2 = false;
                                while (i2 < length) {
                                    boolean z5 = z4;
                                    String[] strArr2 = strArr;
                                    BluetoothTuningInfo bluetoothTuningInfo2 = new BluetoothTuningInfo(strArr[i2]);
                                    String str14 = bluetoothTuningInfo2.a;
                                    str14.getClass();
                                    if (str14.length() != 0) {
                                        map2.put(bluetoothTuningInfo2.a, bluetoothTuningInfo2);
                                        hashSet.add(Integer.valueOf(bluetoothTuningInfo2.b));
                                    }
                                    i2++;
                                    strArr = strArr2;
                                    z4 = z5;
                                }
                                z3 = z4;
                                StringBuilder sb = new StringBuilder();
                                Iterator it2 = map.entrySet().iterator();
                                while (it2.hasNext()) {
                                    Map.Entry entry = (Map.Entry) it2.next();
                                    String str15 = (String) entry.getKey();
                                    BluetoothTuningInfo bluetoothTuningInfo3 = (BluetoothTuningInfo) entry.getValue();
                                    map2 = map2;
                                    BluetoothTuningInfo bluetoothTuningInfo4 = (BluetoothTuningInfo) map2.get(str15);
                                    if (bluetoothTuningInfo4 != null) {
                                        str7 = str11;
                                        StringBuilder sb2 = new StringBuilder();
                                        sb2.append(bluetoothTuningInfo4);
                                        it = it2;
                                        sb2.append(" vs ");
                                        sb2.append(bluetoothTuningInfo3);
                                        Log.d(str8, sb2.toString());
                                        if (Intrinsics.a(bluetoothTuningInfo3 != null ? bluetoothTuningInfo3.d : null, bluetoothTuningInfo4.d)) {
                                            if (bluetoothTuningInfo3 == null || bluetoothTuningInfo3.b != bluetoothTuningInfo4.b) {
                                                str5 = str9;
                                                str6 = str10;
                                            } else {
                                                int i3 = bluetoothTuningInfo3.c;
                                                int i4 = bluetoothTuningInfo4.c;
                                                if (i3 > i4) {
                                                    str5 = str9;
                                                    str6 = str10;
                                                    StringBuilder sbQ = e3.q("Upgrade for ", i4, str15, ":", " > ");
                                                    sbQ.append(i3);
                                                    Log.d(str8, sbQ.toString());
                                                    sb.append(bluetoothTuningInfo3.f);
                                                    sb.append(";");
                                                }
                                            }
                                        }
                                        it2 = it;
                                        str11 = str7;
                                    } else {
                                        str5 = str9;
                                        str6 = str10;
                                        str7 = str11;
                                        it = it2;
                                        if (!CollectionsKt.p(hashSet, bluetoothTuningInfo3 != null ? Integer.valueOf(bluetoothTuningInfo3.b) : null)) {
                                            if (Intrinsics.a(bluetoothTuningInfo3 != null ? bluetoothTuningInfo3.d : null, ((BluetoothTuningInfo) ((Map.Entry) map2.entrySet().iterator().next()).getValue()).d)) {
                                                Log.d(str8, "Add new for " + bluetoothTuningInfo3);
                                                sb.append(bluetoothTuningInfo3 != null ? bluetoothTuningInfo3.f : null);
                                                sb.append(";");
                                            }
                                        }
                                    }
                                    it2 = it;
                                    str11 = str7;
                                    str9 = str5;
                                    str10 = str6;
                                }
                                str2 = str9;
                                str3 = str10;
                                str4 = str11;
                                String string2 = sb.toString();
                                Log.d(str8, "Got tws tuning info from DaxService:\n" + string + "\nGot filter file list:\n" + string2);
                                if (string2.length() > 0) {
                                    Intent intent = new Intent();
                                    intent.setPackage("com.dolby.daxservice");
                                    intent.setAction("com.dolby.intent.action.SEND_TUNING_FILE");
                                    intent.putExtra("uuidsFile", "uuids.xml");
                                    intent.putExtra("fileList", string2);
                                    intent.putExtra("uriHeader", "content://com.motorola.motobuds.tuning.provider/");
                                    context.sendBroadcast(intent, "com.dolby.permission.SEND_TUNING_FILE");
                                    DolbyTuningController.e = z3;
                                    Log.d(str8, e3.m("Got tws tuning info from DaxService:\n", string, "\nGot filter file list:\n", string2, "\nBroadcast sent to DaxService\n"));
                                    dolbyTuningController.c = string;
                                } else {
                                    Log.d(str8, "No update needed for provided xml files");
                                }
                            } else {
                                str2 = "need_dolby_tuning_state_update";
                                str3 = "tws_tuning_info";
                                str4 = "content://com.dolby.daxservice.dolbyprovider/9/tws_tuning_info";
                                z2 = false;
                                z3 = true;
                                if (map.size() == 0) {
                                    Log.w(str8, "xml files parsed data is null files under assets FAILED!");
                                    DolbyTuningController.f = true;
                                }
                            }
                        }
                    }
                    r6 = z3;
                }
                this.j = r6;
                if (DelayKt.b(3000L, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                str = "need_dolby_tuning_state_update";
                if (State.c(context) < 9) {
                    Log.d(str8, "dolby version is " + State.c(context) + " setting the setNeedDolby to true");
                    z = true;
                    dolbyTuningController.b().f().edit().putBoolean(str, true).apply();
                } else {
                    z = true;
                    Log.d(str8, "no tuning update required");
                }
            }
            Log.d(str8, "Process complete dolby version is " + State.c(context) + " isAppUpdated() " + dolbyTuningController.b().i() + " isTuningNeeded " + dolbyTuningController.b().f().getBoolean(str, z));
            dolbyTuningController.b().f().edit().putInt("app_version", 20010128).apply();
            return Unit.a;
        }
        if (i != 1) {
            j.m("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.b(obj);
        str2 = "need_dolby_tuning_state_update";
        str3 = "tws_tuning_info";
        str4 = "content://com.dolby.daxservice.dolbyprovider/9/tws_tuning_info";
        z2 = false;
        Cursor cursorQuery2 = context.getContentResolver().query(Uri.parse(str4), null, null, null, null);
        if (cursorQuery2 != null) {
            try {
                if (cursorQuery2.getCount() == 1) {
                    cursorQuery2.moveToNext();
                    int columnIndex2 = cursorQuery2.getColumnIndex(str3);
                    if (columnIndex2 >= 0) {
                        String string3 = cursorQuery2.getString(columnIndex2);
                        String str16 = dolbyTuningController.c;
                        string3.getClass();
                        String strA = DolbyTuningController.a(str16, string3);
                        if (strA.length() == 0) {
                            strA = "No update";
                        }
                        Log.d(str8, "Re-got tws tuning info from DaxService:\n" + string3 + "\n" + strA);
                    }
                }
                DolbyTuningController.e = z2;
                cursorQuery2.close();
            } catch (Throwable th2) {
                DolbyTuningController.e = z2;
                cursorQuery2.close();
                throw th2;
            }
        }
        if (DolbyTuningController.f) {
            Log.d(str8, "Dolby content provider not working or Failed to update");
            str = str2;
            dolbyTuningController.b().f().edit().putBoolean(str, true).apply();
            DolbyTuningController.f = z2;
        } else {
            str = str2;
            dolbyTuningController.b().f().edit().putBoolean(str, z2).apply();
        }
        z = true;
        Log.d(str8, "Process complete dolby version is " + State.c(context) + " isAppUpdated() " + dolbyTuningController.b().i() + " isTuningNeeded " + dolbyTuningController.b().f().getBoolean(str, z));
        dolbyTuningController.b().f().edit().putInt("app_version", 20010128).apply();
        return Unit.a;
    }
}
