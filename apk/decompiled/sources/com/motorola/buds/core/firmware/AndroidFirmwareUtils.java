package com.motorola.buds.core.firmware;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.core.app.NotificationCompat;
import androidx.core.content.ContextCompat;
import defpackage.e3;
import java.text.NumberFormat;
import java.util.Locale;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/buds/core/firmware/AndroidFirmwareUtils;", "", "buds-core_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class AndroidFirmwareUtils {
    public static Notification a(MotoBudsFirmwareService motoBudsFirmwareService, String str, String str2, String str3, Integer num, int i, int i2, PendingIntent pendingIntent) {
        String str4;
        str.getClass();
        Object systemService = motoBudsFirmwareService.getSystemService("notification");
        systemService.getClass();
        ((NotificationManager) systemService).createNotificationChannel(new NotificationChannel("1001", "Firmware Update", 3));
        int iC = ContextCompat.c(motoBudsFirmwareService, i2);
        if (num != null) {
            str4 = NumberFormat.getPercentInstance(Locale.getDefault()).format(((double) num.intValue()) / 100.0d);
        } else {
            str4 = null;
        }
        if (str4 != null) {
            str2 = e3.l(str2, " • ", str4);
        }
        NotificationCompat.Builder builder = new NotificationCompat.Builder(motoBudsFirmwareService, "1001");
        builder.v.icon = i;
        builder.e = NotificationCompat.Builder.b(str2);
        builder.f = NotificationCompat.Builder.b(str3);
        builder.g = pendingIntent;
        builder.q = iC;
        builder.c(8, true);
        if (num == null || num.intValue() == 100) {
            builder.c(16, true);
        } else {
            int iIntValue = num.intValue();
            builder.m = 100;
            builder.n = iIntValue;
            builder.c(2, true);
            builder.c(16, false);
        }
        Notification notificationA = builder.a();
        notificationA.getClass();
        return notificationA;
    }
}
