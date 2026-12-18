package com.motorola.motobuds.widget;

import android.app.PendingIntent;
import android.bluetooth.BluetoothDevice;
import android.content.Context;
import android.content.Intent;
import android.widget.RemoteViews;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import com.motorola.buds.core.database.BudsDatabaseManager;
import com.motorola.motobuds.R;
import com.motorola.motobuds.common.BluetoothUtils;
import com.motorola.motobuds.common.MotoBudsPreferencesManager;
import com.motorola.motobuds.ui.activity.BudsDetailedInfoActivity;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@Singleton
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0017\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/motobuds/widget/WidgetViewProvider;", "", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public class WidgetViewProvider {
    public final Context a;
    public MotoBudsPreferencesManager b;
    public BudsDatabaseManager c;
    public BluetoothUtils d;

    public WidgetViewProvider(Context context) {
        this.a = context;
    }

    public static void c(RemoteViews remoteViews, int i, String str) {
        if (str == null || str.length() == 0) {
            return;
        }
        remoteViews.setTextViewText(i, str);
    }

    public final MotoBudsPreferencesManager a() {
        MotoBudsPreferencesManager motoBudsPreferencesManager = this.b;
        if (motoBudsPreferencesManager != null) {
            return motoBudsPreferencesManager;
        }
        Intrinsics.f("mMotoBudsPreferencesManager");
        throw null;
    }

    public final void b(Context context, RemoteViews remoteViews, int i, int i2) {
        context.getClass();
        if (WidgetUtil.k(a())) {
            if (i == 0) {
                remoteViews.setTextViewText(R.id.text_widget_anc_status, context.getResources().getString(R.string.off));
                remoteViews.setViewVisibility(R.id.layout_anc_off_selected, 0);
                remoteViews.setOnClickPendingIntent(R.id.layout_anc_off_selected, null);
                remoteViews.setViewVisibility(R.id.layout_anc_off_unselected, 8);
                remoteViews.setViewVisibility(R.id.layout_anc_transparency_selected, 8);
                remoteViews.setViewVisibility(R.id.layout_adaptive_hearing_selected, 8);
                remoteViews.setViewVisibility(R.id.layout_noise_cancellation_selected, 8);
                remoteViews.setViewVisibility(R.id.layout_anc_transparency_unselected, 0);
                remoteViews.setViewVisibility(R.id.layout_adaptive_hearing_unselected, 0);
                remoteViews.setViewVisibility(R.id.layout_noise_cancellation_unselected, 0);
                return;
            }
            if (i != 1) {
                if (i != 2) {
                    return;
                }
                remoteViews.setTextViewText(R.id.text_widget_anc_status, context.getResources().getString(R.string.transparency));
                remoteViews.setViewVisibility(R.id.layout_anc_transparency_selected, 0);
                remoteViews.setOnClickPendingIntent(R.id.layout_anc_transparency_selected, null);
                remoteViews.setViewVisibility(R.id.layout_anc_transparency_unselected, 8);
                remoteViews.setViewVisibility(R.id.layout_anc_off_selected, 8);
                remoteViews.setViewVisibility(R.id.layout_adaptive_hearing_selected, 8);
                remoteViews.setViewVisibility(R.id.layout_noise_cancellation_selected, 8);
                remoteViews.setViewVisibility(R.id.layout_anc_off_unselected, 0);
                remoteViews.setViewVisibility(R.id.layout_adaptive_hearing_unselected, 0);
                remoteViews.setViewVisibility(R.id.layout_noise_cancellation_unselected, 0);
                return;
            }
            if (i2 == 1) {
                remoteViews.setTextViewText(R.id.text_widget_anc_status, context.getResources().getString(R.string.adaptive));
                remoteViews.setViewVisibility(R.id.layout_adaptive_hearing_selected, 0);
                remoteViews.setOnClickPendingIntent(R.id.layout_adaptive_hearing_selected, null);
                remoteViews.setViewVisibility(R.id.layout_adaptive_hearing_unselected, 8);
                remoteViews.setViewVisibility(R.id.layout_anc_off_selected, 8);
                remoteViews.setViewVisibility(R.id.layout_anc_transparency_selected, 8);
                remoteViews.setViewVisibility(R.id.layout_noise_cancellation_selected, 8);
                remoteViews.setViewVisibility(R.id.layout_anc_off_unselected, 0);
                remoteViews.setViewVisibility(R.id.layout_anc_transparency_unselected, 0);
                remoteViews.setViewVisibility(R.id.layout_noise_cancellation_unselected, 0);
                return;
            }
            if (i2 != 3) {
                return;
            }
            remoteViews.setTextViewText(R.id.text_widget_anc_status, context.getResources().getString(R.string.noise_cancellation_title));
            remoteViews.setViewVisibility(R.id.layout_noise_cancellation_selected, 0);
            remoteViews.setOnClickPendingIntent(R.id.layout_noise_cancellation_selected, null);
            remoteViews.setViewVisibility(R.id.layout_noise_cancellation_unselected, 8);
            remoteViews.setViewVisibility(R.id.layout_anc_off_selected, 8);
            remoteViews.setViewVisibility(R.id.layout_anc_transparency_selected, 8);
            remoteViews.setViewVisibility(R.id.layout_adaptive_hearing_selected, 8);
            remoteViews.setViewVisibility(R.id.layout_anc_off_unselected, 0);
            remoteViews.setViewVisibility(R.id.layout_anc_transparency_unselected, 0);
            remoteViews.setViewVisibility(R.id.layout_adaptive_hearing_unselected, 0);
        }
    }

    public final void d(RemoteViews remoteViews, int i, String str) {
        if (WidgetUtil.k(a())) {
            remoteViews.setOnClickPendingIntent(i, WidgetUtil.e(i, this.a, str));
        }
    }

    public final void f(RemoteViews remoteViews, String str) {
        Intent launchIntentForPackage;
        Context context = this.a;
        if (str != null) {
            BluetoothUtils bluetoothUtils = this.d;
            if (bluetoothUtils == null) {
                Intrinsics.f("mBluetoothUtils");
                throw null;
            }
            BluetoothDevice bluetoothDeviceB = bluetoothUtils.b(str);
            launchIntentForPackage = new Intent(context, (Class<?>) BudsDetailedInfoActivity.class);
            launchIntentForPackage.addFlags(67108864);
            launchIntentForPackage.putExtra("macAddress", bluetoothDeviceB.getAddress()).getClass();
        } else {
            launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage(context.getPackageName());
            if (launchIntentForPackage != null) {
                launchIntentForPackage.setPackage(context.getPackageName());
            }
        }
        PendingIntent activity = PendingIntent.getActivity(context, R.id.layout_root, launchIntentForPackage, 201326592);
        activity.getClass();
        remoteViews.setOnClickPendingIntent(R.id.layout_root, activity);
    }
}
