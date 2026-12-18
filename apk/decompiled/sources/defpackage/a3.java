package defpackage;

import android.app.Dialog;
import android.app.PendingIntent;
import android.appwidget.AppWidgetManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Toast;
import androidx.databinding.ViewDataBinding;
import androidx.datastore.preferences.protobuf.DescriptorProtos;
import androidx.lifecycle.MutableLiveData;
import androidx.navigation.ActionOnlyNavDirections;
import androidx.navigation.fragment.FragmentKt;
import com.motorola.buds.core.metrics.Attributes;
import com.motorola.motobuds.R;
import com.motorola.motobuds.common.DeviceStateTracker;
import com.motorola.motobuds.common.Logger;
import com.motorola.motobuds.common.MotoBudsPreferencesManager;
import com.motorola.motobuds.common.Utils;
import com.motorola.motobuds.databinding.FragmentBudsDetailsBinding;
import com.motorola.motobuds.features.BudsFeature;
import com.motorola.motobuds.layouts.CustomSwitchPreference;
import com.motorola.motobuds.provider.CrystalTalkStatusProvider;
import com.motorola.motobuds.ui.dialog.AdaptiveAlertDialog;
import com.motorola.motobuds.ui.fragment.BudsDetailFragment;
import com.motorola.motobuds.ui.fragment.EarCanalTestDialog;
import com.motorola.motobuds.viewmodel.BudsActivityViewModel;
import com.motorola.motobuds.viewmodel.BudsDetailedInfoViewModel;
import com.motorola.motobuds.widget.BudsResizeWidgetProvider;
import java.util.HashSet;
import java.util.Set;
import kotlin.collections.EmptySet;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.MutableStateFlow;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class a3 implements View.OnClickListener {
    public final /* synthetic */ int f;
    public final /* synthetic */ BudsDetailFragment g;

    public /* synthetic */ a3(BudsDetailFragment budsDetailFragment, int i) {
        this.f = i;
        this.g = budsDetailFragment;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        EarCanalTestDialog earCanalTestDialogA;
        int i = this.f;
        Set<String> set = EmptySet.f;
        BudsDetailFragment budsDetailFragment = this.g;
        switch (i) {
            case 0:
                String str = BudsDetailFragment.Q0;
                if (view instanceof CustomSwitchPreference) {
                    CustomSwitchPreference customSwitchPreference = (CustomSwitchPreference) view;
                    if (!customSwitchPreference.isChecked()) {
                        Log.d(BudsDetailFragment.Q0, "Turn OFF adaptive hearing");
                        budsDetailFragment.B0().S(0);
                    } else {
                        customSwitchPreference.setChecked(false);
                        if (Intrinsics.a(budsDetailFragment.B0().z.d(), Boolean.TRUE)) {
                            earCanalTestDialogA = EarCanalTestDialog.Companion.a(2);
                        } else if (Intrinsics.a(budsDetailFragment.B0().h0.d(), Boolean.FALSE)) {
                            earCanalTestDialogA = EarCanalTestDialog.Companion.a(8);
                        } else if (new DeviceStateTracker(budsDetailFragment.d0()).a()) {
                            earCanalTestDialogA = EarCanalTestDialog.Companion.a(10);
                        } else {
                            earCanalTestDialogA = new DeviceStateTracker(budsDetailFragment.d0()).b() ? EarCanalTestDialog.Companion.a(9) : EarCanalTestDialog.Companion.a(3);
                        }
                        budsDetailFragment.z0 = earCanalTestDialogA;
                        earCanalTestDialogA.n0 = false;
                        Dialog dialog = earCanalTestDialogA.s0;
                        if (dialog != null) {
                            dialog.setCancelable(false);
                        }
                        EarCanalTestDialog earCanalTestDialog = budsDetailFragment.z0;
                        if (earCanalTestDialog != null) {
                            earCanalTestDialog.s0(budsDetailFragment.r(), "EarCanalTestDialog");
                        }
                    }
                }
                break;
            case 1:
                String str2 = BudsDetailFragment.Q0;
                if (view instanceof CustomSwitchPreference) {
                    boolean zF = budsDetailFragment.y0().f(budsDetailFragment.z0(), BudsFeature.AI, null);
                    CustomSwitchPreference customSwitchPreference2 = (CustomSwitchPreference) view;
                    if (customSwitchPreference2.isChecked() && Intrinsics.a(budsDetailFragment.B0().v0.d(), Boolean.TRUE)) {
                        customSwitchPreference2.setChecked(false);
                        Context contextS = budsDetailFragment.s();
                        Toast.makeText(contextS != null ? contextS.getApplicationContext() : null, budsDetailFragment.x(R.string.le_audio_enable_caution_message), 1).show();
                    } else if (customSwitchPreference2.isChecked() && zF && (Intrinsics.a(budsDetailFragment.B0().y0.d(), Boolean.TRUE) || budsDetailFragment.B0().G() == 15)) {
                        budsDetailFragment.s0(BudsActivityViewModel.DialogType.k);
                    } else {
                        budsDetailFragment.B0().a0(customSwitchPreference2.isChecked());
                    }
                }
                break;
            case 2:
                String str3 = BudsDetailFragment.Q0;
                if (view instanceof CustomSwitchPreference) {
                    boolean zIsChecked = ((CustomSwitchPreference) view).isChecked();
                    e3.A("CaseRecordingButton: Switch clicked. isChecked=", BudsDetailFragment.Q0, zIsChecked);
                    if (!zIsChecked) {
                        budsDetailFragment.H0(zIsChecked);
                    } else if (!Intrinsics.a(budsDetailFragment.B0().e0.d(), Boolean.TRUE)) {
                        budsDetailFragment.I0(zIsChecked);
                    } else {
                        budsDetailFragment.s0(BudsActivityViewModel.DialogType.l);
                    }
                }
                break;
            case 3:
                AdaptiveAlertDialog adaptiveAlertDialog = budsDetailFragment.A0;
                if (adaptiveAlertDialog != null) {
                    adaptiveAlertDialog.b();
                }
                Context contextD0 = budsDetailFragment.d0();
                AdaptiveAlertDialog.Builder builder = new AdaptiveAlertDialog.Builder(contextD0);
                builder.b = contextD0.getString(R.string.maximum_volume_protection_info_dialog_title);
                builder.c = contextD0.getString(R.string.maximum_volume_protection_info_dialog_message);
                y2 y2Var = new y2(budsDetailFragment, 6);
                builder.g = contextD0.getString(R.string.got_it_text);
                builder.k = y2Var;
                builder.m = new y2(budsDetailFragment, 7);
                builder.i = true;
                budsDetailFragment.A0 = builder.a();
                break;
            case 4:
                String str4 = BudsDetailFragment.Q0;
                ViewDataBinding viewDataBinding = budsDetailFragment.l0;
                viewDataBinding.getClass();
                boolean zIsChecked2 = ((FragmentBudsDetailsBinding) viewDataBinding).z.N.isChecked();
                boolean z = !zIsChecked2;
                BudsDetailedInfoViewModel budsDetailedInfoViewModelB0 = budsDetailFragment.B0();
                String str5 = BudsDetailedInfoViewModel.D1;
                e3.A("onMaximumVolumeProtectionToggled: ", str5, z);
                MutableLiveData mutableLiveData = budsDetailedInfoViewModelB0.H0;
                if (!Intrinsics.a(mutableLiveData.d(), Boolean.valueOf(z))) {
                    if (e3.c(budsDetailedInfoViewModelB0, budsDetailedInfoViewModelB0.E(), 39, z ? 1 : 0) == 0) {
                        Log.d(str5, "MaximumVolumeProtection Toggle turned to " + z + " successfully");
                        mutableLiveData.i(Boolean.valueOf(z));
                        budsDetailedInfoViewModelB0.R(Attributes.N0, z ? 1 : 0);
                    } else {
                        Log.e(str5, "failed to set MaximumVolumeProtection Toggle to " + z);
                        mutableLiveData.i(Boolean.valueOf(zIsChecked2));
                    }
                }
                if (zIsChecked2) {
                    Toast.makeText(budsDetailFragment.d0().getApplicationContext(), R.string.max_volume_protection_disabled_toast, 0).show();
                }
                break;
            case 5:
                String str6 = BudsDetailFragment.Q0;
                ViewDataBinding viewDataBinding2 = budsDetailFragment.l0;
                viewDataBinding2.getClass();
                boolean zIsChecked3 = ((FragmentBudsDetailsBinding) viewDataBinding2).z.M.isChecked();
                boolean z2 = !zIsChecked3;
                BudsDetailedInfoViewModel budsDetailedInfoViewModelB1 = budsDetailFragment.B0();
                String str7 = BudsDetailedInfoViewModel.D1;
                e3.A("onBoostVoiceStronglyToggled: ", str7, z2);
                MutableLiveData mutableLiveData2 = budsDetailedInfoViewModelB1.I0;
                if (!Intrinsics.a(mutableLiveData2.d(), Boolean.valueOf(z2))) {
                    if (e3.c(budsDetailedInfoViewModelB1, budsDetailedInfoViewModelB1.E(), 40, z2 ? 1 : 0) != 0) {
                        Log.e(str7, "failed to set BoostVoiceStrongly Toggle to " + z2);
                        mutableLiveData2.i(Boolean.valueOf(zIsChecked3));
                    } else {
                        Log.d(str7, "BoostVoiceStrongly Toggle turned to " + z2 + " successfully");
                        mutableLiveData2.i(Boolean.valueOf(z2));
                        budsDetailedInfoViewModelB1.R(Attributes.M0, z2 ? 1 : 0);
                    }
                    break;
                }
                break;
            case 6:
                String str8 = BudsDetailFragment.Q0;
                if (view instanceof CustomSwitchPreference) {
                    BudsDetailedInfoViewModel budsDetailedInfoViewModelB2 = budsDetailFragment.B0();
                    boolean zIsChecked4 = ((CustomSwitchPreference) view).isChecked();
                    String str9 = BudsDetailedInfoViewModel.D1;
                    e3.A("onConversationAwarenessToggled: ", str9, zIsChecked4);
                    MutableLiveData mutableLiveData3 = budsDetailedInfoViewModelB2.J0;
                    if (!Intrinsics.a(mutableLiveData3.d(), Boolean.valueOf(zIsChecked4))) {
                        if (e3.c(budsDetailedInfoViewModelB2, budsDetailedInfoViewModelB2.E(), 41, zIsChecked4 ? 1 : 0) != 0) {
                            Log.e(str9, "failed to set ConversationAwareness Toggle to " + zIsChecked4);
                            mutableLiveData3.i(Boolean.valueOf(!zIsChecked4));
                        } else {
                            Log.d(str9, "ConversationAwareness Toggle turned to " + zIsChecked4 + " successfully");
                            mutableLiveData3.i(Boolean.valueOf(zIsChecked4));
                            budsDetailedInfoViewModelB2.R(Attributes.L0, zIsChecked4 ? 1 : 0);
                        }
                        break;
                    }
                }
                break;
            case 7:
                String str10 = BudsDetailFragment.Q0;
                ActionOnlyNavDirections actionOnlyNavDirections = new ActionOnlyNavDirections(R.id.action_launch_case_recording_fragment);
                Set set2 = Utils.a;
                Utils.D(FragmentKt.a(budsDetailFragment), actionOnlyNavDirections);
                break;
            case 8:
                String str11 = BudsDetailFragment.Q0;
                ViewDataBinding viewDataBinding3 = budsDetailFragment.l0;
                viewDataBinding3.getClass();
                if (Intrinsics.a(((FragmentBudsDetailsBinding) viewDataBinding3).J, Boolean.TRUE)) {
                    budsDetailFragment.J0 = true;
                    Context contextD1 = budsDetailFragment.d0();
                    AppWidgetManager appWidgetManager = (AppWidgetManager) contextD1.getSystemService(AppWidgetManager.class);
                    boolean z3 = Logger.a;
                    Log.d(Logger.Companion.a(), "requesting PinAppWidget");
                    Intent intent = new Intent(contextD1, (Class<?>) BudsResizeWidgetProvider.class);
                    intent.setAction("motorola.appwidget.action.APPWIDGET_ADDED_FEEDBACK");
                    appWidgetManager.requestPinAppWidget(new ComponentName(contextD1, (Class<?>) BudsResizeWidgetProvider.class), new Bundle(), PendingIntent.getBroadcast(contextD1, 0, intent, 167772160));
                }
                break;
            case 9:
                String str12 = BudsDetailFragment.Q0;
                if (view instanceof CustomSwitchPreference) {
                    CustomSwitchPreference customSwitchPreference3 = (CustomSwitchPreference) view;
                    budsDetailFragment.A0().u(budsDetailFragment.x0().a, customSwitchPreference3.isChecked());
                    boolean zIsChecked5 = customSwitchPreference3.isChecked();
                    Log.d(BudsDetailFragment.Q0, "setCrystalTalkAi: toggle=" + zIsChecked5);
                    Context contextS2 = budsDetailFragment.s();
                    if (contextS2 != null) {
                        CrystalTalkStatusProvider crystalTalkStatusProvider = budsDetailFragment.K0;
                        String str13 = budsDetailFragment.x0().a;
                        crystalTalkStatusProvider.getClass();
                        CrystalTalkStatusProvider.a(contextS2, str13, zIsChecked5);
                    }
                }
                break;
            case 10:
                String str14 = BudsDetailFragment.Q0;
                BudsActivityViewModel.u(budsDetailFragment.o0(), BudsActivityViewModel.DialogType.g);
                break;
            case 11:
                String str15 = BudsDetailFragment.Q0;
                ViewDataBinding viewDataBinding4 = budsDetailFragment.l0;
                viewDataBinding4.getClass();
                if (Intrinsics.a(((FragmentBudsDetailsBinding) viewDataBinding4).J, Boolean.TRUE)) {
                    FragmentKt.a(budsDetailFragment).c(R.id.fragment_ambient_sound, null, null);
                }
                break;
            case 12:
                String str16 = BudsDetailFragment.Q0;
                ViewDataBinding viewDataBinding5 = budsDetailFragment.l0;
                viewDataBinding5.getClass();
                if (Intrinsics.a(((FragmentBudsDetailsBinding) viewDataBinding5).J, Boolean.TRUE)) {
                    FragmentKt.a(budsDetailFragment).c(R.id.fragment_audio_sharer, null, null);
                }
                break;
            case 13:
                budsDetailFragment.I0 = true;
                budsDetailFragment.K0(budsDetailFragment.u0());
                break;
            case DescriptorProtos.FileDescriptorProto.EDITION_FIELD_NUMBER /* 14 */:
                MotoBudsPreferencesManager motoBudsPreferencesManagerA0 = budsDetailFragment.A0();
                String str17 = budsDetailFragment.x0().a;
                Set<String> stringSet = motoBudsPreferencesManagerA0.f().getStringSet("gesture_note_banner_dismissed", null);
                if (stringSet != null) {
                    set = stringSet;
                }
                HashSet hashSet = new HashSet(set);
                hashSet.add(str17);
                SharedPreferences.Editor editorEdit = motoBudsPreferencesManagerA0.f().edit();
                editorEdit.putStringSet("gesture_note_banner_dismissed", hashSet);
                editorEdit.apply();
                budsDetailFragment.K0(budsDetailFragment.u0());
                break;
            case DescriptorProtos.FieldOptions.UNVERIFIED_LAZY_FIELD_NUMBER /* 15 */:
                MotoBudsPreferencesManager motoBudsPreferencesManagerA1 = budsDetailFragment.A0();
                String str18 = budsDetailFragment.x0().a;
                Set<String> stringSet2 = motoBudsPreferencesManagerA1.f().getStringSet("cdm_permission_banner_dismissed", null);
                if (stringSet2 != null) {
                    set = stringSet2;
                }
                HashSet hashSet2 = new HashSet(set);
                hashSet2.add(str18);
                SharedPreferences.Editor editorEdit2 = motoBudsPreferencesManagerA1.f().edit();
                editorEdit2.putStringSet("cdm_permission_banner_dismissed", hashSet2);
                editorEdit2.apply();
                budsDetailFragment.K0(budsDetailFragment.u0());
                break;
            case 16:
                String str19 = BudsDetailFragment.Q0;
                BudsDetailedInfoViewModel budsDetailedInfoViewModelB3 = budsDetailFragment.B0();
                MutableStateFlow mutableStateFlow = budsDetailedInfoViewModelB3.w1;
                Boolean bool = Boolean.FALSE;
                mutableStateFlow.setValue(bool);
                budsDetailedInfoViewModelB3.y1.setValue(bool);
                budsDetailFragment.A0().x(budsDetailFragment.x0().a);
                budsDetailFragment.K0(budsDetailFragment.u0());
                break;
            default:
                ViewDataBinding viewDataBinding6 = budsDetailFragment.l0;
                viewDataBinding6.getClass();
                if (Intrinsics.a(((FragmentBudsDetailsBinding) viewDataBinding6).J, Boolean.TRUE)) {
                    FragmentKt.a(budsDetailFragment).c(R.id.fragment_ambient_sound, null, null);
                }
                break;
        }
    }
}
