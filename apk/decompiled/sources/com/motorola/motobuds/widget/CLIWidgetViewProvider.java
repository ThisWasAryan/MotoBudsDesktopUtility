package com.motorola.motobuds.widget;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.widget.RemoteViews;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import com.motorola.buds.core.database.BudsDatabaseManager;
import com.motorola.motobuds.R;
import com.motorola.motobuds.common.Logger;
import com.motorola.motobuds.common.Utils;
import defpackage.j;
import java.util.Set;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.Triple;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/motobuds/widget/CLIWidgetViewProvider;", "Lcom/motorola/motobuds/widget/WidgetViewProvider;", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@Singleton
@SourceDebugExtension
public final class CLIWidgetViewProvider extends WidgetViewProvider {
    public final Context e;

    public CLIWidgetViewProvider(Context context) {
        super(context);
        this.e = context;
    }

    public final RemoteViews g(WidgetUtil.BudData budData) throws Throwable {
        budData.getClass();
        Context context = this.e;
        RemoteViews remoteViews = new RemoteViews(context.getPackageName(), R.layout.bud_cli_widget);
        Integer connectionStatus = budData.getConnectionStatus();
        Context context2 = this.a;
        if (connectionStatus == null || connectionStatus.intValue() != 2) {
            boolean z = Logger.a;
            Log.d(Logger.Companion.a(), "Get CLI view for disconnected");
            remoteViews.setViewVisibility(R.id.widget_cli_connect, 8);
            remoteViews.setViewVisibility(R.id.widget_cli_disconnect, 0);
            String strC = a().c();
            if (strC == null || strC.length() == 0) {
                return remoteViews;
            }
            remoteViews.setTextViewText(R.id.text_connection_status, context2.getText(R.string.connection_text_disconnected));
            BudsDatabaseManager budsDatabaseManager = this.c;
            if (budsDatabaseManager == null) {
                Intrinsics.f("mBudsDatabaseManager");
                throw null;
            }
            String strC2 = WidgetUtil.c(budsDatabaseManager, a(), budData);
            if (strC2 == null) {
                strC2 = a().c();
            }
            WidgetViewProvider.c(remoteViews, R.id.text_bud_name_disconnect, strC2);
            return remoteViews;
        }
        boolean z2 = Logger.a;
        Log.d(Logger.Companion.a(), "Get CLI view for connected");
        remoteViews.setViewVisibility(R.id.widget_cli_disconnect, 8);
        remoteViews.setViewVisibility(R.id.widget_cli_connect, 0);
        remoteViews.setTextViewText(R.id.text_connection_status_connect, context2.getText(R.string.connection_text_connected));
        BudsDatabaseManager budsDatabaseManager2 = this.c;
        if (budsDatabaseManager2 == null) {
            Intrinsics.f("mBudsDatabaseManager");
            throw null;
        }
        WidgetViewProvider.c(remoteViews, R.id.text_bud_name_connect, WidgetUtil.c(budsDatabaseManager2, a(), budData));
        int i = !WidgetUtil.k(a()) ? R.id.oboe_text_battery_start : R.id.text_battery_start;
        Set set = Utils.a;
        Triple batteryLevel = budData.getBatteryLevel();
        remoteViews.setTextViewText(i, Utils.f(batteryLevel != null ? (Integer) batteryLevel.f : null));
        int i2 = !WidgetUtil.k(a()) ? R.id.oboe_text_battery_center : R.id.text_battery_center;
        Triple batteryLevel2 = budData.getBatteryLevel();
        remoteViews.setTextViewText(i2, Utils.f(batteryLevel2 != null ? (Integer) batteryLevel2.g : null));
        int i3 = !WidgetUtil.k(a()) ? R.id.oboe_text_battery_end : R.id.text_battery_end;
        Triple batteryLevel3 = budData.getBatteryLevel();
        remoteViews.setTextViewText(i3, Utils.f(batteryLevel3 != null ? (Integer) batteryLevel3.h : null));
        Triple batteryLevel4 = budData.getBatteryLevel();
        h(remoteViews, batteryLevel4 != null ? (Integer) batteryLevel4.f : null, !WidgetUtil.k(a()) ? R.id.widget_oboe_layout_battery_left : R.id.widget_layout_battery_left, !WidgetUtil.k(a()) ? R.id.oboe_icon_battery_start : R.id.icon_battery_start);
        Triple batteryLevel5 = budData.getBatteryLevel();
        h(remoteViews, batteryLevel5 != null ? (Integer) batteryLevel5.g : null, !WidgetUtil.k(a()) ? R.id.widget_oboe_layout_battery_case : R.id.widget_layout_battery_case, !WidgetUtil.k(a()) ? R.id.oboe_icon_battery_center : R.id.icon_battery_center);
        Triple batteryLevel6 = budData.getBatteryLevel();
        h(remoteViews, batteryLevel6 != null ? (Integer) batteryLevel6.h : null, !WidgetUtil.k(a()) ? R.id.widget_oboe_layout_battery_right : R.id.widget_layout_battery_right, !WidgetUtil.k(a()) ? R.id.oboe_icon_battery_end : R.id.icon_battery_end);
        if (!WidgetUtil.k(a())) {
            remoteViews.setViewVisibility(R.id.widget_generic_description, 8);
            remoteViews.setViewVisibility(R.id.widget_oboe_description, 0);
            remoteViews.setViewVisibility(R.id.cli_app_icon, 8);
            remoteViews.setViewVisibility(R.id.oboe_cli_app_icon, 0);
            return remoteViews;
        }
        remoteViews.setViewVisibility(R.id.widget_generic_description, 0);
        remoteViews.setViewVisibility(R.id.cli_app_icon, 0);
        remoteViews.setViewVisibility(R.id.widget_oboe_description, 8);
        remoteViews.setViewVisibility(R.id.oboe_cli_app_icon, 8);
        d(remoteViews, R.id.layout_anc_off_unselected, "motorola.appwidget.action.APPWIDGET_ANC_CLICK_CLI");
        d(remoteViews, R.id.layout_anc_transparency_unselected, "motorola.appwidget.action.APPWIDGET_ANC_CLICK_CLI");
        d(remoteViews, R.id.layout_adaptive_hearing_unselected, "motorola.appwidget.action.APPWIDGET_ANC_CLICK_CLI");
        d(remoteViews, R.id.layout_noise_cancellation_unselected, "motorola.appwidget.action.APPWIDGET_ANC_CLICK_CLI");
        if (budData.getAncMode() != null && budData.getAncType() != null) {
            Integer ancMode = budData.getAncMode();
            ancMode.getClass();
            int iIntValue = ancMode.intValue();
            Integer ancType = budData.getAncType();
            ancType.getClass();
            b(context, remoteViews, iIntValue, ancType.intValue());
        }
        if (budData.getBothInEar()) {
            remoteViews.setViewVisibility(R.id.text_widget_anc_status, 0);
            remoteViews.setViewVisibility(R.id.text_widget_error, 8);
            remoteViews.setFloat(R.id.layout_mode, "setAlpha", 1.0f);
            return remoteViews;
        }
        remoteViews.setViewVisibility(R.id.text_widget_anc_status, 8);
        remoteViews.setViewVisibility(R.id.text_widget_error, 0);
        remoteViews.setFloat(R.id.layout_mode, "setAlpha", 0.5f);
        return remoteViews;
    }

