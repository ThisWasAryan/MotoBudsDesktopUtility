package com.motorola.motobuds.widget;

import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RemoteViews;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import com.motorola.buds.core.database.BudsDatabaseManager;
import com.motorola.motobuds.R;
import com.motorola.motobuds.common.MotoBudsModel;
import com.motorola.motobuds.features.AccentColorConfig;
import com.motorola.motobuds.features.BudsFeatureManager;
import com.motorola.motobuds.features.BudsFeaturesConfig;
import com.motorola.motobuds.features.DeviceVariation;
import dagger.hilt.android.AndroidEntryPoint;
import defpackage.e3;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/motorola/motobuds/widget/WidgetPreviewActivity;", "Landroidx/activity/ComponentActivity;", "<init>", "()V", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@AndroidEntryPoint
public final class WidgetPreviewActivity extends Hilt_WidgetPreviewActivity {
    public HomeWidgetViewProvider D;
    public BudsFeatureManager E;

    /* JADX WARN: Code duplicated, block: B:109:0x035d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:110:0x0353 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:29:0x0168  */
    /* JADX WARN: Code duplicated, block: B:32:0x0175  */
    /* JADX WARN: Code duplicated, block: B:36:0x0185  */
    /* JADX WARN: Code duplicated, block: B:39:0x0206  */
    /* JADX WARN: Code duplicated, block: B:42:0x0243 A[Catch: Exception -> 0x0295, TryCatch #2 {Exception -> 0x0295, blocks: (B:40:0x0236, B:42:0x0243, B:44:0x0247, B:76:0x029e, B:81:0x02bf, B:71:0x028f, B:77:0x02a4, B:80:0x02b6), top: B:106:0x0236 }] */
    /* JADX WARN: Code duplicated, block: B:44:0x0247 A[Catch: Exception -> 0x0295, TryCatch #2 {Exception -> 0x0295, blocks: (B:40:0x0236, B:42:0x0243, B:44:0x0247, B:76:0x029e, B:81:0x02bf, B:71:0x028f, B:77:0x02a4, B:80:0x02b6), top: B:106:0x0236 }] */
    /* JADX WARN: Code duplicated, block: B:46:0x025b  */
    /* JADX WARN: Code duplicated, block: B:79:0x02af A[ADDED_TO_REGION, REMOVE] */
    /* JADX WARN: Instruction removed from duplicated block: B:36:0x0185, please report this as an issue */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.motorola.motobuds.widget.Hilt_WidgetPreviewActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        int i;
        int i2;
        List listH;
        List<Pair> list;
        Map<String, AccentColorConfig> vdlAccentColors;
        List<String> listG;
        int i3;
        int i4;
        WidgetUtil.BudData budData;
        int i5;
        int iIntValue;
        Integer num;
        Integer num2;
        Integer num3;
        RemoteViews remoteViews;
        HomeWidgetViewProvider homeWidgetViewProvider;
        BudsDatabaseManager budsDatabaseManager;
        Pair pair;
        Set<String> setKeySet;
        Integer num4 = 358;
        Integer num5 = 100;
        Integer num6 = 162;
        super.onCreate(bundle);
        ScrollView scrollView = new ScrollView(this);
        LinearLayout linearLayout = new LinearLayout(this);
        boolean z = true;
        linearLayout.setOrientation(1);
        linearLayout.setBackgroundColor(Color.parseColor("#121212"));
        linearLayout.setPadding(32, 32, 32, 32);
        scrollView.addView(linearLayout);
        setContentView(scrollView);
        BudsFeatureManager budsFeatureManager = this.E;
        if (budsFeatureManager == null) {
            Intrinsics.f("budsFeatureManager");
            throw null;
        }
        BudsFeaturesConfig budsFeaturesConfig = budsFeatureManager.b.b;
        List<DeviceVariation> devices = budsFeaturesConfig != null ? budsFeaturesConfig.getDevices() : null;
        if (devices == null || devices.isEmpty()) {
            TextView textView = new TextView(this);
            textView.setText("No devices found in features manager.");
            textView.setTextColor(-65536);
            linearLayout.addView(textView);
            return;
        }
        for (DeviceVariation deviceVariation : devices) {
            boolean zW = StringsKt.w(deviceVariation.getInternalName(), "oboe", z);
            int i6 = R.layout.bud_large_widget_oboe_low_power;
            int i7 = R.layout.bud_large_widget_oboe;
            int i8 = R.layout.bud_large_widget_low_power;
            int i9 = R.layout.bud_large_widget;
            int i10 = R.layout.bud_medium_widget_oboe_low_power;
            int i11 = R.layout.bud_medium_widget_oboe;
            int i12 = R.layout.bud_medium_widget_low_power;
            int i13 = R.layout.bud_medium_widget;
            if (zW) {
                i = R.layout.bud_small_widget_oboe_low_power;
            } else {
                String modelId = deviceVariation.getModelId();
                if (modelId != null) {
                    MotoBudsModel.Companion companion = MotoBudsModel.i;
                    i = R.layout.bud_small_widget_oboe_low_power;
                    if (modelId.equalsIgnoreCase("XT2545-1") == z) {
                    }
                    list = listH;
                    vdlAccentColors = deviceVariation.getVdlAccentColors();
                    if (vdlAccentColors != null || (setKeySet = vdlAccentColors.keySet()) == null) {
                        listG = CollectionsKt.G("0");
                    } else {
                        listG = CollectionsKt.k0(setKeySet);
                    }
                    for (String str : listG) {
                        TextView textView2 = new TextView(this);
                        textView2.setText(e3.m("--- Model: ", deviceVariation.getModelId(), " | Color: ", str, " ---"));
                        textView2.setTextColor(-256);
                        textView2.setTextSize(20.0f);
                        i3 = 64;
                        i4 = 16;
                        textView2.setPadding(0, 64, 0, 16);
                        textView2.setTypeface(Typeface.DEFAULT_BOLD);
                        linearLayout.addView(textView2);
                        budData = new WidgetUtil.BudData("00:11:22:33:44:55", deviceVariation.getInternalName() + " (Preview)", 2, new Triple(num5, 80, num5), Integer.valueOf((int) z), 3, true, deviceVariation.getModelId(), str);
                        for (Pair pair2 : list) {
                            i5 = i3;
                            String str2 = (String) pair2.f;
                            iIntValue = ((Number) pair2.g).intValue();
                            TextView textView3 = new TextView(this);
                            textView3.setText(str2);
                            textView3.setTextColor(-1);
                            textView3.setTextSize(14.0f);
                            num = num5;
                            textView3.setPadding(0, 32, 0, i4);
                            linearLayout.addView(textView3);
                            try {
                                remoteViews = new RemoteViews(getPackageName(), iIntValue);
                                homeWidgetViewProvider = this.D;
                                if (homeWidgetViewProvider == null) {
                                    Intrinsics.f("homeWidgetViewProvider");
                                    throw null;
                                }
                                budsDatabaseManager = homeWidgetViewProvider.c;
                                if (budsDatabaseManager == null) {
                                    Intrinsics.f("mBudsDatabaseManager");
                                    throw null;
                                }
                                homeWidgetViewProvider.g(remoteViews, budData, WidgetUtil.c(budsDatabaseManager, homeWidgetViewProvider.a(), budData));
                                View viewApply = remoteViews.apply(this, linearLayout);
                                if (iIntValue != R.layout.bud_small_widget || iIntValue == R.layout.bud_small_widget_low_power || iIntValue == i2 || iIntValue == i) {
                                    pair = new Pair(num6, Integer.valueOf(i5));
                                } else if (iIntValue == i13 || iIntValue == i12 || iIntValue == i11 || iIntValue == i10) {
                                    pair = new Pair(num6, num6);
                                } else {
                                    pair = (iIntValue == i9 || iIntValue == i8 || iIntValue == i7 || iIntValue == i6) ? new Pair(num4, num6) : new Pair(num4, num6);
                                }
                                int iIntValue2 = ((Number) pair.f).intValue();
                                int iIntValue3 = ((Number) pair.g).intValue();
                                float f = getResources().getDisplayMetrics().density;
                                num2 = num4;
                                try {
                                    int iMin = Math.min((int) (iIntValue2 * f), getResources().getDisplayMetrics().widthPixels - ((int) (32.0f * f)));
                                    int i14 = (int) (iIntValue3 * f);
                                    FrameLayout frameLayout = new FrameLayout(this);
                                    int i15 = (int) (f * 16.0f);
                                    num3 = num6;
                                    try {
                                        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(iMin + i15, i15 + i14);
                                        layoutParams.gravity = 8388611;
                                        frameLayout.setLayoutParams(layoutParams);
                                        frameLayout.addView(viewApply, new FrameLayout.LayoutParams(iMin, i14));
                                        frameLayout.setPadding(8, 8, 8, 8);
                                        linearLayout.addView(frameLayout);
                                    } catch (Exception e) {
                                        e = e;
                                        Log.e("WidgetPreview", "Failed to render " + str2, e);
                                        TextView textView4 = new TextView(this);
                                        textView4.setText("Render Error: " + e.getMessage());
                                        textView4.setTextColor(-65536);
                                        linearLayout.addView(textView4);
                                    }
                                } catch (Exception e2) {
                                    e = e2;
                                    num3 = num6;
                                    Log.e("WidgetPreview", "Failed to render " + str2, e);
                                    TextView textView5 = new TextView(this);
                                    textView5.setText("Render Error: " + e.getMessage());
                                    textView5.setTextColor(-65536);
                                    linearLayout.addView(textView5);
                                    i3 = i5;
                                    num5 = num;
                                    num6 = num3;
                                    num4 = num2;
                                    i4 = 16;
                                    i6 = R.layout.bud_large_widget_oboe_low_power;
                                    i7 = R.layout.bud_large_widget_oboe;
                                    i8 = R.layout.bud_large_widget_low_power;
                                    i9 = R.layout.bud_large_widget;
                                    i10 = R.layout.bud_medium_widget_oboe_low_power;
                                    i11 = R.layout.bud_medium_widget_oboe;
                                    i12 = R.layout.bud_medium_widget_low_power;
                                    i13 = R.layout.bud_medium_widget;
                                    i = R.layout.bud_small_widget_oboe_low_power;
                                    i2 = R.layout.bud_small_widget_oboe;
                                }
                                i3 = i5;
                                num5 = num;
                                num6 = num3;
                                num4 = num2;
                                i4 = 16;
                                i6 = R.layout.bud_large_widget_oboe_low_power;
                                i7 = R.layout.bud_large_widget_oboe;
                                i8 = R.layout.bud_large_widget_low_power;
                                i9 = R.layout.bud_large_widget;
                                i10 = R.layout.bud_medium_widget_oboe_low_power;
                                i11 = R.layout.bud_medium_widget_oboe;
                                i12 = R.layout.bud_medium_widget_low_power;
                                i13 = R.layout.bud_medium_widget;
                                i = R.layout.bud_small_widget_oboe_low_power;
                                i2 = R.layout.bud_small_widget_oboe;
                            } catch (Exception e3) {
                                e = e3;
                                num2 = num4;
                            }
                        }
                        i6 = R.layout.bud_large_widget_oboe_low_power;
                        i7 = R.layout.bud_large_widget_oboe;
                        i8 = R.layout.bud_large_widget_low_power;
                        i9 = R.layout.bud_large_widget;
                        i10 = R.layout.bud_medium_widget_oboe_low_power;
                        i11 = R.layout.bud_medium_widget_oboe;
                        i12 = R.layout.bud_medium_widget_low_power;
                        i13 = R.layout.bud_medium_widget;
                        i = R.layout.bud_small_widget_oboe_low_power;
                        i2 = R.layout.bud_small_widget_oboe;
                    }
                    z = z;
                } else {
                    i = R.layout.bud_small_widget_oboe_low_power;
                }
                Pair pair3 = new Pair("2x1 Default", Integer.valueOf(R.layout.bud_small_widget));
                Pair pair4 = new Pair("2x1 Low Power", Integer.valueOf(R.layout.bud_small_widget_low_power));
                Pair pair5 = new Pair("2x2 Default", Integer.valueOf(R.layout.bud_medium_widget));
                i2 = R.layout.bud_small_widget_oboe;
                listH = CollectionsKt.H(pair3, pair4, pair5, new Pair("2x2 Low Power", Integer.valueOf(R.layout.bud_medium_widget_low_power)), new Pair("4x2 Default", Integer.valueOf(R.layout.bud_large_widget)), new Pair("4x2 Low Power", Integer.valueOf(R.layout.bud_large_widget_low_power)));
                list = listH;
                vdlAccentColors = deviceVariation.getVdlAccentColors();
                if (vdlAccentColors != null) {
                    listG = CollectionsKt.G("0");
                } else {
                    listG = CollectionsKt.G("0");
                }
                while (r8.hasNext()) {
                    TextView textView6 = new TextView(this);
                    textView6.setText(e3.m("--- Model: ", deviceVariation.getModelId(), " | Color: ", str, " ---"));
                    textView6.setTextColor(-256);
                    textView6.setTextSize(20.0f);
                    i3 = 64;
                    i4 = 16;
                    textView6.setPadding(0, 64, 0, 16);
                    textView6.setTypeface(Typeface.DEFAULT_BOLD);
                    linearLayout.addView(textView6);
                    budData = new WidgetUtil.BudData("00:11:22:33:44:55", deviceVariation.getInternalName() + " (Preview)", 2, new Triple(num5, 80, num5), Integer.valueOf((int) z), 3, true, deviceVariation.getModelId(), str);
                    while (r15.hasNext()) {
                        i5 = i3;
                        String str3 = (String) pair2.f;
                        iIntValue = ((Number) pair2.g).intValue();
                        TextView textView7 = new TextView(this);
                        textView7.setText(str3);
                        textView7.setTextColor(-1);
                        textView7.setTextSize(14.0f);
                        num = num5;
                        textView7.setPadding(0, 32, 0, i4);
                        linearLayout.addView(textView7);
                        remoteViews = new RemoteViews(getPackageName(), iIntValue);
                        homeWidgetViewProvider = this.D;
                        if (homeWidgetViewProvider == null) {
                            Intrinsics.f("homeWidgetViewProvider");
                            throw null;
                        }
                        budsDatabaseManager = homeWidgetViewProvider.c;
                        if (budsDatabaseManager == null) {
                            Intrinsics.f("mBudsDatabaseManager");
                            throw null;
                        }
                        homeWidgetViewProvider.g(remoteViews, budData, WidgetUtil.c(budsDatabaseManager, homeWidgetViewProvider.a(), budData));
                        View viewApply2 = remoteViews.apply(this, linearLayout);
                        if (iIntValue != R.layout.bud_small_widget) {
                        }
                        pair = new Pair(num6, Integer.valueOf(i5));
                        int iIntValue4 = ((Number) pair.f).intValue();
                        int iIntValue5 = ((Number) pair.g).intValue();
                        float f2 = getResources().getDisplayMetrics().density;
                        num2 = num4;
                        int iMin2 = Math.min((int) (iIntValue4 * f2), getResources().getDisplayMetrics().widthPixels - ((int) (32.0f * f2)));
                        int i16 = (int) (iIntValue5 * f2);
                        FrameLayout frameLayout2 = new FrameLayout(this);
                        int i17 = (int) (f2 * 16.0f);
                        num3 = num6;
                        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(iMin2 + i17, i17 + i16);
                        layoutParams2.gravity = 8388611;
                        frameLayout2.setLayoutParams(layoutParams2);
                        frameLayout2.addView(viewApply2, new FrameLayout.LayoutParams(iMin2, i16));
                        frameLayout2.setPadding(8, 8, 8, 8);
                        linearLayout.addView(frameLayout2);
                        i3 = i5;
                        num5 = num;
                        num6 = num3;
                        num4 = num2;
                        i4 = 16;
                        i6 = R.layout.bud_large_widget_oboe_low_power;
                        i7 = R.layout.bud_large_widget_oboe;
                        i8 = R.layout.bud_large_widget_low_power;
                        i9 = R.layout.bud_large_widget;
                        i10 = R.layout.bud_medium_widget_oboe_low_power;
                        i11 = R.layout.bud_medium_widget_oboe;
                        i12 = R.layout.bud_medium_widget_low_power;
                        i13 = R.layout.bud_medium_widget;
                        i = R.layout.bud_small_widget_oboe_low_power;
                        i2 = R.layout.bud_small_widget_oboe;
                    }
                    i6 = R.layout.bud_large_widget_oboe_low_power;
                    i7 = R.layout.bud_large_widget_oboe;
                    i8 = R.layout.bud_large_widget_low_power;
                    i9 = R.layout.bud_large_widget;
                    i10 = R.layout.bud_medium_widget_oboe_low_power;
                    i11 = R.layout.bud_medium_widget_oboe;
                    i12 = R.layout.bud_medium_widget_low_power;
                    i13 = R.layout.bud_medium_widget;
                    i = R.layout.bud_small_widget_oboe_low_power;
                    i2 = R.layout.bud_small_widget_oboe;
                }
                z = z;
            }
            i2 = R.layout.bud_small_widget_oboe;
            listH = CollectionsKt.H(new Pair("2x1 Default", Integer.valueOf(R.layout.bud_small_widget_oboe)), new Pair("2x1 Low Power", Integer.valueOf(i)), new Pair("2x2 Default (No ANC)", Integer.valueOf(R.layout.bud_medium_widget_oboe)), new Pair("2x2 Low Power (No ANC)", Integer.valueOf(R.layout.bud_medium_widget_oboe_low_power)), new Pair("4x2 Default (No ANC)", Integer.valueOf(R.layout.bud_large_widget_oboe)), new Pair("4x2 Low Power (No ANC)", Integer.valueOf(R.layout.bud_large_widget_oboe_low_power)));
            list = listH;
            vdlAccentColors = deviceVariation.getVdlAccentColors();
            if (vdlAccentColors != null) {
                listG = CollectionsKt.G("0");
            } else {
                listG = CollectionsKt.G("0");
            }
            while (r8.hasNext()) {
                TextView textView8 = new TextView(this);
                textView8.setText(e3.m("--- Model: ", deviceVariation.getModelId(), " | Color: ", str, " ---"));
                textView8.setTextColor(-256);
                textView8.setTextSize(20.0f);
                i3 = 64;
                i4 = 16;
                textView8.setPadding(0, 64, 0, 16);
                textView8.setTypeface(Typeface.DEFAULT_BOLD);
                linearLayout.addView(textView8);
                budData = new WidgetUtil.BudData("00:11:22:33:44:55", deviceVariation.getInternalName() + " (Preview)", 2, new Triple(num5, 80, num5), Integer.valueOf((int) z), 3, true, deviceVariation.getModelId(), str);
                while (r15.hasNext()) {
                    i5 = i3;
                    String str4 = (String) pair2.f;
                    iIntValue = ((Number) pair2.g).intValue();
                    TextView textView9 = new TextView(this);
                    textView9.setText(str4);
                    textView9.setTextColor(-1);
                    textView9.setTextSize(14.0f);
                    num = num5;
                    textView9.setPadding(0, 32, 0, i4);
                    linearLayout.addView(textView9);
                    remoteViews = new RemoteViews(getPackageName(), iIntValue);
                    homeWidgetViewProvider = this.D;
                    if (homeWidgetViewProvider == null) {
                        Intrinsics.f("homeWidgetViewProvider");
                        throw null;
                    }
                    budsDatabaseManager = homeWidgetViewProvider.c;
                    if (budsDatabaseManager == null) {
                        Intrinsics.f("mBudsDatabaseManager");
                        throw null;
                    }
                    homeWidgetViewProvider.g(remoteViews, budData, WidgetUtil.c(budsDatabaseManager, homeWidgetViewProvider.a(), budData));
                    View viewApply3 = remoteViews.apply(this, linearLayout);
                    if (iIntValue != R.layout.bud_small_widget) {
                    }
                    pair = new Pair(num6, Integer.valueOf(i5));
                    int iIntValue6 = ((Number) pair.f).intValue();
                    int iIntValue7 = ((Number) pair.g).intValue();
                    float f3 = getResources().getDisplayMetrics().density;
                    num2 = num4;
                    int iMin3 = Math.min((int) (iIntValue6 * f3), getResources().getDisplayMetrics().widthPixels - ((int) (32.0f * f3)));
                    int i18 = (int) (iIntValue7 * f3);
                    FrameLayout frameLayout3 = new FrameLayout(this);
                    int i19 = (int) (f3 * 16.0f);
                    num3 = num6;
                    LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(iMin3 + i19, i19 + i18);
                    layoutParams3.gravity = 8388611;
                    frameLayout3.setLayoutParams(layoutParams3);
                    frameLayout3.addView(viewApply3, new FrameLayout.LayoutParams(iMin3, i18));
                    frameLayout3.setPadding(8, 8, 8, 8);
                    linearLayout.addView(frameLayout3);
                    i3 = i5;
                    num5 = num;
                    num6 = num3;
                    num4 = num2;
                    i4 = 16;
                    i6 = R.layout.bud_large_widget_oboe_low_power;
                    i7 = R.layout.bud_large_widget_oboe;
                    i8 = R.layout.bud_large_widget_low_power;
                    i9 = R.layout.bud_large_widget;
                    i10 = R.layout.bud_medium_widget_oboe_low_power;
                    i11 = R.layout.bud_medium_widget_oboe;
                    i12 = R.layout.bud_medium_widget_low_power;
                    i13 = R.layout.bud_medium_widget;
                    i = R.layout.bud_small_widget_oboe_low_power;
                    i2 = R.layout.bud_small_widget_oboe;
                }
                i6 = R.layout.bud_large_widget_oboe_low_power;
                i7 = R.layout.bud_large_widget_oboe;
                i8 = R.layout.bud_large_widget_low_power;
                i9 = R.layout.bud_large_widget;
                i10 = R.layout.bud_medium_widget_oboe_low_power;
                i11 = R.layout.bud_medium_widget_oboe;
                i12 = R.layout.bud_medium_widget_low_power;
                i13 = R.layout.bud_medium_widget;
                i = R.layout.bud_small_widget_oboe_low_power;
                i2 = R.layout.bud_small_widget_oboe;
            }
            z = z;
        }
    }
}
