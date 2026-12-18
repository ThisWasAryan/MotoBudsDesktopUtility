package com.motorola.motobuds.ui.fragment;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.SharedPreferences;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleCoroutineScopeImpl;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.navigation.fragment.FragmentKt;
import com.google.gson.Gson;
import com.moto.smartconnect.iot.provider.IotProviderUtils;
import com.motorola.buds.core.BudsCore;
import com.motorola.buds.core.database.entities.HardwareDetails;
import com.motorola.buds.core.firmware.FirmwareController;
import com.motorola.buds.core.firmware.FirmwareDevice;
import com.motorola.buds.core.firmware.FirmwareUpgradeData;
import com.motorola.motobuds.R;
import com.motorola.motobuds.common.AssetManagerUtil;
import com.motorola.motobuds.common.ConnectionState;
import com.motorola.motobuds.common.MotoBudsModel;
import com.motorola.motobuds.common.MotoBudsPreferencesManager;
import com.motorola.motobuds.common.Utils;
import com.motorola.motobuds.databinding.FragmentBudsDetailsBinding;
import com.motorola.motobuds.features.BudsFeature;
import com.motorola.motobuds.features.BudsFeatureManager;
import com.motorola.motobuds.iotsdk.provider.IotDeviceProvider;
import com.motorola.motobuds.metrics.MetricsUtils;
import defpackage.a3;
import defpackage.j;
import defpackage.z2;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.scheduling.DefaultIoScheduler;
import kotlinx.coroutines.scheduling.DefaultScheduler;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class d implements Function1 {
    public final /* synthetic */ int f;
    public final /* synthetic */ BaseFragment g;

    public /* synthetic */ d(BaseFragment baseFragment, int i) {
        this.f = i;
        this.g = baseFragment;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object i(Object obj) {
        int i;
        int iLastIndexOf;
        String string;
        ContentResolver contentResolver;
        int i2 = this.f;
        Unit unit = Unit.a;
        BaseFragment baseFragment = this.g;
        switch (i2) {
            case 0:
                BudsDetailFragment budsDetailFragment = (BudsDetailFragment) baseFragment;
                Boolean bool = (Boolean) obj;
                String str = BudsDetailFragment.Q0;
                Log.d(str, "setupDeviceConnection: Fetch: " + bool);
                if (bool.booleanValue()) {
                    Map mapQ = budsDetailFragment.A0().q();
                    Map mapO = budsDetailFragment.A0().o();
                    HardwareDetails hardwareDetails = budsDetailFragment.B0().e1;
                    String leftSerialNum = hardwareDetails != null ? hardwareDetails.getLeftSerialNum() : null;
                    String str2 = (leftSerialNum == null || leftSerialNum.length() == 0) ? null : leftSerialNum;
                    String str3 = (String) budsDetailFragment.B0().n1.g;
                    String str4 = (String) budsDetailFragment.B0().p1.g;
                    if (str3 != null && !StringsKt.B(str3) && str2 != null && !StringsKt.B(str2) && str4 != null && !StringsKt.B(str4)) {
                        if (budsDetailFragment.y0().j(str3, str4) && budsDetailFragment.A0().f().getBoolean("nps_survey_allowed", false) && !Intrinsics.a(mapQ.get(budsDetailFragment.x0().a), Boolean.TRUE)) {
                            String string2 = budsDetailFragment.A0().f().getString("user_nps_email", "");
                            if (string2 != null) {
                                String strA = budsDetailFragment.y0().a(str3, str4);
                                String str5 = MetricsUtils.a;
                                MetricsUtils.c(budsDetailFragment.d0(), strA, string2, str3, str2, budsDetailFragment.x0().a, str4, budsDetailFragment.B0().f1);
                            }
                            budsDetailFragment.A0().A(budsDetailFragment.x0().a);
                        }
                        if (budsDetailFragment.A0().f().getBoolean("data_collection_state", false)) {
                            Object obj2 = mapO.get(budsDetailFragment.x0().a);
                            Boolean bool2 = Boolean.TRUE;
                            if (!Intrinsics.a(obj2, bool2)) {
                                String strA2 = budsDetailFragment.y0().a(str3, str4);
                                String str6 = MetricsUtils.a;
                                budsDetailFragment.d0();
                                int i3 = budsDetailFragment.B0().f1;
                                String str7 = budsDetailFragment.x0().a;
                                BudsCore.Companion.a().a().e(str2, i3, str3, str4, strA2);
                                Log.d(MetricsUtils.a, "Activation data delegated to BudsCore.metricsManager");
                                MotoBudsPreferencesManager motoBudsPreferencesManagerA0 = budsDetailFragment.A0();
                                String str8 = budsDetailFragment.x0().a;
                                Map mapO2 = motoBudsPreferencesManagerA0.o();
                                mapO2.put(str8, bool2);
                                motoBudsPreferencesManagerA0.f().edit().putString("activation_data_state_pref", new Gson().g(mapO2)).apply();
                            }
                        }
                    }
                    budsDetailFragment.F0(true);
                    budsDetailFragment.N0(ConnectionState.f);
                    budsDetailFragment.C0(true);
                    MotoBudsPreferencesManager motoBudsPreferencesManagerA1 = budsDetailFragment.A0();
                    String str9 = budsDetailFragment.x0().a;
                    Set<String> stringSet = motoBudsPreferencesManagerA1.f().getStringSet("device_is_paired_from_in_app", new LinkedHashSet());
                    if (stringSet == null) {
                        stringSet = new LinkedHashSet<>();
                    }
                    HashSet hashSet = new HashSet(stringSet);
                    if (hashSet.remove(str9)) {
                        SharedPreferences.Editor editorEdit = motoBudsPreferencesManagerA1.f().edit();
                        editorEdit.putStringSet("device_is_paired_from_in_app", hashSet);
                        editorEdit.apply();
                    }
                    FirmwareDevice firmwareDevice = budsDetailFragment.B0().S0;
                    if (firmwareDevice != null) {
                        if (budsDetailFragment.B0().R0) {
                            FirmwareUpgradeData firmwareUpgradeData = budsDetailFragment.B0().d1;
                            if (firmwareUpgradeData != null) {
                                budsDetailFragment.M0(firmwareUpgradeData, true);
                            }
                        } else {
                            FirmwareController firmwareController = budsDetailFragment.w0;
                            if (firmwareController == null) {
                                Intrinsics.f("mFirmwareController");
                                throw null;
                            }
                            firmwareController.d(budsDetailFragment.P0);
                            if (budsDetailFragment.A0().m(budsDetailFragment.x0().a)) {
                                Log.d(str, "setupDeviceConnection: Checking firmware available");
                                FirmwareController firmwareController2 = budsDetailFragment.w0;
                                if (firmwareController2 == null) {
                                    Intrinsics.f("mFirmwareController");
                                    throw null;
                                }
                                firmwareController2.f(firmwareDevice, false);
                            }
                        }
                    }
                    ContentValues contentValues = new ContentValues();
                    String strValueOf = String.valueOf(budsDetailFragment.B0().n1.g);
                    try {
                        i = Integer.parseInt(String.valueOf(budsDetailFragment.B0().p1.g));
                        break;
                    } catch (NumberFormatException unused) {
                        i = 0;
                    }
                    AssetManagerUtil assetManagerUtil = AssetManagerUtil.a;
                    Set set = Utils.a;
                    AssetManagerUtil.MODEL model = AssetManagerUtil.MODEL.e;
                    String strH = AssetManagerUtil.h(AssetManagerUtil.MODEL.Companion.b(strValueOf, 6, null), i, AssetManagerUtil.IMAGE.CASE_OPEN_BUDS);
                    if (TextUtils.isEmpty("com.motorola.motobuds.iotsdk.provider") || TextUtils.isEmpty(strH)) {
                        j.x("Invalid authority or fileName!");
                    } else if (!strH.startsWith("/")) {
                        iLastIndexOf = strH.lastIndexOf(".");
                        if (iLastIndexOf != -1 || iLastIndexOf == 0 || iLastIndexOf == strH.length() - 1) {
                            j.x("Invalid fileName!");
                        } else {
                            String string3 = new Uri.Builder().scheme("content").authority("com.motorola.motobuds.iotsdk.provider").appendPath("image").appendPath(strH).build().toString();
                            String strA3 = IotProviderUtils.a(budsDetailFragment.w().getResourcePackageName(R.drawable.case_icon), "case_icon");
                            MotoBudsModel.Companion companion = MotoBudsModel.i;
                            Pair pair = strValueOf.equals("XT2545-1") ? new Pair(Integer.valueOf(R.drawable.oboe_left_bud_icon), "oboe_left_bud_icon") : new Pair(Integer.valueOf(R.drawable.left_bud_icon), "left_bud_icon");
                            String strA4 = IotProviderUtils.a(budsDetailFragment.w().getResourcePackageName(((Number) pair.f).intValue()), (String) pair.g);
                            Pair pair2 = strValueOf.equals("XT2545-1") ? new Pair(Integer.valueOf(R.drawable.oboe_right_bud_icon), "oboe_right_bud_icon") : new Pair(Integer.valueOf(R.drawable.right_bud_icon), "right_bud_icon");
                            String strA5 = IotProviderUtils.a(budsDetailFragment.w().getResourcePackageName(((Number) pair2.f).intValue()), (String) pair2.g);
                            contentValues.put("address", budsDetailFragment.B0().B().getAddress());
                            contentValues.put("model_Id", String.valueOf(budsDetailFragment.B0().n1.g));
                            contentValues.put("color", String.valueOf(i));
                            contentValues.put("image", string3);
                            contentValues.put("battery_icon", strA3);
                            contentValues.put("ui_style", (Integer) 1);
                            contentValues.put("template", (Integer) 2);
                            contentValues.put("text3", strA4);
                            contentValues.put("text4", strA5);
                            contentValues.put("title", (String) budsDetailFragment.B0().u.d());
                            contentValues.put("status", "CONNECTED");
                            Integer num = (Integer) budsDetailFragment.B0().F.d();
                            contentValues.put("battery_level", num != null ? String.valueOf(num.intValue()) : null);
                            contentValues.put("intent_type", "com.motorola.mobiledesktop.iot.INTENT_TYPE_ACTIVITY");
                            contentValues.put("intent_action", "android.intent.action.MAIN");
                            FragmentActivity fragmentActivityE = budsDetailFragment.e();
                            contentValues.put("intent_package", fragmentActivityE != null ? fragmentActivityE.getPackageName() : null);
                            FragmentActivity fragmentActivityE2 = budsDetailFragment.e();
                            contentValues.put("intent_class", fragmentActivityE2 != null ? fragmentActivityE2.getClass().getName() : null);
                            contentValues.put("extra_type", "com.motorola.mobiledesktop.iot.EXTRA_TYPE_STRING");
                            contentValues.put("extra_key", "mac_address");
                            contentValues.put("extra_value", budsDetailFragment.B0().B().getAddress());
                            Integer num2 = (Integer) budsDetailFragment.B0().G.d();
                            contentValues.put("text1", num2 != null ? String.valueOf(num2.intValue()) : null);
                            Integer num3 = (Integer) budsDetailFragment.B0().H.d();
                            contentValues.put("text2", num3 != null ? String.valueOf(num3.intValue()) : null);
                            FragmentActivity fragmentActivityE3 = budsDetailFragment.e();
                            Uri uriInsert = (fragmentActivityE3 == null || (contentResolver = fragmentActivityE3.getContentResolver()) == null) ? null : contentResolver.insert(IotDeviceProvider.h, contentValues);
                            if (uriInsert == null || (string = uriInsert.toString()) == null) {
                                string = "NULL";
                            }
                            Log.d(str, "Insert new uri = ".concat(string));
                        }
                    } else if (strH.length() != 1) {
                        strH = strH.substring(1);
                        iLastIndexOf = strH.lastIndexOf(".");
                        if (iLastIndexOf != -1) {
                        }
                        j.x("Invalid fileName!");
                    } else {
                        j.x("Invalid fileName!");
                    }
                    return null;
                }
                if (budsDetailFragment.y0().f(budsDetailFragment.z0(), BudsFeature.CRYSTAL_TALK, null)) {
                    budsDetailFragment.B0().x0.e(budsDetailFragment.A(), new BudsDetailFragment$sam$androidx_lifecycle_Observer$0(new z2(budsDetailFragment, 20)));
                } else {
                    ViewDataBinding viewDataBinding = budsDetailFragment.l0;
                    viewDataBinding.getClass();
                    ((FragmentBudsDetailsBinding) viewDataBinding).E.J.setVisibility(8);
                    ViewDataBinding viewDataBinding2 = budsDetailFragment.l0;
                    viewDataBinding2.getClass();
                    ((FragmentBudsDetailsBinding) viewDataBinding2).E.E.setVisibility(8);
                }
                ViewDataBinding viewDataBinding3 = budsDetailFragment.l0;
                viewDataBinding3.getClass();
                AppCompatImageView appCompatImageView = ((FragmentBudsDetailsBinding) viewDataBinding3).C.B.Q;
                BudsFeatureManager budsFeatureManagerY0 = budsDetailFragment.y0();
                String str10 = (String) budsDetailFragment.B0().n1.g;
                appCompatImageView.setVisibility(budsFeatureManagerY0.k(str10 != null ? str10 : "") ? 0 : 8);
                ViewDataBinding viewDataBinding4 = budsDetailFragment.l0;
                viewDataBinding4.getClass();
                ((FragmentBudsDetailsBinding) viewDataBinding4).E.D.setOnClickListener(new a3(budsDetailFragment, 7));
                return unit;
            case 1:
                BudsDetailFragment budsDetailFragment2 = (BudsDetailFragment) baseFragment;
                Boolean bool3 = (Boolean) obj;
                Log.d(BudsDetailFragment.Q0, "setupDeviceConnection: disconnected: " + bool3);
                if (bool3.booleanValue()) {
                    budsDetailFragment2.F0(false);
                    budsDetailFragment2.C0(false);
                    budsDetailFragment2.N0(ConnectionState.h);
                    LifecycleCoroutineScopeImpl lifecycleCoroutineScopeImplA = LifecycleOwnerKt.a(budsDetailFragment2);
                    DefaultScheduler defaultScheduler = Dispatchers.a;
                    BuildersKt.c(lifecycleCoroutineScopeImplA, DefaultIoScheduler.h, null, new BudsDetailFragment$setupDeviceConnection$4$1(budsDetailFragment2, null), 2);
                }
                return unit;
            default:
                DashboardFragment dashboardFragment = (DashboardFragment) baseFragment;
                List list = (List) obj;
                String str11 = DashboardFragment.v0;
                list.getClass();
                if (!list.isEmpty()) {
                    Set set2 = Utils.a;
                    Utils.D(FragmentKt.a(dashboardFragment), new DashboardFragmentDirections.ActionLaunchDeviceList());
                }
                return unit;
        }
    }
}