    public final void h(RemoteViews remoteViews, Integer num, int i, int i2) {
        int iC;
        Drawable drawableMutate;
        if (num == null || num.intValue() < 0) {
            remoteViews.setViewVisibility(i, 4);
            return;
        }
        remoteViews.setViewVisibility(i, 0);
        int iIntValue = num.intValue();
        Context context = this.e;
        if (iIntValue >= 61) {
            iC = ContextCompat.c(context, R.color.batter_level_high);
        } else {
            iC = iIntValue >= 21 ? ContextCompat.c(context, R.color.battery_level_medium) : ContextCompat.c(context, R.color.battery_level_low);
        }
        Drawable drawableE = ContextCompat.e(context, R.drawable.ic_active);
        Bitmap bitmap = null;
        if (drawableE == null || (drawableMutate = drawableE.mutate()) == null) {
            drawableMutate = null;
        }
        if (drawableMutate != null) {
            DrawableCompat.i(drawableMutate, iC);
            DrawableCompat.k(drawableMutate, PorterDuff.Mode.SRC_IN);
        }
        if (drawableE != null) {
            int intrinsicWidth = drawableE.getIntrinsicWidth();
            int intrinsicHeight = drawableE.getIntrinsicHeight();
            if (drawableE instanceof BitmapDrawable) {
                BitmapDrawable bitmapDrawable = (BitmapDrawable) drawableE;
                if (bitmapDrawable.getBitmap() == null) {
                    j.x("bitmap is null");
                    return;
                }
                bitmap = (intrinsicWidth == bitmapDrawable.getBitmap().getWidth() && intrinsicHeight == bitmapDrawable.getBitmap().getHeight()) ? bitmapDrawable.getBitmap() : Bitmap.createScaledBitmap(bitmapDrawable.getBitmap(), intrinsicWidth, intrinsicHeight, true);
            } else {
                Rect bounds = drawableE.getBounds();
                int i3 = bounds.left;
                int i4 = bounds.top;
                int i5 = bounds.right;
                int i6 = bounds.bottom;
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(intrinsicWidth, intrinsicHeight, Bitmap.Config.ARGB_8888);
                drawableE.setBounds(0, 0, intrinsicWidth, intrinsicHeight);
                drawableE.draw(new Canvas(bitmapCreateBitmap));
                drawableE.setBounds(i3, i4, i5, i6);
                bitmap = bitmapCreateBitmap;
            }
        }
        remoteViews.setImageViewBitmap(i2, bitmap);
    }
}
