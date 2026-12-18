package com.motorola.motobuds.widget;

import android.appwidget.AppWidgetManager;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import com.motorola.motobuds.R;
import com.motorola.motobuds.common.Logger;
import dagger.hilt.android.AndroidEntryPoint;
import defpackage.e3;
import defpackage.wa;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobSupport;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/motorola/motobuds/widget/BudsResizeWidgetProvider;", "Landroid/appwidget/AppWidgetProvider;", "<init>", "()V", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@AndroidEntryPoint
@SourceDebugExtension
public final class BudsResizeWidgetProvider extends Hilt_BudsResizeWidgetProvider {
    public WidgetUpdateHandler c;

    public static void a(Context context, AppWidgetManager appWidgetManager, int i, boolean z) {
        int i2 = appWidgetManager.getAppWidgetOptions(i).getInt("appWidgetMinWidth", 0);
        int i3 = appWidgetManager.getAppWidgetOptions(i).getInt("appWidgetMinHeight", 0);
        int i4 = appWidgetManager.getAppWidgetOptions(i).getInt("appWidgetMaxWidth", 0);
        int i5 = appWidgetManager.getAppWidgetOptions(i).getInt("appWidgetMaxHeight", 0);
        boolean z2 = Logger.a;
        String strA = Logger.Companion.a();
        boolean z3 = context.getResources().getDisplayMetrics().widthPixels > 1280;
        float f = context.getResources().getDisplayMetrics().density;
        String string = context.getResources().getString(R.string.dimen_debug);
        StringBuilder sb = new StringBuilder("Is wider screen : ");
        sb.append(z3);
        sb.append(", Density: ");
        sb.append(f);
        sb.append(",MIN_WIDTH: ");
        wa.n(sb, i2, ", MIN_HEIGHT: ", i3, ", MAX_WIDTH: ");
        wa.n(sb, i4, ", MAX_HEIGHT: ", i5, " Dimen: ");
        sb.append(string);
        sb.append(" IsCLI: ");
        sb.append(z);
        sb.append(" appWidgetId: ");
        sb.append(i);
        Log.d(strA, sb.toString());
    }

    @Override // android.appwidget.AppWidgetProvider
    public final void onAppWidgetOptionsChanged(Context context, AppWidgetManager appWidgetManager, int i, Bundle bundle) {
        context.getClass();
        appWidgetManager.getClass();
        super.onAppWidgetOptionsChanged(context, appWidgetManager, i, bundle);
        boolean z = Logger.a;
        Log.d(Logger.Companion.a(), "onAppWidgetOptionsChanged.");
        boolean z2 = false;
        if (bundle != null && bundle.containsKey("motorola.cli_widget_host")) {
            z2 = bundle.getBoolean("motorola.cli_widget_host");
        }
        a(context, appWidgetManager, i, z2);
    }

    @Override // com.motorola.motobuds.widget.Hilt_BudsResizeWidgetProvider, android.appwidget.AppWidgetProvider, android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        super.onReceive(context, intent);
        if (context != null) {
            if ((intent != null ? intent.getAction() : null) == null) {
                return;
            }
            boolean z = Logger.a;
            e3.z("onReceive: ", intent.getAction(), Logger.Companion.a());
            if (this.c == null) {
                Intrinsics.f("mWidgetUpdateHandler");
                throw null;
            }
            if (WidgetUpdateHandler.f(intent.getAction())) {
                if (!Intrinsics.a(intent.getAction(), "motorola.appwidget.action.APPWIDGET_ADDED_FEEDBACK")) {
                    if (WidgetUtil.f(context).length == 0) {
                        return;
                    }
                }
                WidgetUpdateHandler widgetUpdateHandler = this.c;
                if (widgetUpdateHandler == null) {
                    Intrinsics.f("mWidgetUpdateHandler");
                    throw null;
                }
                String action = intent.getAction();
                if (WidgetUpdateHandler.f(action)) {
                    if (Intrinsics.a(action, "motorola.appwidget.action.APPWIDGET_ANC_CLICK") || Intrinsics.a(action, "motorola.appwidget.action.APPWIDGET_ANC_CLICK_CLI") || Intrinsics.a(action, "motorola.appwidget.action.APPWIDGET_ADDED_FEEDBACK") || WidgetUpdateHandler.l != -1) {
                        BuildersKt.c(widgetUpdateHandler.b, null, null, new WidgetUpdateHandler$enqueueUpdate$1(widgetUpdateHandler, intent, null), 3);
                        return;
                    }
                    Job job = widgetUpdateHandler.c;
                    if (job != null) {
                        ((JobSupport) job).i(null);
                    }
                    widgetUpdateHandler.c = BuildersKt.c(widgetUpdateHandler.b, null, null, new WidgetUpdateHandler$enqueueUpdate$2(widgetUpdateHandler, intent, null), 3);
                }
            }
        }
    }

    @Override // android.appwidget.AppWidgetProvider
    public final void onUpdate(Context context, AppWidgetManager appWidgetManager, int[] iArr) {
        context.getClass();
        appWidgetManager.getClass();
        iArr.getClass();
        super.onUpdate(context, appWidgetManager, iArr);
        boolean z = Logger.a;
        Log.d(Logger.Companion.a(), "onUpdate");
        for (int i : iArr) {
            Bundle appWidgetOptions = appWidgetManager.getAppWidgetOptions(i);
            a(context, appWidgetManager, i, appWidgetOptions.containsKey("motorola.cli_widget_host") ? appWidgetOptions.getBoolean("motorola.cli_widget_host") : false);
        }
    }
}
