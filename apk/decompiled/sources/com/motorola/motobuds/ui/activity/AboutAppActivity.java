package com.motorola.motobuds.ui.activity;

import android.bluetooth.BluetoothDevice;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.Window;
import androidx.appcompat.app.ActionBar;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.content.ContextCompat;
import androidx.core.os.BundleKt;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsControllerCompat;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import com.motorola.buds.core.BudsCore;
import com.motorola.buds.core.database.entities.BudsEntity;
import com.motorola.buds.core.database.entities.HardwareDetails;
import com.motorola.buds.core.firmware.FirmwareDevice;
import com.motorola.buds.core.firmware.FirmwareUpgradeData;
import com.motorola.buds.core.firmware.FirmwareUtils;
import com.motorola.buds.core.utils.AndroidResourceReader;
import com.motorola.budslib.kmp.models.CommonBluetoothDevice;
import com.motorola.motobuds.R;
import com.motorola.motobuds.common.BluetoothUtils;
import com.motorola.motobuds.common.Logger;
import com.motorola.motobuds.common.MotoBudsModel;
import com.motorola.motobuds.common.MotoBudsPreferencesManager;
import com.motorola.motobuds.common.Utils;
import com.motorola.motobuds.databinding.ActivityAboutAppBinding;
import com.motorola.motobuds.layouts.ViewUtils;
import com.motorola.motobuds.ui.activity.AboutAppActivity;
import com.motorola.motobuds.ui.fragment.OpenSourceFragment;
import com.motorola.motobuds.viewmodel.AboutActivityViewModel;
import com.motorola.motobuds.viewmodel.BudsActivityViewModel;
import dagger.hilt.android.AndroidEntryPoint;
import defpackage.l;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/motorola/motobuds/ui/activity/AboutAppActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "<init>", "()V", "Companion", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@AndroidEntryPoint
@SourceDebugExtension
public final class AboutAppActivity extends Hilt_AboutAppActivity {
    public static final String T;
    public ActivityAboutAppBinding K;
    public String N;
    public MotoBudsPreferencesManager O;
    public BluetoothUtils P;
    public long Q;
    public final ViewModelLazy L = new ViewModelLazy(Reflection.a(AboutActivityViewModel.class), new Function0<ViewModelStore>() { // from class: com.motorola.motobuds.ui.activity.AboutAppActivity$special$$inlined$viewModels$default$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return this.g.n();
        }
    }, new Function0<ViewModelProvider.Factory>() { // from class: com.motorola.motobuds.ui.activity.AboutAppActivity$special$$inlined$viewModels$default$1
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return this.g.i();
        }
    }, new Function0<CreationExtras>() { // from class: com.motorola.motobuds.ui.activity.AboutAppActivity$special$$inlined$viewModels$default$3
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return this.g.j();
        }
    });
    public final ViewModelLazy M = new ViewModelLazy(Reflection.a(BudsActivityViewModel.class), new Function0<ViewModelStore>() { // from class: com.motorola.motobuds.ui.activity.AboutAppActivity$special$$inlined$viewModels$default$5
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return this.g.n();
        }
    }, new Function0<ViewModelProvider.Factory>() { // from class: com.motorola.motobuds.ui.activity.AboutAppActivity$special$$inlined$viewModels$default$4
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return this.g.i();
        }
    }, new Function0<CreationExtras>() { // from class: com.motorola.motobuds.ui.activity.AboutAppActivity$special$$inlined$viewModels$default$6
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return this.g.j();
        }
    });
    public final String R = "APP";
    public final String S = "FIRMWARE";

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004¨\u0006\u0006"}, d2 = {"Lcom/motorola/motobuds/ui/activity/AboutAppActivity$Companion;", "", "", "TAG", "Ljava/lang/String;", "TERMS_N_COND_URL", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    static {
        boolean z = Logger.a;
        T = Logger.Companion.a();
    }

    public final AboutActivityViewModel F() {
        return (AboutActivityViewModel) this.L.getValue();
    }

    public final void G(int i, String str) {
        OpenSourceFragment openSourceFragment = new OpenSourceFragment();
        openSourceFragment.h0(BundleKt.a(new Pair("url", str), new Pair("title", Integer.valueOf(i))));
        FragmentManager fragmentManagerY = y();
        fragmentManagerY.getClass();
        FragmentTransaction fragmentTransactionD = fragmentManagerY.d();
        fragmentTransactionD.i(R.id.fragment_container, openSourceFragment, null);
        fragmentTransactionD.c(null);
        fragmentTransactionD.d();
    }

    public final void H(String str) {
        String str2;
        String str3;
        String fwVersion;
        Float fC0;
        Set set = Utils.a;
        boolean z = (getResources().getConfiguration().uiMode & 48) == 32;
        String str4 = "-dark";
        String str5 = "";
        String strK = l.k("file:///android_asset/ThirdPartyNotices", z ? "-dark" : "", ".html");
        BudsEntity budsEntityA = (BudsEntity) F().i.d();
        if (budsEntityA == null) {
            BudsEntity.INSTANCE.getClass();
            budsEntityA = BudsEntity.Companion.a();
        }
        HardwareDetails hardwareDetails = (HardwareDetails) F().h.d();
        BudsCore.Companion.a();
        MotoBudsModel.Companion companion = MotoBudsModel.i;
        String str6 = "https://d2xbblc68nqw6k.cloudfront.net/buds-assets/XT2545-1/" + this.Q + "/licenses" + (z ? "-dark" : "") + ".html";
        boolean zB = StringsKt.B(budsEntityA.getBleAddress());
        String str7 = T;
        if (!zB) {
            try {
                BluetoothUtils bluetoothUtils = this.P;
                if (bluetoothUtils == null) {
                    Intrinsics.f("mBluetoothUtils");
                    throw null;
                }
                BluetoothDevice bluetoothDeviceB = bluetoothUtils.b(budsEntityA.getBleAddress());
                String address = bluetoothDeviceB.getAddress();
                address.getClass();
                String name = bluetoothDeviceB.getName();
                if (name == null) {
                    name = "";
                }
                FirmwareUpgradeData firmwareUpgradeDataE = FirmwareUtils.e(new AndroidResourceReader(this), new FirmwareDevice(new CommonBluetoothDevice(address, name, 0, (List) null, bluetoothDeviceB.getAddress(), 56), "XT2545-1", "Oboe", "OBOE", budsEntityA.getColourCode(), budsEntityA.getChannelId(), (hardwareDetails == null || (fwVersion = hardwareDetails.getFwVersion()) == null || (fC0 = StringsKt.c0(fwVersion)) == null) ? 0.0f : fC0.floatValue()));
                if (firmwareUpgradeDataE != null && (str2 = firmwareUpgradeDataE.a) != null && this.Q == Long.parseLong(str2) && (str3 = firmwareUpgradeDataE.h) != null) {
                    if (!z) {
                        str4 = "";
                    }
                    str6 = "file:///android_asset/oboe_v" + str3 + "/licenses" + str4 + ".html";
                }
            } catch (IllegalArgumentException e) {
                Log.e(str7, "getFirmwareLicenseFileUrl: ", e);
            }
        }
        Log.d(str7, "showOpenSourceLicence: App License Path: ".concat(strK));
        Log.d(str7, "showOpenSourceLicence: Firmware Oss: ".concat(str6));
        if (Intrinsics.a(str, this.R)) {
            str5 = strK;
        } else if (Intrinsics.a(str, this.S)) {
            str5 = str6;
        }
        G(R.string.open_source_license, str5);
    }

    @Override // com.motorola.motobuds.ui.activity.Hilt_AboutAppActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        final int i = 0;
        WindowCompat.a(window, false);
        new WindowInsetsControllerCompat(window, window.getDecorView());
        window.setNavigationBarColor(0);
        ViewDataBinding viewDataBindingC = DataBindingUtil.c(this, R.layout.activity_about_app);
        viewDataBindingC.getClass();
        ActivityAboutAppBinding activityAboutAppBinding = (ActivityAboutAppBinding) viewDataBindingC;
        this.K = activityAboutAppBinding;
        activityAboutAppBinding.z(F());
        ActivityAboutAppBinding activityAboutAppBinding2 = this.K;
        if (activityAboutAppBinding2 == null) {
            Intrinsics.f("mBinding");
            throw null;
        }
        activityAboutAppBinding2.w(this);
        boolean zHasExtra = getIntent().hasExtra("macAddress");
        MotoBudsPreferencesManager motoBudsPreferencesManager = this.O;
        if (motoBudsPreferencesManager == null) {
            Intrinsics.f("mMotoBudsPreferencesManager");
            throw null;
        }
        String strD = motoBudsPreferencesManager.d();
        if (zHasExtra) {
            String stringExtra = getIntent().getStringExtra("macAddress");
            if (stringExtra != null) {
                F().o(stringExtra);
            }
        } else if (strD != null && !StringsKt.B(strD)) {
            F().o(strD);
        }
        if (getIntent().hasExtra("extra_model")) {
            this.N = String.valueOf(getIntent().getStringExtra("extra_model"));
        }
        if (getIntent() != null && String.valueOf(getIntent().getAction()).equals("com.motorola.mobiledesktop.IOT_LICENSE")) {
            H(this.R);
        }
        ActivityAboutAppBinding activityAboutAppBinding3 = this.K;
        if (activityAboutAppBinding3 == null) {
            Intrinsics.f("mBinding");
            throw null;
        }
        D(activityAboutAppBinding3.D);
        ActionBar actionBarB = B();
        final int i2 = 1;
        if (actionBarB != null) {
            actionBarB.q(true);
        }
        ActionBar actionBarB2 = B();
        if (actionBarB2 != null) {
            actionBarB2.t();
        }
        ActivityAboutAppBinding activityAboutAppBinding4 = this.K;
        if (activityAboutAppBinding4 == null) {
            Intrinsics.f("mBinding");
            throw null;
        }
        final int i3 = 4;
        activityAboutAppBinding4.D.setNavigationOnClickListener(new View.OnClickListener(this) { // from class: b
            public final /* synthetic */ AboutAppActivity g;

            {
                this.g = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i4 = i3;
                AboutAppActivity aboutAppActivity = this.g;
                switch (i4) {
                    case 0:
                        String str = AboutAppActivity.T;
                        Intent intent = new Intent("android.intent.action.VIEW");
                        intent.setData(Uri.parse("https://help.motorola.com/hc/apps/settings/privacy/en-us/terms.html"));
                        try {
                            aboutAppActivity.startActivity(intent);
                        } catch (ActivityNotFoundException unused) {
                            Log.e(AboutAppActivity.T, "Error opening browser: launch Web view");
                            aboutAppActivity.G(R.string.user_agreement, "https://help.motorola.com/hc/apps/settings/privacy/en-us/terms.html");
                            return;
                        }
                        break;
                    case 1:
                        String str2 = AboutAppActivity.T;
                        Intent intent2 = new Intent("android.intent.action.VIEW");
                        String language = Locale.getDefault().getLanguage();
                        language.getClass();
                        Locale locale = Locale.ROOT;
                        String lowerCase = language.toLowerCase(locale);
                        lowerCase.getClass();
                        String country = Locale.getDefault().getCountry();
                        country.getClass();
                        String lowerCase2 = country.toLowerCase(locale);
                        lowerCase2.getClass();
                        Set set = Utils.b;
                        StringBuilder sb = new StringBuilder();
                        sb.append(lowerCase);
                        sb.append("-");
                        sb.append(lowerCase2);
                        String strL = set.contains(sb.toString()) ? l.l("https://help.motorola.com/hc/apps/privacy/product/", lowerCase, "-", lowerCase2) : "https://help.motorola.com/hc/apps/privacy/product/en-us";
                        intent2.setData(Uri.parse(strL));
                        try {
                            aboutAppActivity.startActivity(intent2);
                        } catch (ActivityNotFoundException unused2) {
                            Log.e(AboutAppActivity.T, "Error opening browser: launch Web view");
                            aboutAppActivity.G(R.string.privacy_notice_summary, strL);
                            return;
                        }
                        break;
                    case 2:
                        aboutAppActivity.H(aboutAppActivity.R);
                        break;
                    case 3:
                        aboutAppActivity.H(aboutAppActivity.S);
                        break;
                    default:
                        String str3 = AboutAppActivity.T;
                        aboutAppActivity.getH().c();
                        break;
                }
            }
        });
        View viewFindViewById = findViewById(R.id.mb_collapsible_tbl);
        viewFindViewById.getClass();
        CollapsingToolbarLayout collapsingToolbarLayout = (CollapsingToolbarLayout) viewFindViewById;
        final int i4 = 2;
        collapsingToolbarLayout.setMaxLines(2);
        ViewModelLazy viewModelLazy = this.M;
        final int i5 = 3;
        ((BudsActivityViewModel) viewModelLazy.getValue()).j.e(this, new AboutAppActivity$sam$androidx_lifecycle_Observer$0(new Function1(this) { // from class: a
            public final /* synthetic */ AboutAppActivity g;

            {
                this.g = this;
            }

            /* JADX WARN: Code duplicated, block: B:43:0x009f  */
            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj) {
                long jLongValue;
                Long lE0;
                int i6 = i5;
                Unit unit = Unit.a;
                AboutAppActivity aboutAppActivity = this.g;
                switch (i6) {
                    case 0:
                        String str = (String) obj;
                        String str2 = AboutAppActivity.T;
                        str.getClass();
                        int length = str.length();
                        ActivityAboutAppBinding activityAboutAppBinding5 = aboutAppActivity.K;
                        if (length == 0) {
                            if (activityAboutAppBinding5 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            activityAboutAppBinding5.B.setTitle(aboutAppActivity.getString(R.string.about));
                        } else {
                            if (activityAboutAppBinding5 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            activityAboutAppBinding5.B.setTitle(str);
                        }
                        return unit;
                    case 1:
                        HardwareDetails hardwareDetails = (HardwareDetails) obj;
                        if (hardwareDetails != null) {
                            String str3 = AboutAppActivity.T;
                            String fwVersion = hardwareDetails.getFwVersion();
                            if (fwVersion == null || (lE0 = StringsKt.e0(fwVersion)) == null) {
                                jLongValue = 0;
                            } else {
                                jLongValue = lE0.longValue();
                            }
                        } else {
                            jLongValue = 0;
                        }
                        aboutAppActivity.Q = jLongValue;
                        return unit;
                    case 2:
                        String str4 = AboutAppActivity.T;
                        String modelId = ((BudsEntity) obj).getModelId();
                        MotoBudsModel.Companion companion = MotoBudsModel.i;
                        boolean zA = Intrinsics.a(modelId, "XT2545-1");
                        ActivityAboutAppBinding activityAboutAppBinding6 = aboutAppActivity.K;
                        if (zA) {
                            if (activityAboutAppBinding6 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            activityAboutAppBinding6.G.setVisibility(0);
                        } else {
                            if (activityAboutAppBinding6 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            activityAboutAppBinding6.G.setVisibility(8);
                        }
                        return unit;
                    case 3:
                        String str5 = (String) obj;
                        ActivityAboutAppBinding activityAboutAppBinding7 = aboutAppActivity.K;
                        if (activityAboutAppBinding7 != null) {
                            activityAboutAppBinding7.B.setTitle(str5);
                            return unit;
                        }
                        Intrinsics.f("mBinding");
                        throw null;
                    default:
                        Boolean bool = (Boolean) obj;
                        ActivityAboutAppBinding activityAboutAppBinding8 = aboutAppActivity.K;
                        if (activityAboutAppBinding8 == null) {
                            Intrinsics.f("mBinding");
                            throw null;
                        }
                        AppBarLayout appBarLayout = activityAboutAppBinding8.E;
                        bool.getClass();
                        appBarLayout.e(bool.booleanValue(), false, true);
                        boolean zBooleanValue = bool.booleanValue();
                        ActivityAboutAppBinding activityAboutAppBinding9 = aboutAppActivity.K;
                        if (zBooleanValue) {
                            if (activityAboutAppBinding9 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            AppBarLayout appBarLayout2 = activityAboutAppBinding9.E;
                            appBarLayout2.getClass();
                            ViewUtils.b(appBarLayout2);
                        } else {
                            if (activityAboutAppBinding9 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            AppBarLayout appBarLayout3 = activityAboutAppBinding9.E;
                            appBarLayout3.getClass();
                            ViewUtils.a(appBarLayout3);
                        }
                        return unit;
                }
            }
        }));
        int iC = ContextCompat.c(this, R.color.dynamic_surface);
        collapsingToolbarLayout.setBackgroundColor(iC);
        getWindow().setStatusBarColor(iC);
        ((BudsActivityViewModel) viewModelLazy.getValue()).h.e(this, new AboutAppActivity$sam$androidx_lifecycle_Observer$0(new Function1(this) { // from class: a
            public final /* synthetic */ AboutAppActivity g;

            {
                this.g = this;
            }

            /* JADX WARN: Code duplicated, block: B:43:0x009f  */
            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj) {
                long jLongValue;
                Long lE0;
                int i6 = i3;
                Unit unit = Unit.a;
                AboutAppActivity aboutAppActivity = this.g;
                switch (i6) {
                    case 0:
                        String str = (String) obj;
                        String str2 = AboutAppActivity.T;
                        str.getClass();
                        int length = str.length();
                        ActivityAboutAppBinding activityAboutAppBinding5 = aboutAppActivity.K;
                        if (length == 0) {
                            if (activityAboutAppBinding5 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            activityAboutAppBinding5.B.setTitle(aboutAppActivity.getString(R.string.about));
                        } else {
                            if (activityAboutAppBinding5 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            activityAboutAppBinding5.B.setTitle(str);
                        }
                        return unit;
                    case 1:
                        HardwareDetails hardwareDetails = (HardwareDetails) obj;
                        if (hardwareDetails != null) {
                            String str3 = AboutAppActivity.T;
                            String fwVersion = hardwareDetails.getFwVersion();
                            if (fwVersion == null || (lE0 = StringsKt.e0(fwVersion)) == null) {
                                jLongValue = 0;
                            } else {
                                jLongValue = lE0.longValue();
                            }
                        } else {
                            jLongValue = 0;
                        }
                        aboutAppActivity.Q = jLongValue;
                        return unit;
                    case 2:
                        String str4 = AboutAppActivity.T;
                        String modelId = ((BudsEntity) obj).getModelId();
                        MotoBudsModel.Companion companion = MotoBudsModel.i;
                        boolean zA = Intrinsics.a(modelId, "XT2545-1");
                        ActivityAboutAppBinding activityAboutAppBinding6 = aboutAppActivity.K;
                        if (zA) {
                            if (activityAboutAppBinding6 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            activityAboutAppBinding6.G.setVisibility(0);
                        } else {
                            if (activityAboutAppBinding6 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            activityAboutAppBinding6.G.setVisibility(8);
                        }
                        return unit;
                    case 3:
                        String str5 = (String) obj;
                        ActivityAboutAppBinding activityAboutAppBinding7 = aboutAppActivity.K;
                        if (activityAboutAppBinding7 != null) {
                            activityAboutAppBinding7.B.setTitle(str5);
                            return unit;
                        }
                        Intrinsics.f("mBinding");
                        throw null;
                    default:
                        Boolean bool = (Boolean) obj;
                        ActivityAboutAppBinding activityAboutAppBinding8 = aboutAppActivity.K;
                        if (activityAboutAppBinding8 == null) {
                            Intrinsics.f("mBinding");
                            throw null;
                        }
                        AppBarLayout appBarLayout = activityAboutAppBinding8.E;
                        bool.getClass();
                        appBarLayout.e(bool.booleanValue(), false, true);
                        boolean zBooleanValue = bool.booleanValue();
                        ActivityAboutAppBinding activityAboutAppBinding9 = aboutAppActivity.K;
                        if (zBooleanValue) {
                            if (activityAboutAppBinding9 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            AppBarLayout appBarLayout2 = activityAboutAppBinding9.E;
                            appBarLayout2.getClass();
                            ViewUtils.b(appBarLayout2);
                        } else {
                            if (activityAboutAppBinding9 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            AppBarLayout appBarLayout3 = activityAboutAppBinding9.E;
                            appBarLayout3.getClass();
                            ViewUtils.a(appBarLayout3);
                        }
                        return unit;
                }
            }
        }));
        BudsActivityViewModel budsActivityViewModel = (BudsActivityViewModel) viewModelLazy.getValue();
        String string = getString(R.string.about);
        string.getClass();
        budsActivityViewModel.j.i(string);
        ((BudsActivityViewModel) viewModelLazy.getValue()).r(false);
        ActivityAboutAppBinding activityAboutAppBinding5 = this.K;
        if (activityAboutAppBinding5 == null) {
            Intrinsics.f("mBinding");
            throw null;
        }
        activityAboutAppBinding5.E.e(false, false, true);
        ActivityAboutAppBinding activityAboutAppBinding6 = this.K;
        if (activityAboutAppBinding6 == null) {
            Intrinsics.f("mBinding");
            throw null;
        }
        AppBarLayout appBarLayout = activityAboutAppBinding6.E;
        appBarLayout.getClass();
        ViewUtils.a(appBarLayout);
        String str = this.N;
        if (str != null) {
            MotoBudsModel.Companion companion = MotoBudsModel.i;
            if (str.equals("XT2443-1")) {
                ActivityAboutAppBinding activityAboutAppBinding7 = this.K;
                if (activityAboutAppBinding7 == null) {
                    Intrinsics.f("mBinding");
                    throw null;
                }
                activityAboutAppBinding7.I.setVisibility(0);
            }
        }
        ((BudsActivityViewModel) viewModelLazy.getValue()).j.e(this, new AboutAppActivity$sam$androidx_lifecycle_Observer$0(new Function1(this) { // from class: a
            public final /* synthetic */ AboutAppActivity g;

            {
                this.g = this;
            }

            /* JADX WARN: Code duplicated, block: B:43:0x009f  */
            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj) {
                long jLongValue;
                Long lE0;
                int i6 = i;
                Unit unit = Unit.a;
                AboutAppActivity aboutAppActivity = this.g;
                switch (i6) {
                    case 0:
                        String str2 = (String) obj;
                        String str3 = AboutAppActivity.T;
                        str2.getClass();
                        int length = str2.length();
                        ActivityAboutAppBinding activityAboutAppBinding8 = aboutAppActivity.K;
                        if (length == 0) {
                            if (activityAboutAppBinding8 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            activityAboutAppBinding8.B.setTitle(aboutAppActivity.getString(R.string.about));
                        } else {
                            if (activityAboutAppBinding8 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            activityAboutAppBinding8.B.setTitle(str2);
                        }
                        return unit;
                    case 1:
                        HardwareDetails hardwareDetails = (HardwareDetails) obj;
                        if (hardwareDetails != null) {
                            String str4 = AboutAppActivity.T;
                            String fwVersion = hardwareDetails.getFwVersion();
                            if (fwVersion == null || (lE0 = StringsKt.e0(fwVersion)) == null) {
                                jLongValue = 0;
                            } else {
                                jLongValue = lE0.longValue();
                            }
                        } else {
                            jLongValue = 0;
                        }
                        aboutAppActivity.Q = jLongValue;
                        return unit;
                    case 2:
                        String str5 = AboutAppActivity.T;
                        String modelId = ((BudsEntity) obj).getModelId();
                        MotoBudsModel.Companion companion2 = MotoBudsModel.i;
                        boolean zA = Intrinsics.a(modelId, "XT2545-1");
                        ActivityAboutAppBinding activityAboutAppBinding9 = aboutAppActivity.K;
                        if (zA) {
                            if (activityAboutAppBinding9 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            activityAboutAppBinding9.G.setVisibility(0);
                        } else {
                            if (activityAboutAppBinding9 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            activityAboutAppBinding9.G.setVisibility(8);
                        }
                        return unit;
                    case 3:
                        String str6 = (String) obj;
                        ActivityAboutAppBinding activityAboutAppBinding10 = aboutAppActivity.K;
                        if (activityAboutAppBinding10 != null) {
                            activityAboutAppBinding10.B.setTitle(str6);
                            return unit;
                        }
                        Intrinsics.f("mBinding");
                        throw null;
                    default:
                        Boolean bool = (Boolean) obj;
                        ActivityAboutAppBinding activityAboutAppBinding11 = aboutAppActivity.K;
                        if (activityAboutAppBinding11 == null) {
                            Intrinsics.f("mBinding");
                            throw null;
                        }
                        AppBarLayout appBarLayout2 = activityAboutAppBinding11.E;
                        bool.getClass();
                        appBarLayout2.e(bool.booleanValue(), false, true);
                        boolean zBooleanValue = bool.booleanValue();
                        ActivityAboutAppBinding activityAboutAppBinding12 = aboutAppActivity.K;
                        if (zBooleanValue) {
                            if (activityAboutAppBinding12 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            AppBarLayout appBarLayout3 = activityAboutAppBinding12.E;
                            appBarLayout3.getClass();
                            ViewUtils.b(appBarLayout3);
                        } else {
                            if (activityAboutAppBinding12 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            AppBarLayout appBarLayout4 = activityAboutAppBinding12.E;
                            appBarLayout4.getClass();
                            ViewUtils.a(appBarLayout4);
                        }
                        return unit;
                }
            }
        }));
        try {
            PackageInfo packageInfo = getPackageManager().getPackageInfo(getPackageName(), 0);
            ActivityAboutAppBinding activityAboutAppBinding8 = this.K;
            if (activityAboutAppBinding8 == null) {
                Intrinsics.f("mBinding");
                throw null;
            }
            activityAboutAppBinding8.z.setSummary(packageInfo != null ? packageInfo.versionName : null);
            ActivityAboutAppBinding activityAboutAppBinding9 = this.K;
            if (activityAboutAppBinding9 == null) {
                Intrinsics.f("mBinding");
                throw null;
            }
            activityAboutAppBinding9.J.setOnClickListener(new View.OnClickListener(this) { // from class: b
                public final /* synthetic */ AboutAppActivity g;

                {
                    this.g = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i6 = i;
                    AboutAppActivity aboutAppActivity = this.g;
                    switch (i6) {
                        case 0:
                            String str2 = AboutAppActivity.T;
                            Intent intent = new Intent("android.intent.action.VIEW");
                            intent.setData(Uri.parse("https://help.motorola.com/hc/apps/settings/privacy/en-us/terms.html"));
                            try {
                                aboutAppActivity.startActivity(intent);
                            } catch (ActivityNotFoundException unused) {
                                Log.e(AboutAppActivity.T, "Error opening browser: launch Web view");
                                aboutAppActivity.G(R.string.user_agreement, "https://help.motorola.com/hc/apps/settings/privacy/en-us/terms.html");
                                return;
                            }
                            break;
                        case 1:
                            String str3 = AboutAppActivity.T;
                            Intent intent2 = new Intent("android.intent.action.VIEW");
                            String language = Locale.getDefault().getLanguage();
                            language.getClass();
                            Locale locale = Locale.ROOT;
                            String lowerCase = language.toLowerCase(locale);
                            lowerCase.getClass();
                            String country = Locale.getDefault().getCountry();
                            country.getClass();
                            String lowerCase2 = country.toLowerCase(locale);
                            lowerCase2.getClass();
                            Set set = Utils.b;
                            StringBuilder sb = new StringBuilder();
                            sb.append(lowerCase);
                            sb.append("-");
                            sb.append(lowerCase2);
                            String strL = set.contains(sb.toString()) ? l.l("https://help.motorola.com/hc/apps/privacy/product/", lowerCase, "-", lowerCase2) : "https://help.motorola.com/hc/apps/privacy/product/en-us";
                            intent2.setData(Uri.parse(strL));
                            try {
                                aboutAppActivity.startActivity(intent2);
                            } catch (ActivityNotFoundException unused2) {
                                Log.e(AboutAppActivity.T, "Error opening browser: launch Web view");
                                aboutAppActivity.G(R.string.privacy_notice_summary, strL);
                                return;
                            }
                            break;
                        case 2:
                            aboutAppActivity.H(aboutAppActivity.R);
                            break;
                        case 3:
                            aboutAppActivity.H(aboutAppActivity.S);
                            break;
                        default:
                            String str4 = AboutAppActivity.T;
                            aboutAppActivity.getH().c();
                            break;
                    }
                }
            });
            ActivityAboutAppBinding activityAboutAppBinding10 = this.K;
            if (activityAboutAppBinding10 == null) {
                Intrinsics.f("mBinding");
                throw null;
            }
            activityAboutAppBinding10.H.setOnClickListener(new View.OnClickListener(this) { // from class: b
                public final /* synthetic */ AboutAppActivity g;

                {
                    this.g = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i6 = i2;
                    AboutAppActivity aboutAppActivity = this.g;
                    switch (i6) {
                        case 0:
                            String str2 = AboutAppActivity.T;
                            Intent intent = new Intent("android.intent.action.VIEW");
                            intent.setData(Uri.parse("https://help.motorola.com/hc/apps/settings/privacy/en-us/terms.html"));
                            try {
                                aboutAppActivity.startActivity(intent);
                            } catch (ActivityNotFoundException unused) {
                                Log.e(AboutAppActivity.T, "Error opening browser: launch Web view");
                                aboutAppActivity.G(R.string.user_agreement, "https://help.motorola.com/hc/apps/settings/privacy/en-us/terms.html");
                                return;
                            }
                            break;
                        case 1:
                            String str3 = AboutAppActivity.T;
                            Intent intent2 = new Intent("android.intent.action.VIEW");
                            String language = Locale.getDefault().getLanguage();
                            language.getClass();
                            Locale locale = Locale.ROOT;
                            String lowerCase = language.toLowerCase(locale);
                            lowerCase.getClass();
                            String country = Locale.getDefault().getCountry();
                            country.getClass();
                            String lowerCase2 = country.toLowerCase(locale);
                            lowerCase2.getClass();
                            Set set = Utils.b;
                            StringBuilder sb = new StringBuilder();
                            sb.append(lowerCase);
                            sb.append("-");
                            sb.append(lowerCase2);
                            String strL = set.contains(sb.toString()) ? l.l("https://help.motorola.com/hc/apps/privacy/product/", lowerCase, "-", lowerCase2) : "https://help.motorola.com/hc/apps/privacy/product/en-us";
                            intent2.setData(Uri.parse(strL));
                            try {
                                aboutAppActivity.startActivity(intent2);
                            } catch (ActivityNotFoundException unused2) {
                                Log.e(AboutAppActivity.T, "Error opening browser: launch Web view");
                                aboutAppActivity.G(R.string.privacy_notice_summary, strL);
                                return;
                            }
                            break;
                        case 2:
                            aboutAppActivity.H(aboutAppActivity.R);
                            break;
                        case 3:
                            aboutAppActivity.H(aboutAppActivity.S);
                            break;
                        default:
                            String str4 = AboutAppActivity.T;
                            aboutAppActivity.getH().c();
                            break;
                    }
                }
            });
            ActivityAboutAppBinding activityAboutAppBinding11 = this.K;
            if (activityAboutAppBinding11 == null) {
                Intrinsics.f("mBinding");
                throw null;
            }
            activityAboutAppBinding11.F.setOnClickListener(new View.OnClickListener(this) { // from class: b
                public final /* synthetic */ AboutAppActivity g;

                {
                    this.g = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i6 = i4;
                    AboutAppActivity aboutAppActivity = this.g;
                    switch (i6) {
                        case 0:
                            String str2 = AboutAppActivity.T;
                            Intent intent = new Intent("android.intent.action.VIEW");
                            intent.setData(Uri.parse("https://help.motorola.com/hc/apps/settings/privacy/en-us/terms.html"));
                            try {
                                aboutAppActivity.startActivity(intent);
                            } catch (ActivityNotFoundException unused) {
                                Log.e(AboutAppActivity.T, "Error opening browser: launch Web view");
                                aboutAppActivity.G(R.string.user_agreement, "https://help.motorola.com/hc/apps/settings/privacy/en-us/terms.html");
                                return;
                            }
                            break;
                        case 1:
                            String str3 = AboutAppActivity.T;
                            Intent intent2 = new Intent("android.intent.action.VIEW");
                            String language = Locale.getDefault().getLanguage();
                            language.getClass();
                            Locale locale = Locale.ROOT;
                            String lowerCase = language.toLowerCase(locale);
                            lowerCase.getClass();
                            String country = Locale.getDefault().getCountry();
                            country.getClass();
                            String lowerCase2 = country.toLowerCase(locale);
                            lowerCase2.getClass();
                            Set set = Utils.b;
                            StringBuilder sb = new StringBuilder();
                            sb.append(lowerCase);
                            sb.append("-");
                            sb.append(lowerCase2);
                            String strL = set.contains(sb.toString()) ? l.l("https://help.motorola.com/hc/apps/privacy/product/", lowerCase, "-", lowerCase2) : "https://help.motorola.com/hc/apps/privacy/product/en-us";
                            intent2.setData(Uri.parse(strL));
                            try {
                                aboutAppActivity.startActivity(intent2);
                            } catch (ActivityNotFoundException unused2) {
                                Log.e(AboutAppActivity.T, "Error opening browser: launch Web view");
                                aboutAppActivity.G(R.string.privacy_notice_summary, strL);
                                return;
                            }
                            break;
                        case 2:
                            aboutAppActivity.H(aboutAppActivity.R);
                            break;
                        case 3:
                            aboutAppActivity.H(aboutAppActivity.S);
                            break;
                        default:
                            String str4 = AboutAppActivity.T;
                            aboutAppActivity.getH().c();
                            break;
                    }
                }
            });
            ActivityAboutAppBinding activityAboutAppBinding12 = this.K;
            if (activityAboutAppBinding12 == null) {
                Intrinsics.f("mBinding");
                throw null;
            }
            activityAboutAppBinding12.G.setOnClickListener(new View.OnClickListener(this) { // from class: b
                public final /* synthetic */ AboutAppActivity g;

                {
                    this.g = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i6 = i5;
                    AboutAppActivity aboutAppActivity = this.g;
                    switch (i6) {
                        case 0:
                            String str2 = AboutAppActivity.T;
                            Intent intent = new Intent("android.intent.action.VIEW");
                            intent.setData(Uri.parse("https://help.motorola.com/hc/apps/settings/privacy/en-us/terms.html"));
                            try {
                                aboutAppActivity.startActivity(intent);
                            } catch (ActivityNotFoundException unused) {
                                Log.e(AboutAppActivity.T, "Error opening browser: launch Web view");
                                aboutAppActivity.G(R.string.user_agreement, "https://help.motorola.com/hc/apps/settings/privacy/en-us/terms.html");
                                return;
                            }
                            break;
                        case 1:
                            String str3 = AboutAppActivity.T;
                            Intent intent2 = new Intent("android.intent.action.VIEW");
                            String language = Locale.getDefault().getLanguage();
                            language.getClass();
                            Locale locale = Locale.ROOT;
                            String lowerCase = language.toLowerCase(locale);
                            lowerCase.getClass();
                            String country = Locale.getDefault().getCountry();
                            country.getClass();
                            String lowerCase2 = country.toLowerCase(locale);
                            lowerCase2.getClass();
                            Set set = Utils.b;
                            StringBuilder sb = new StringBuilder();
                            sb.append(lowerCase);
                            sb.append("-");
                            sb.append(lowerCase2);
                            String strL = set.contains(sb.toString()) ? l.l("https://help.motorola.com/hc/apps/privacy/product/", lowerCase, "-", lowerCase2) : "https://help.motorola.com/hc/apps/privacy/product/en-us";
                            intent2.setData(Uri.parse(strL));
                            try {
                                aboutAppActivity.startActivity(intent2);
                            } catch (ActivityNotFoundException unused2) {
                                Log.e(AboutAppActivity.T, "Error opening browser: launch Web view");
                                aboutAppActivity.G(R.string.privacy_notice_summary, strL);
                                return;
                            }
                            break;
                        case 2:
                            aboutAppActivity.H(aboutAppActivity.R);
                            break;
                        case 3:
                            aboutAppActivity.H(aboutAppActivity.S);
                            break;
                        default:
                            String str4 = AboutAppActivity.T;
                            aboutAppActivity.getH().c();
                            break;
                    }
                }
            });
            F().h.e(this, new AboutAppActivity$sam$androidx_lifecycle_Observer$0(new Function1(this) { // from class: a
                public final /* synthetic */ AboutAppActivity g;

                {
                    this.g = this;
                }

                /* JADX WARN: Code duplicated, block: B:43:0x009f  */
                @Override // kotlin.jvm.functions.Function1
                public final Object i(Object obj) {
                    long jLongValue;
                    Long lE0;
                    int i6 = i2;
                    Unit unit = Unit.a;
                    AboutAppActivity aboutAppActivity = this.g;
                    switch (i6) {
                        case 0:
                            String str2 = (String) obj;
                            String str3 = AboutAppActivity.T;
                            str2.getClass();
                            int length = str2.length();
                            ActivityAboutAppBinding activityAboutAppBinding13 = aboutAppActivity.K;
                            if (length == 0) {
                                if (activityAboutAppBinding13 == null) {
                                    Intrinsics.f("mBinding");
                                    throw null;
                                }
                                activityAboutAppBinding13.B.setTitle(aboutAppActivity.getString(R.string.about));
                            } else {
                                if (activityAboutAppBinding13 == null) {
                                    Intrinsics.f("mBinding");
                                    throw null;
                                }
                                activityAboutAppBinding13.B.setTitle(str2);
                            }
                            return unit;
                        case 1:
                            HardwareDetails hardwareDetails = (HardwareDetails) obj;
                            if (hardwareDetails != null) {
                                String str4 = AboutAppActivity.T;
                                String fwVersion = hardwareDetails.getFwVersion();
                                if (fwVersion == null || (lE0 = StringsKt.e0(fwVersion)) == null) {
                                    jLongValue = 0;
                                } else {
                                    jLongValue = lE0.longValue();
                                }
                            } else {
                                jLongValue = 0;
                            }
                            aboutAppActivity.Q = jLongValue;
                            return unit;
                        case 2:
                            String str5 = AboutAppActivity.T;
                            String modelId = ((BudsEntity) obj).getModelId();
                            MotoBudsModel.Companion companion2 = MotoBudsModel.i;
                            boolean zA = Intrinsics.a(modelId, "XT2545-1");
                            ActivityAboutAppBinding activityAboutAppBinding14 = aboutAppActivity.K;
                            if (zA) {
                                if (activityAboutAppBinding14 == null) {
                                    Intrinsics.f("mBinding");
                                    throw null;
                                }
                                activityAboutAppBinding14.G.setVisibility(0);
                            } else {
                                if (activityAboutAppBinding14 == null) {
                                    Intrinsics.f("mBinding");
                                    throw null;
                                }
                                activityAboutAppBinding14.G.setVisibility(8);
                            }
                            return unit;
                        case 3:
                            String str6 = (String) obj;
                            ActivityAboutAppBinding activityAboutAppBinding15 = aboutAppActivity.K;
                            if (activityAboutAppBinding15 != null) {
                                activityAboutAppBinding15.B.setTitle(str6);
                                return unit;
                            }
                            Intrinsics.f("mBinding");
                            throw null;
                        default:
                            Boolean bool = (Boolean) obj;
                            ActivityAboutAppBinding activityAboutAppBinding16 = aboutAppActivity.K;
                            if (activityAboutAppBinding16 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            AppBarLayout appBarLayout2 = activityAboutAppBinding16.E;
                            bool.getClass();
                            appBarLayout2.e(bool.booleanValue(), false, true);
                            boolean zBooleanValue = bool.booleanValue();
                            ActivityAboutAppBinding activityAboutAppBinding17 = aboutAppActivity.K;
                            if (zBooleanValue) {
                                if (activityAboutAppBinding17 == null) {
                                    Intrinsics.f("mBinding");
                                    throw null;
                                }
                                AppBarLayout appBarLayout3 = activityAboutAppBinding17.E;
                                appBarLayout3.getClass();
                                ViewUtils.b(appBarLayout3);
                            } else {
                                if (activityAboutAppBinding17 == null) {
                                    Intrinsics.f("mBinding");
                                    throw null;
                                }
                                AppBarLayout appBarLayout4 = activityAboutAppBinding17.E;
                                appBarLayout4.getClass();
                                ViewUtils.a(appBarLayout4);
                            }
                            return unit;
                    }
                }
            }));
            F().i.e(this, new AboutAppActivity$sam$androidx_lifecycle_Observer$0(new Function1(this) { // from class: a
                public final /* synthetic */ AboutAppActivity g;

                {
                    this.g = this;
                }

                /* JADX WARN: Code duplicated, block: B:43:0x009f  */
                @Override // kotlin.jvm.functions.Function1
                public final Object i(Object obj) {
                    long jLongValue;
                    Long lE0;
                    int i6 = i4;
                    Unit unit = Unit.a;
                    AboutAppActivity aboutAppActivity = this.g;
                    switch (i6) {
                        case 0:
                            String str2 = (String) obj;
                            String str3 = AboutAppActivity.T;
                            str2.getClass();
                            int length = str2.length();
                            ActivityAboutAppBinding activityAboutAppBinding13 = aboutAppActivity.K;
                            if (length == 0) {
                                if (activityAboutAppBinding13 == null) {
                                    Intrinsics.f("mBinding");
                                    throw null;
                                }
                                activityAboutAppBinding13.B.setTitle(aboutAppActivity.getString(R.string.about));
                            } else {
                                if (activityAboutAppBinding13 == null) {
                                    Intrinsics.f("mBinding");
                                    throw null;
                                }
                                activityAboutAppBinding13.B.setTitle(str2);
                            }
                            return unit;
                        case 1:
                            HardwareDetails hardwareDetails = (HardwareDetails) obj;
                            if (hardwareDetails != null) {
                                String str4 = AboutAppActivity.T;
                                String fwVersion = hardwareDetails.getFwVersion();
                                if (fwVersion == null || (lE0 = StringsKt.e0(fwVersion)) == null) {
                                    jLongValue = 0;
                                } else {
                                    jLongValue = lE0.longValue();
                                }
                            } else {
                                jLongValue = 0;
                            }
                            aboutAppActivity.Q = jLongValue;
                            return unit;
                        case 2:
                            String str5 = AboutAppActivity.T;
                            String modelId = ((BudsEntity) obj).getModelId();
                            MotoBudsModel.Companion companion2 = MotoBudsModel.i;
                            boolean zA = Intrinsics.a(modelId, "XT2545-1");
                            ActivityAboutAppBinding activityAboutAppBinding14 = aboutAppActivity.K;
                            if (zA) {
                                if (activityAboutAppBinding14 == null) {
                                    Intrinsics.f("mBinding");
                                    throw null;
                                }
                                activityAboutAppBinding14.G.setVisibility(0);
                            } else {
                                if (activityAboutAppBinding14 == null) {
                                    Intrinsics.f("mBinding");
                                    throw null;
                                }
                                activityAboutAppBinding14.G.setVisibility(8);
                            }
                            return unit;
                        case 3:
                            String str6 = (String) obj;
                            ActivityAboutAppBinding activityAboutAppBinding15 = aboutAppActivity.K;
                            if (activityAboutAppBinding15 != null) {
                                activityAboutAppBinding15.B.setTitle(str6);
                                return unit;
                            }
                            Intrinsics.f("mBinding");
                            throw null;
                        default:
                            Boolean bool = (Boolean) obj;
                            ActivityAboutAppBinding activityAboutAppBinding16 = aboutAppActivity.K;
                            if (activityAboutAppBinding16 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            AppBarLayout appBarLayout2 = activityAboutAppBinding16.E;
                            bool.getClass();
                            appBarLayout2.e(bool.booleanValue(), false, true);
                            boolean zBooleanValue = bool.booleanValue();
                            ActivityAboutAppBinding activityAboutAppBinding17 = aboutAppActivity.K;
                            if (zBooleanValue) {
                                if (activityAboutAppBinding17 == null) {
                                    Intrinsics.f("mBinding");
                                    throw null;
                                }
                                AppBarLayout appBarLayout3 = activityAboutAppBinding17.E;
                                appBarLayout3.getClass();
                                ViewUtils.b(appBarLayout3);
                            } else {
                                if (activityAboutAppBinding17 == null) {
                                    Intrinsics.f("mBinding");
                                    throw null;
                                }
                                AppBarLayout appBarLayout4 = activityAboutAppBinding17.E;
                                appBarLayout4.getClass();
                                ViewUtils.a(appBarLayout4);
                            }
                            return unit;
                    }
                }
            }));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
