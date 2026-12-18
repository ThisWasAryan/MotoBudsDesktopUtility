package defpackage;

import android.bluetooth.BluetoothDevice;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.widget.ImageViewCompat;
import androidx.datastore.preferences.protobuf.DescriptorProtos;
import androidx.navigation.NavDestination;
import com.motorola.buds.core.firmware.FirmwareController;
import com.motorola.motobuds.R;
import com.motorola.motobuds.common.Utils;
import com.motorola.motobuds.databinding.ActivityBudsDetailedInfoBinding;
import com.motorola.motobuds.features.BudsFeatureManager;
import com.motorola.motobuds.layouts.DisableDragBehavior;
import com.motorola.motobuds.ui.activity.BudsDetailedInfoActivity;
import com.motorola.motobuds.ui.dialog.AdaptiveAlertDialog;
import com.motorola.motobuds.viewmodel.BudsActivityViewModel;
import com.motorola.motobuds.viewmodel.BudsDetailedInfoViewModel;
import com.motorola.motobuds.widget.WidgetUtil;
import java.util.Set;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class i3 implements Function1 {
    public final /* synthetic */ int f;
    public final /* synthetic */ BudsDetailedInfoActivity g;

    public /* synthetic */ i3(BudsDetailedInfoActivity budsDetailedInfoActivity, int i) {
        this.f = i;
        this.g = budsDetailedInfoActivity;
    }

    /* JADX WARN: Code duplicated, block: B:197:0x03f5  */
    /* JADX WARN: Code duplicated, block: B:203:0x0401  */
    /* JADX WARN: Code duplicated, block: B:211:0x0414  */
    /* JADX WARN: Code duplicated, block: B:214:0x0419  */
    /* JADX WARN: Code duplicated, block: B:217:0x0420  */
    /* JADX WARN: Code duplicated, block: B:219:0x0423  */
    /* JADX WARN: Code duplicated, block: B:221:0x0426  */
    /* JADX WARN: Code duplicated, block: B:223:0x042a  */
    /* JADX WARN: Code duplicated, block: B:225:0x0434  */
    /* JADX WARN: Code duplicated, block: B:227:0x0437  */
    /* JADX WARN: Code duplicated, block: B:228:0x0442  */
    /* JADX WARN: Code duplicated, block: B:229:0x0444  */
    /* JADX WARN: Code duplicated, block: B:237:0x0404 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:239:0x03e5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // kotlin.jvm.functions.Function1
    public final Object i(Object obj) {
        Object failure;
        Object failure2;
        String str;
        BudsFeatureManager budsFeatureManager;
        String str2;
        String str3;
        int i = this.f;
        int i2 = 1;
        int i3 = 8;
        int i4 = 0;
        Unit unit = Unit.a;
        BudsDetailedInfoActivity budsDetailedInfoActivity = this.g;
        switch (i) {
            case 0:
                String str4 = BudsDetailedInfoActivity.t0;
                if (Intrinsics.a((Boolean) obj, Boolean.TRUE)) {
                    budsDetailedInfoActivity.d0();
                }
                return unit;
            case 1:
                BudsActivityViewModel.DialogType dialogType = (BudsActivityViewModel.DialogType) obj;
                int i5 = dialogType == null ? -1 : BudsDetailedInfoActivity.WhenMappings.a[dialogType.ordinal()];
                if (i5 != 1) {
                    int i6 = 2;
                    if (i5 == 2) {
                        BluetoothDevice bluetoothDeviceB = budsDetailedInfoActivity.Q().B();
                        String alias = (String) budsDetailedInfoActivity.Q().u.d();
                        if (alias == null && (alias = bluetoothDeviceB.getAlias()) == null) {
                            alias = bluetoothDeviceB.getName();
                        }
                        String string = budsDetailedInfoActivity.getString(R.string.remove_dialog_text, alias);
                        string.getClass();
                        AdaptiveAlertDialog.Builder builder = new AdaptiveAlertDialog.Builder(budsDetailedInfoActivity);
                        n3 n3Var = new n3(0, string, budsDetailedInfoActivity, bluetoothDeviceB);
                        builder.e = Integer.valueOf(R.layout.dialog_remove_device_confirmation);
                        builder.f = n3Var;
                        builder.i = false;
                        builder.m = new g3(budsDetailedInfoActivity, i6);
                        budsDetailedInfoActivity.U = builder.a();
                    } else if (i5 == 3) {
                        AdaptiveAlertDialog.Builder builder2 = new AdaptiveAlertDialog.Builder(budsDetailedInfoActivity);
                        i3 i3Var = new i3(budsDetailedInfoActivity, 15);
                        builder2.e = Integer.valueOf(R.layout.dialog_removing_progress);
                        builder2.f = i3Var;
                        builder2.i = false;
                        budsDetailedInfoActivity.U = builder2.a();
                    } else if (i5 == 4) {
                        Ref.ObjectRef objectRef = new Ref.ObjectRef();
                        Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
                        AdaptiveAlertDialog.Builder builder3 = new AdaptiveAlertDialog.Builder(budsDetailedInfoActivity);
                        n3 n3Var2 = new n3(1, objectRef2, budsDetailedInfoActivity, objectRef);
                        builder3.e = Integer.valueOf(R.layout.dialog_nps_email_confirmation);
                        builder3.f = n3Var2;
                        builder3.i = false;
                        builder3.j = false;
                        builder3.m = new p3(i2, objectRef2, objectRef, budsDetailedInfoActivity);
                        budsDetailedInfoActivity.U = builder3.a();
                    } else if (i5 != 5) {
                        Log.d(BudsDetailedInfoActivity.t0, "Unhandled dialog type: " + dialogType);
                    } else {
                        budsDetailedInfoActivity.O().C.k(null);
                    }
                } else if (budsDetailedInfoActivity.U == null) {
                    BluetoothDevice bluetoothDeviceB2 = budsDetailedInfoActivity.Q().B();
                    String str5 = (String) budsDetailedInfoActivity.Q().n1.g;
                    if (str5 == null) {
                        str5 = "";
                    }
                    String str6 = (String) budsDetailedInfoActivity.Q().p1.g;
                    String str7 = str6 != null ? str6 : "";
                    String string2 = (String) budsDetailedInfoActivity.Q().u.d();
                    if (string2 == null) {
                        try {
                            failure = bluetoothDeviceB2.getAlias();
                        } catch (Throwable th) {
                            failure = new Result.Failure(th);
                        }
                        if (failure instanceof Result.Failure) {
                            failure = null;
                        }
                        string2 = (String) failure;
                        if (string2 != null || StringsKt.B(string2)) {
                            string2 = null;
                        }
                        if (string2 == null) {
                            try {
                                failure2 = bluetoothDeviceB2.getName();
                            } catch (Throwable th2) {
                                failure2 = new Result.Failure(th2);
                            }
                            if (failure2 instanceof Result.Failure) {
                                failure2 = null;
                            }
                            str = (String) failure2;
                            if (str != null) {
                                if (StringsKt.B(str)) {
                                    str = null;
                                }
                                string2 = str;
                            } else {
                                string2 = null;
                            }
                            if (string2 == null) {
                                budsFeatureManager = budsDetailedInfoActivity.d0;
                                if (budsFeatureManager != null) {
                                    Intrinsics.f("budsFeatureManager");
                                    throw null;
                                }
                                String strA = budsFeatureManager.a(str5, str7);
                                str2 = StringsKt.B(strA) ? null : strA;
                                if (str2 == null) {
                                    string2 = budsDetailedInfoActivity.getString(R.string.moto_buds_txt);
                                    string2.getClass();
                                } else {
                                    string2 = str2;
                                }
                            }
                        }
                        break;
                    } else {
                        if (StringsKt.B(string2)) {
                            string2 = null;
                        }
                        if (string2 == null) {
                            failure = bluetoothDeviceB2.getAlias();
                            if (failure instanceof Result.Failure) {
                                failure = null;
                            }
                            string2 = (String) failure;
                            if (string2 != null) {
                                string2 = null;
                            } else {
                                string2 = null;
                            }
                            if (string2 == null) {
                                failure2 = bluetoothDeviceB2.getName();
                                if (failure2 instanceof Result.Failure) {
                                    failure2 = null;
                                }
                                str = (String) failure2;
                                if (str != null) {
                                    if (StringsKt.B(str)) {
                                        str = null;
                                    }
                                    string2 = str;
                                } else {
                                    string2 = null;
                                }
                                if (string2 == null) {
                                    budsFeatureManager = budsDetailedInfoActivity.d0;
                                    if (budsFeatureManager != null) {
                                        Intrinsics.f("budsFeatureManager");
                                        throw null;
                                    }
                                    String strA2 = budsFeatureManager.a(str5, str7);
                                    if (StringsKt.B(strA2)) {
                                    }
                                    if (str2 == null) {
                                        string2 = budsDetailedInfoActivity.getString(R.string.moto_buds_txt);
                                        string2.getClass();
                                    } else {
                                        string2 = str2;
                                    }
                                }
                            }
                        }
                    }
                    Ref.ObjectRef objectRef3 = new Ref.ObjectRef();
                    Ref.ObjectRef objectRef4 = new Ref.ObjectRef();
                    AdaptiveAlertDialog.Builder builder4 = new AdaptiveAlertDialog.Builder(budsDetailedInfoActivity);
                    o3 o3Var = new o3(objectRef4, budsDetailedInfoActivity, string2, objectRef3);
                    builder4.e = Integer.valueOf(R.layout.dialog_rename_device_custom);
                    builder4.f = o3Var;
                    builder4.i = true;
                    builder4.m = new p3(i4, objectRef4, objectRef3, budsDetailedInfoActivity);
                    budsDetailedInfoActivity.U = builder4.a();
                }
                return unit;
            case 2:
                String str8 = BudsDetailedInfoActivity.t0;
                budsDetailedInfoActivity.N();
                return unit;
            case 3:
                Boolean bool = (Boolean) obj;
                ActivityBudsDetailedInfoBinding activityBudsDetailedInfoBinding = budsDetailedInfoActivity.S;
                if (activityBudsDetailedInfoBinding == null) {
                    Intrinsics.f("mBinding");
                    throw null;
                }
                activityBudsDetailedInfoBinding.z.F.setVisibility(bool.booleanValue() ? 0 : 8);
                ActivityBudsDetailedInfoBinding activityBudsDetailedInfoBinding2 = budsDetailedInfoActivity.S;
                if (activityBudsDetailedInfoBinding2 != null) {
                    ImageViewCompat.a(activityBudsDetailedInfoBinding2.z.F, ColorStateList.valueOf(budsDetailedInfoActivity.getColor(R.color.white)));
                    return unit;
                }
                Intrinsics.f("mBinding");
                throw null;
            case 4:
                String str9 = (String) obj;
                ActivityBudsDetailedInfoBinding activityBudsDetailedInfoBinding3 = budsDetailedInfoActivity.S;
                if (activityBudsDetailedInfoBinding3 != null) {
                    activityBudsDetailedInfoBinding3.z.B.setTitle(str9);
                    return unit;
                }
                Intrinsics.f("mBinding");
                throw null;
            case 5:
                String str10 = BudsDetailedInfoActivity.t0;
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                ActivityBudsDetailedInfoBinding activityBudsDetailedInfoBinding4 = budsDetailedInfoActivity.S;
                if (zBooleanValue) {
                    if (activityBudsDetailedInfoBinding4 == null) {
                        Intrinsics.f("mBinding");
                        throw null;
                    }
                    activityBudsDetailedInfoBinding4.z.B.setVisibility(8);
                } else {
                    if (activityBudsDetailedInfoBinding4 == null) {
                        Intrinsics.f("mBinding");
                        throw null;
                    }
                    activityBudsDetailedInfoBinding4.z.B.setVisibility(0);
                }
                return unit;
            case 6:
                Integer num = (Integer) obj;
                ActivityBudsDetailedInfoBinding activityBudsDetailedInfoBinding5 = budsDetailedInfoActivity.S;
                if (num == null) {
                    if (activityBudsDetailedInfoBinding5 == null) {
                        Intrinsics.f("mBinding");
                        throw null;
                    }
                    activityBudsDetailedInfoBinding5.z.C.setNavigationIcon((Drawable) null);
                } else {
                    if (activityBudsDetailedInfoBinding5 == null) {
                        Intrinsics.f("mBinding");
                        throw null;
                    }
                    activityBudsDetailedInfoBinding5.z.C.setNavigationIcon(num.intValue());
                }
                return unit;
            case 7:
                Integer num2 = (Integer) obj;
                String str11 = BudsDetailedInfoActivity.t0;
                if (num2 != null && num2.intValue() != 0) {
                    ActivityBudsDetailedInfoBinding activityBudsDetailedInfoBinding6 = budsDetailedInfoActivity.S;
                    if (activityBudsDetailedInfoBinding6 == null) {
                        Intrinsics.f("mBinding");
                        throw null;
                    }
                    activityBudsDetailedInfoBinding6.A.setImageResource(num2.intValue());
                }
                return unit;
            case 8:
                Boolean bool2 = (Boolean) obj;
                ActivityBudsDetailedInfoBinding activityBudsDetailedInfoBinding7 = budsDetailedInfoActivity.S;
                if (activityBudsDetailedInfoBinding7 != null) {
                    activityBudsDetailedInfoBinding7.A.setVisibility(bool2.booleanValue() ? 0 : 8);
                    return unit;
                }
                Intrinsics.f("mBinding");
                throw null;
            case 9:
                Boolean bool3 = (Boolean) obj;
                String str12 = BudsDetailedInfoActivity.t0;
                NavDestination navDestinationF = budsDetailedInfoActivity.R().b.f();
                boolean zT = BudsDetailedInfoActivity.T(navDestinationF != null ? Integer.valueOf(navDestinationF.g.e) : null);
                ActivityBudsDetailedInfoBinding activityBudsDetailedInfoBinding8 = budsDetailedInfoActivity.S;
                if (activityBudsDetailedInfoBinding8 == null) {
                    Intrinsics.f("mBinding");
                    throw null;
                }
                AppCompatImageView appCompatImageView = activityBudsDetailedInfoBinding8.z.D;
                if (bool3.booleanValue() && zT) {
                    i3 = 0;
                }
                appCompatImageView.setVisibility(i3);
                return unit;
            case 10:
                Boolean bool4 = (Boolean) obj;
                String str13 = BudsDetailedInfoActivity.t0;
                try {
                    NavDestination navDestinationF2 = budsDetailedInfoActivity.R().b.f();
                    if (navDestinationF2 != null && navDestinationF2.g.e == R.id.fragment_buds_details) {
                        bool4 = Boolean.TRUE;
                    }
                } catch (IllegalStateException e) {
                    Log.w(BudsDetailedInfoActivity.t0, "Could not get current destination: " + e.getMessage());
                }
                ActivityBudsDetailedInfoBinding activityBudsDetailedInfoBinding9 = budsDetailedInfoActivity.S;
                if (activityBudsDetailedInfoBinding9 == null) {
                    Intrinsics.f("mBinding");
                    throw null;
                }
                ViewGroup.LayoutParams layoutParams = activityBudsDetailedInfoBinding9.z.E.getLayoutParams();
                layoutParams.getClass();
                CoordinatorLayout.LayoutParams layoutParams2 = (CoordinatorLayout.LayoutParams) layoutParams;
                CoordinatorLayout.Behavior behavior = layoutParams2.a;
                DisableDragBehavior disableDragBehavior = behavior instanceof DisableDragBehavior ? (DisableDragBehavior) behavior : null;
                if (disableDragBehavior == null) {
                    disableDragBehavior = new DisableDragBehavior(budsDetailedInfoActivity, null);
                    layoutParams2.b(disableDragBehavior);
                }
                bool4.getClass();
                disableDragBehavior.u = bool4.booleanValue();
                ActivityBudsDetailedInfoBinding activityBudsDetailedInfoBinding10 = budsDetailedInfoActivity.S;
                if (activityBudsDetailedInfoBinding10 != null) {
                    activityBudsDetailedInfoBinding10.z.E.e(bool4.booleanValue(), false, true);
                    return unit;
                }
                Intrinsics.f("mBinding");
                throw null;
            case 11:
                String str14 = BudsDetailedInfoActivity.t0;
                if (((Boolean) obj).booleanValue()) {
                    budsDetailedInfoActivity.getH().c();
                }
                return unit;
            case 12:
                Boolean bool5 = (Boolean) obj;
                String str15 = BudsDetailedInfoActivity.t0;
                Set set = Utils.a;
                if (!Utils.k(budsDetailedInfoActivity, budsDetailedInfoActivity.T)) {
                    Context applicationContext = budsDetailedInfoActivity.getApplicationContext();
                    applicationContext.getClass();
                    WidgetUtil.h(applicationContext, budsDetailedInfoActivity.Q().B());
                }
                if (bool5.booleanValue()) {
                    FirmwareController firmwareController = budsDetailedInfoActivity.b0;
                    if (firmwareController == null) {
                        Intrinsics.f("mFirmwareController");
                        throw null;
                    }
                    firmwareController.d(budsDetailedInfoActivity.r0);
                    budsDetailedInfoActivity.Q().z(budsDetailedInfoActivity);
                    BudsDetailedInfoViewModel budsDetailedInfoViewModelQ = budsDetailedInfoActivity.Q();
                    String address = budsDetailedInfoViewModelQ.B().getAddress();
                    if (address != null && (str3 = (String) budsDetailedInfoViewModelQ.n1.g) != null) {
                        budsDetailedInfoViewModelQ.i.a(str3, address);
                    }
                }
                return unit;
            case 13:
                String str16 = BudsDetailedInfoActivity.t0;
                Set set2 = Utils.a;
                if (Utils.k(budsDetailedInfoActivity, budsDetailedInfoActivity.T) && System.currentTimeMillis() - ((Number) WidgetUtil.c.f).longValue() <= 300000 && Intrinsics.a(budsDetailedInfoActivity.Q().B().getAddress(), ((WidgetUtil.BudData) WidgetUtil.c.g).getAddress())) {
                    WidgetUtil.m(budsDetailedInfoActivity, (WidgetUtil.BudData) WidgetUtil.c.g);
                } else {
                    Context applicationContext2 = budsDetailedInfoActivity.getApplicationContext();
                    applicationContext2.getClass();
                    WidgetUtil.h(applicationContext2, budsDetailedInfoActivity.Q().B());
                }
                NavDestination navDestinationF3 = budsDetailedInfoActivity.R().b.f();
                if (navDestinationF3 != null && navDestinationF3.g.e == R.id.fragment_buds_details) {
                    ActivityBudsDetailedInfoBinding activityBudsDetailedInfoBinding11 = budsDetailedInfoActivity.S;
                    if (activityBudsDetailedInfoBinding11 == null) {
                        Intrinsics.f("mBinding");
                        throw null;
                    }
                    activityBudsDetailedInfoBinding11.z.B.setTitle("");
                }
                return unit;
            case DescriptorProtos.FileDescriptorProto.EDITION_FIELD_NUMBER /* 14 */:
                String str17 = BudsDetailedInfoActivity.t0;
                AppCompatImageView appCompatImageView2 = (AppCompatImageView) budsDetailedInfoActivity.findViewById(R.id.menu);
                if (((Boolean) obj).booleanValue()) {
                    appCompatImageView2.setVisibility(0);
                    appCompatImageView2.setOnClickListener(new l3(budsDetailedInfoActivity, 8));
                } else {
                    appCompatImageView2.setVisibility(8);
                    appCompatImageView2.setOnClickListener(null);
                }
                return unit;
            default:
                String str18 = BudsDetailedInfoActivity.t0;
                ((View) obj).getClass();
                ((Handler) budsDetailedInfoActivity.l0.getValue()).postDelayed(new k3(budsDetailedInfoActivity, i2), 5000L);
                return unit;
        }
    }
}
