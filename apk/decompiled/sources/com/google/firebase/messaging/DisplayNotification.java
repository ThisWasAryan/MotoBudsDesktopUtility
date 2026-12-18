package com.google.firebase.messaging;

import android.app.ActivityManager;
import android.app.KeyguardManager;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.media.RingtoneManager;
import android.net.Uri;
import android.os.Bundle;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import androidx.core.app.NotificationCompat;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.IconCompat;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import defpackage.q;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONArray;
import org.json.JSONException;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
class DisplayNotification {
    public final ExecutorService a;
    public final FirebaseMessagingService b;
    public final NotificationParams c;

    public DisplayNotification(FirebaseMessagingService firebaseMessagingService, NotificationParams notificationParams, ExecutorService executorService) {
        this.a = executorService;
        this.b = firebaseMessagingService;
        this.c = notificationParams;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0261  */
    /* JADX WARN: Code duplicated, block: B:103:0x026f  */
    /* JADX WARN: Code duplicated, block: B:105:0x027b  */
    /* JADX WARN: Code duplicated, block: B:108:0x0287  */
    /* JADX WARN: Code duplicated, block: B:109:0x028c  */
    /* JADX WARN: Code duplicated, block: B:111:0x028f  */
    /* JADX WARN: Code duplicated, block: B:112:0x029d  */
    /* JADX WARN: Code duplicated, block: B:114:0x02a3  */
    /* JADX WARN: Code duplicated, block: B:117:0x02ae  */
    /* JADX WARN: Code duplicated, block: B:118:0x02b0  */
    /* JADX WARN: Code duplicated, block: B:121:0x02ca  */
    /* JADX WARN: Code duplicated, block: B:127:0x02e8  */
    /* JADX WARN: Code duplicated, block: B:131:0x02f6  */
    /* JADX WARN: Code duplicated, block: B:135:0x030f  */
    /* JADX WARN: Code duplicated, block: B:136:0x0311  */
    /* JADX WARN: Code duplicated, block: B:138:0x033f  */
    /* JADX WARN: Code duplicated, block: B:144:0x036e  */
    /* JADX WARN: Code duplicated, block: B:149:0x0384  */
    /* JADX WARN: Code duplicated, block: B:151:0x0387  */
    /* JADX WARN: Code duplicated, block: B:154:0x03aa  */
    /* JADX WARN: Code duplicated, block: B:157:0x03bb  */
    /* JADX WARN: Code duplicated, block: B:158:0x03bd  */
    /* JADX WARN: Code duplicated, block: B:164:0x03e3  */
    /* JADX WARN: Code duplicated, block: B:167:0x03f3  */
    /* JADX WARN: Code duplicated, block: B:168:0x03f5  */
    /* JADX WARN: Code duplicated, block: B:174:0x041d  */
    /* JADX WARN: Code duplicated, block: B:177:0x042b  */
    /* JADX WARN: Code duplicated, block: B:178:0x042d  */
    /* JADX WARN: Code duplicated, block: B:180:0x0433  */
    /* JADX WARN: Code duplicated, block: B:182:0x044c  */
    /* JADX WARN: Code duplicated, block: B:188:0x0489  */
    /* JADX WARN: Code duplicated, block: B:190:0x048c  */
    /* JADX WARN: Code duplicated, block: B:193:0x049f  */
    /* JADX WARN: Code duplicated, block: B:196:0x04a8 A[Catch: NumberFormatException | JSONException -> 0x04c2, TryCatch #5 {NumberFormatException | JSONException -> 0x04c2, blocks: (B:194:0x04a1, B:196:0x04a8, B:198:0x04b1, B:199:0x04ba, B:200:0x04c1), top: B:271:0x04a1 }] */
    /* JADX WARN: Code duplicated, block: B:198:0x04b1 A[Catch: NumberFormatException | JSONException -> 0x04c2, LOOP:1: B:197:0x04af->B:198:0x04b1, LOOP_END, TryCatch #5 {NumberFormatException | JSONException -> 0x04c2, blocks: (B:194:0x04a1, B:196:0x04a8, B:198:0x04b1, B:199:0x04ba, B:200:0x04c1), top: B:271:0x04a1 }] */
    /* JADX WARN: Code duplicated, block: B:199:0x04ba A[Catch: NumberFormatException | JSONException -> 0x04c2, TryCatch #5 {NumberFormatException | JSONException -> 0x04c2, blocks: (B:194:0x04a1, B:196:0x04a8, B:198:0x04b1, B:199:0x04ba, B:200:0x04c1), top: B:271:0x04a1 }] */
    /* JADX WARN: Code duplicated, block: B:203:0x04db  */
    /* JADX WARN: Code duplicated, block: B:206:0x04eb  */
    /* JADX WARN: Code duplicated, block: B:207:0x04ed  */
    /* JADX WARN: Code duplicated, block: B:210:0x04f6 A[Catch: IllegalArgumentException -> 0x0513, JSONException -> 0x0544, TryCatch #13 {IllegalArgumentException -> 0x0513, JSONException -> 0x0544, blocks: (B:208:0x04f0, B:210:0x04f6, B:212:0x0502, B:215:0x0515, B:216:0x051c, B:217:0x051d, B:218:0x0524), top: B:280:0x04f0 }] */
    /* JADX WARN: Code duplicated, block: B:212:0x0502 A[Catch: IllegalArgumentException -> 0x0513, JSONException -> 0x0544, TryCatch #13 {IllegalArgumentException -> 0x0513, JSONException -> 0x0544, blocks: (B:208:0x04f0, B:210:0x04f6, B:212:0x0502, B:215:0x0515, B:216:0x051c, B:217:0x051d, B:218:0x0524), top: B:280:0x04f0 }] */
    /* JADX WARN: Code duplicated, block: B:215:0x0515 A[Catch: IllegalArgumentException -> 0x0513, JSONException -> 0x0544, TryCatch #13 {IllegalArgumentException -> 0x0513, JSONException -> 0x0544, blocks: (B:208:0x04f0, B:210:0x04f6, B:212:0x0502, B:215:0x0515, B:216:0x051c, B:217:0x051d, B:218:0x0524), top: B:280:0x04f0 }] */
    /* JADX WARN: Code duplicated, block: B:217:0x051d A[Catch: IllegalArgumentException -> 0x0513, JSONException -> 0x0544, TryCatch #13 {IllegalArgumentException -> 0x0513, JSONException -> 0x0544, blocks: (B:208:0x04f0, B:210:0x04f6, B:212:0x0502, B:215:0x0515, B:216:0x051c, B:217:0x051d, B:218:0x0524), top: B:280:0x04f0 }] */
    /* JADX WARN: Code duplicated, block: B:222:0x0559  */
    /* JADX WARN: Code duplicated, block: B:226:0x0571  */
    /* JADX WARN: Code duplicated, block: B:230:0x0586  */
    /* JADX WARN: Code duplicated, block: B:233:0x0590  */
    /* JADX WARN: Code duplicated, block: B:236:0x059a  */
    /* JADX WARN: Code duplicated, block: B:240:0x05b1  */
    /* JADX WARN: Code duplicated, block: B:246:0x05d8  */
    /* JADX WARN: Code duplicated, block: B:247:0x05da A[Catch: ExecutionException -> 0x0602, TimeoutException -> 0x0604, InterruptedException -> 0x060d, TryCatch #11 {InterruptedException -> 0x060d, ExecutionException -> 0x0602, TimeoutException -> 0x0604, blocks: (B:244:0x05c9, B:248:0x05e2, B:252:0x05f6, B:251:0x05ee, B:247:0x05da), top: B:281:0x05c9 }] */
    /* JADX WARN: Code duplicated, block: B:250:0x05eb  */
    /* JADX WARN: Code duplicated, block: B:251:0x05ee A[Catch: ExecutionException -> 0x0602, TimeoutException -> 0x0604, InterruptedException -> 0x060d, TryCatch #11 {InterruptedException -> 0x060d, ExecutionException -> 0x0602, TimeoutException -> 0x0604, blocks: (B:244:0x05c9, B:248:0x05e2, B:252:0x05f6, B:251:0x05ee, B:247:0x05da), top: B:281:0x05c9 }] */
    /* JADX WARN: Code duplicated, block: B:261:0x0639  */
    /* JADX WARN: Code duplicated, block: B:269:0x045e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:271:0x04a1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:276:0x0376 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:278:0x034f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:281:0x05c9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:48:0x011a  */
    /* JADX WARN: Code duplicated, block: B:51:0x0121  */
    /* JADX WARN: Code duplicated, block: B:52:0x0127  */
    /* JADX WARN: Code duplicated, block: B:55:0x0134  */
    /* JADX WARN: Code duplicated, block: B:57:0x0146  */
    /* JADX WARN: Code duplicated, block: B:58:0x014e  */
    /* JADX WARN: Code duplicated, block: B:88:0x0212  */
    /* JADX WARN: Code duplicated, block: B:91:0x021f  */
    /* JADX WARN: Code duplicated, block: B:92:0x0221  */
    /* JADX WARN: Code duplicated, block: B:97:0x024c  */
    /* JADX WARN: Code duplicated, block: B:99:0x0252  */
    /* JADX WARN: Instruction removed from duplicated block: B:180:0x0433, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:240:0x05b1, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v101 */
    /* JADX WARN: Type inference failed for: r0v102, types: [int] */
    /* JADX WARN: Type inference failed for: r0v179 */
    /* JADX WARN: Type inference failed for: r0v180 */
    /* JADX WARN: Type inference failed for: r0v181 */
    /* JADX WARN: Type inference failed for: r0v182 */
    public final boolean a() {
        ImageDownload imageDownload;
        Bundle bundle;
        int identifier;
        String strE;
        Uri defaultUri;
        String strE2;
        String strE3;
        Uri uri;
        Intent launchIntentForPackage;
        Bundle bundle2;
        PendingIntent activity;
        PendingIntent broadcast;
        String strE4;
        Integer numValueOf;
        String strE5;
        Integer numB;
        Integer numB2;
        Integer numB3;
        String strE6;
        Long lValueOf;
        JSONArray jSONArrayC;
        int length;
        long[] jArr;
        int i;
        JSONArray jSONArrayC2;
        int[] iArr;
        int color;
        boolean zA;
        ?? r0;
        ?? r1;
        Notification notification;
        String strE7;
        Bitmap bitmap;
        IconCompat iconCompat;
        IconCompat iconCompat2;
        boolean z;
        int i2;
        int i3;
        int i4;
        int identifier2;
        String string;
        int i5 = 1;
        if (this.c.a("gcm.n.noui")) {
            return true;
        }
        FirebaseMessagingService firebaseMessagingService = this.b;
        if (!((KeyguardManager) firebaseMessagingService.getSystemService("keyguard")).inKeyguardRestrictedInputMode()) {
            int iMyPid = Process.myPid();
            List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) firebaseMessagingService.getSystemService("activity")).getRunningAppProcesses();
            if (runningAppProcesses != null) {
                for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
                    if (runningAppProcessInfo.pid == iMyPid) {
                        if (runningAppProcessInfo.importance != 100) {
                            break;
                        }
                        return false;
                    }
                }
            }
        }
        String strE8 = this.c.e("gcm.n.image");
        if (TextUtils.isEmpty(strE8)) {
            imageDownload = null;
        } else {
            try {
                imageDownload = new ImageDownload(new URL(strE8));
            } catch (MalformedURLException unused) {
                Log.w("FirebaseMessaging", "Not downloading image, bad URL: " + strE8);
                imageDownload = null;
            }
        }
        if (imageDownload != null) {
            ExecutorService executorService = this.a;
            TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
            imageDownload.g = executorService.submit(new q(imageDownload, 10, taskCompletionSource));
            imageDownload.h = taskCompletionSource.a;
        }
        FirebaseMessagingService firebaseMessagingService2 = this.b;
        NotificationParams notificationParams = this.c;
        AtomicInteger atomicInteger = CommonNotificationBuilder.a;
        try {
            ApplicationInfo applicationInfo = firebaseMessagingService2.getPackageManager().getApplicationInfo(firebaseMessagingService2.getPackageName(), 128);
            if (applicationInfo == null || (bundle = applicationInfo.metaData) == null) {
                bundle = Bundle.EMPTY;
            }
        } catch (PackageManager.NameNotFoundException e) {
            Log.w("FirebaseMessaging", "Couldn't get own application info: " + e);
        }
        Bundle bundle3 = bundle;
        String strE9 = notificationParams.e("gcm.n.android_channel_id");
        try {
            if (firebaseMessagingService2.getPackageManager().getApplicationInfo(firebaseMessagingService2.getPackageName(), 0).targetSdkVersion < 26) {
                strE9 = null;
            } else {
                NotificationManager notificationManager = (NotificationManager) firebaseMessagingService2.getSystemService(NotificationManager.class);
                if (TextUtils.isEmpty(strE9)) {
                    strE9 = bundle3.getString("com.google.firebase.messaging.default_notification_channel_id");
                    if (!TextUtils.isEmpty(strE9)) {
                        Log.w("FirebaseMessaging", "Missing Default Notification Channel metadata in AndroidManifest. Default value will be used.");
                    } else if (notificationManager.getNotificationChannel(strE9) == null) {
                        Log.w("FirebaseMessaging", "Notification Channel set in AndroidManifest.xml has not been created by the app. Default value will be used.");
                    }
                    strE9 = "fcm_fallback_notification_channel";
                    if (notificationManager.getNotificationChannel("fcm_fallback_notification_channel") == null) {
                        identifier2 = firebaseMessagingService2.getResources().getIdentifier("fcm_fallback_notification_channel_label", "string", firebaseMessagingService2.getPackageName());
                        if (identifier2 == 0) {
                            Log.e("FirebaseMessaging", "String resource \"fcm_fallback_notification_channel_label\" is not found. Using default string channel name.");
                            string = "Misc";
                        } else {
                            string = firebaseMessagingService2.getString(identifier2);
                        }
                        notificationManager.createNotificationChannel(new NotificationChannel("fcm_fallback_notification_channel", string, 3));
                    }
                } else if (notificationManager.getNotificationChannel(strE9) == null) {
                    Log.w("FirebaseMessaging", "Notification Channel requested (" + strE9 + ") has not been created by the app. Manifest configuration, or default, value will be used.");
                    strE9 = bundle3.getString("com.google.firebase.messaging.default_notification_channel_id");
                    if (!TextUtils.isEmpty(strE9)) {
                        Log.w("FirebaseMessaging", "Missing Default Notification Channel metadata in AndroidManifest. Default value will be used.");
                    } else if (notificationManager.getNotificationChannel(strE9) == null) {
                        Log.w("FirebaseMessaging", "Notification Channel set in AndroidManifest.xml has not been created by the app. Default value will be used.");
                    }
                    strE9 = "fcm_fallback_notification_channel";
                    if (notificationManager.getNotificationChannel("fcm_fallback_notification_channel") == null) {
                        identifier2 = firebaseMessagingService2.getResources().getIdentifier("fcm_fallback_notification_channel_label", "string", firebaseMessagingService2.getPackageName());
                        if (identifier2 == 0) {
                            Log.e("FirebaseMessaging", "String resource \"fcm_fallback_notification_channel_label\" is not found. Using default string channel name.");
                            string = "Misc";
                        } else {
                            string = firebaseMessagingService2.getString(identifier2);
                        }
                        notificationManager.createNotificationChannel(new NotificationChannel("fcm_fallback_notification_channel", string, 3));
                    }
                }
            }
        } catch (PackageManager.NameNotFoundException unused2) {
        }
        AtomicInteger atomicInteger2 = CommonNotificationBuilder.a;
        String packageName = firebaseMessagingService2.getPackageName();
        Resources resources = firebaseMessagingService2.getResources();
        PackageManager packageManager = firebaseMessagingService2.getPackageManager();
        NotificationCompat.Builder builder = new NotificationCompat.Builder(firebaseMessagingService2, strE9);
        String strD = notificationParams.d(resources, packageName, "gcm.n.title");
        if (!TextUtils.isEmpty(strD)) {
            builder.e = NotificationCompat.Builder.b(strD);
        }
        String strD2 = notificationParams.d(resources, packageName, "gcm.n.body");
        if (!TextUtils.isEmpty(strD2)) {
            builder.f = NotificationCompat.Builder.b(strD2);
            NotificationCompat.BigTextStyle bigTextStyle = new NotificationCompat.BigTextStyle();
            bigTextStyle.b = NotificationCompat.Builder.b(strD2);
            builder.e(bigTextStyle);
        }
        String strE10 = notificationParams.e("gcm.n.icon");
        if (!TextUtils.isEmpty(strE10)) {
            identifier = resources.getIdentifier(strE10, "drawable", packageName);
            if (identifier == 0 && (identifier = resources.getIdentifier(strE10, "mipmap", packageName)) == 0) {
                Log.w("FirebaseMessaging", "Icon resource " + strE10 + " not found. Notification will use default icon.");
            } else {
                i5 = 1;
            }
            builder.v.icon = identifier;
            strE = notificationParams.e("gcm.n.sound2");
            if (TextUtils.isEmpty(strE)) {
                strE = notificationParams.e("gcm.n.sound");
            }
            if (TextUtils.isEmpty(strE)) {
                defaultUri = null;
            } else if (!"default".equals(strE) || resources.getIdentifier(strE, "raw", packageName) == 0) {
                defaultUri = RingtoneManager.getDefaultUri(2);
            } else {
                defaultUri = Uri.parse("android.resource://" + packageName + "/raw/" + strE);
            }
            if (defaultUri != null) {
                builder.d(defaultUri);
            }
            strE2 = notificationParams.e("gcm.n.click_action");
            if (TextUtils.isEmpty(strE2)) {
                strE3 = notificationParams.e("gcm.n.link_android");
                if (TextUtils.isEmpty(strE3)) {
                    strE3 = notificationParams.e("gcm.n.link");
                }
                if (TextUtils.isEmpty(strE3)) {
                    uri = null;
                } else {
                    uri = Uri.parse(strE3);
                }
                if (uri != null) {
                    launchIntentForPackage = new Intent("android.intent.action.VIEW");
                    launchIntentForPackage.setPackage(packageName);
                    launchIntentForPackage.setData(uri);
                } else {
                    launchIntentForPackage = packageManager.getLaunchIntentForPackage(packageName);
                    if (launchIntentForPackage == null) {
                        Log.w("FirebaseMessaging", "No activity found to launch app");
                    }
                }
            } else {
                launchIntentForPackage = new Intent(strE2);
                launchIntentForPackage.setPackage(packageName);
                launchIntentForPackage.setFlags(268435456);
            }
            if (launchIntentForPackage == null) {
                activity = null;
            } else {
                launchIntentForPackage.addFlags(67108864);
                Bundle bundle4 = notificationParams.a;
                bundle2 = new Bundle(bundle4);
                for (String str : bundle4.keySet()) {
                    if (str.startsWith("google.c.") || str.startsWith("gcm.n.") || str.startsWith("gcm.notification.")) {
                        bundle2.remove(str);
                    }
                }
                launchIntentForPackage.putExtras(bundle2);
                if (notificationParams.a("google.c.a.e")) {
                    launchIntentForPackage.putExtra("gcm.n.analytics_data", notificationParams.g());
                }
                activity = PendingIntent.getActivity(firebaseMessagingService2, atomicInteger2.incrementAndGet(), launchIntentForPackage, 1140850688);
            }
            builder.g = activity;
            if (notificationParams.a("google.c.a.e")) {
                broadcast = PendingIntent.getBroadcast(firebaseMessagingService2, atomicInteger2.incrementAndGet(), new Intent("com.google.android.c2dm.intent.RECEIVE").setPackage(firebaseMessagingService2.getPackageName()).putExtra("wrapped_intent", new Intent("com.google.firebase.messaging.NOTIFICATION_DISMISS").putExtras(notificationParams.g())), 1140850688);
            } else {
                broadcast = null;
            }
            if (broadcast != null) {
                builder.v.deleteIntent = broadcast;
            }
            strE4 = notificationParams.e("gcm.n.color");
            if (TextUtils.isEmpty(strE4)) {
                i4 = bundle3.getInt("com.google.firebase.messaging.default_notification_color", 0);
                if (i4 != 0) {
                    numValueOf = Integer.valueOf(ContextCompat.c(firebaseMessagingService2, i4));
                } else {
                    numValueOf = null;
                }
            } else {
                try {
                    numValueOf = Integer.valueOf(Color.parseColor(strE4));
                } catch (IllegalArgumentException unused3) {
                    Log.w("FirebaseMessaging", "Color is invalid: " + strE4 + ". Notification will use default color.");
                    i4 = bundle3.getInt("com.google.firebase.messaging.default_notification_color", 0);
                    if (i4 != 0) {
                        try {
                            numValueOf = Integer.valueOf(ContextCompat.c(firebaseMessagingService2, i4));
                        } catch (Resources.NotFoundException unused4) {
                            Log.w("FirebaseMessaging", "Cannot find the color resource referenced in AndroidManifest.");
                            numValueOf = null;
                        }
                    } else {
                        numValueOf = null;
                    }
                }
            }
            if (numValueOf != null) {
                builder.q = numValueOf.intValue();
            }
            builder.c(16, !notificationParams.a("gcm.n.sticky"));
            builder.o = notificationParams.a("gcm.n.local_only");
            strE5 = notificationParams.e("gcm.n.ticker");
            if (strE5 != null) {
                builder.v.tickerText = NotificationCompat.Builder.b(strE5);
            }
            numB = notificationParams.b("gcm.n.notification_priority");
            if (numB == null) {
                numB = null;
            } else if (numB.intValue() >= -2 || numB.intValue() > 2) {
                Log.w("FirebaseMessaging", "notificationPriority is invalid " + numB + ". Skipping setting notificationPriority.");
                numB = null;
            }
            if (numB != null) {
                builder.j = numB.intValue();
            }
            numB2 = notificationParams.b("gcm.n.visibility");
            if (numB2 == null) {
                numB2 = null;
            } else if (numB2.intValue() >= -1 || numB2.intValue() > i5) {
                Log.w("NotificationParams", "visibility is invalid: " + numB2 + ". Skipping setting visibility.");
                numB2 = null;
            }
            if (numB2 != null) {
                builder.r = numB2.intValue();
            }
            numB3 = notificationParams.b("gcm.n.notification_count");
            if (numB3 != null) {
                numB3 = null;
            } else if (numB3.intValue() < 0) {
                Log.w("FirebaseMessaging", "notificationCount is invalid: " + numB3 + ". Skipping setting notificationCount.");
                numB3 = null;
            }
            if (numB3 != null) {
                builder.i = numB3.intValue();
            }
            strE6 = notificationParams.e("gcm.n.event_time");
            if (TextUtils.isEmpty(strE6)) {
                lValueOf = null;
            } else {
                try {
                    lValueOf = Long.valueOf(Long.parseLong(strE6));
                } catch (NumberFormatException unused5) {
                    Log.w("NotificationParams", "Couldn't parse value of " + NotificationParams.h("gcm.n.event_time") + "(" + strE6 + ") into a long");
                    lValueOf = null;
                }
            }
            if (lValueOf != null) {
                builder.k = true;
                builder.v.when = lValueOf.longValue();
            }
            jSONArrayC = notificationParams.c("gcm.n.vibrate_timings");
            if (jSONArrayC == null) {
                jArr = null;
            } else {
                try {
                    if (jSONArrayC.length() > 1) {
                        throw new JSONException("vibrateTimings have invalid length");
                    }
                    length = jSONArrayC.length();
                    jArr = new long[length];
                    for (i = 0; i < length; i++) {
                        jArr[i] = jSONArrayC.optLong(i);
                    }
                } catch (NumberFormatException | JSONException unused6) {
                    Log.w("NotificationParams", "User defined vibrateTimings is invalid: " + jSONArrayC + ". Skipping setting vibrateTimings.");
                    jArr = null;
                }
            }
            if (jArr != null) {
                builder.v.vibrate = jArr;
            }
            jSONArrayC2 = notificationParams.c("gcm.n.light_settings");
            if (jSONArrayC2 == null) {
                iArr = null;
            } else {
                iArr = new int[3];
                try {
                    if (jSONArrayC2.length() == 3) {
                        throw new JSONException("lightSettings don't have all three fields");
                    }
                    color = Color.parseColor(jSONArrayC2.optString(0));
                    if (color != -16777216) {
                        throw new IllegalArgumentException("Transparent color is invalid");
                    }
                    iArr[0] = color;
                    iArr[1] = jSONArrayC2.optInt(1);
                    iArr[2] = jSONArrayC2.optInt(2);
                } catch (IllegalArgumentException e2) {
                    Log.w("NotificationParams", "LightSettings is invalid: " + jSONArrayC2 + ". " + e2.getMessage() + ". Skipping setting LightSettings");
                    iArr = null;
                } catch (JSONException unused7) {
                    Log.w("NotificationParams", "LightSettings is invalid: " + jSONArrayC2 + ". Skipping setting LightSettings");
                    iArr = null;
                }
            }
            if (iArr != null) {
                int i6 = iArr[0];
                i2 = iArr[1];
                int i7 = iArr[2];
                Notification notification2 = builder.v;
                notification2.ledARGB = i6;
                notification2.ledOnMS = i2;
                notification2.ledOffMS = i7;
                if (i2 != 0 || i7 == 0) {
                    i3 = 0;
                } else {
                    i3 = 1;
                }
                notification2.flags = i3 | ((-2) & notification2.flags);
            }
            zA = notificationParams.a("gcm.n.default_sound");
            r0 = zA;
            if (notificationParams.a("gcm.n.default_vibrate_timings")) {
                r0 = (zA ? 1 : 0) | 2;
            }
            r1 = r0;
            if (notificationParams.a("gcm.n.default_light_settings")) {
                r1 = (r0 == true ? 1 : 0) | 4;
            }
            notification = builder.v;
            notification.defaults = r1;
            if ((r1 & 4) != 0) {
                notification.flags |= 1;
            }
            strE7 = notificationParams.e("gcm.n.tag");
            if (TextUtils.isEmpty(strE7)) {
                strE7 = "FCM-Notification:" + SystemClock.uptimeMillis();
            }
            CommonNotificationBuilder.DisplayNotificationInfo displayNotificationInfo = new CommonNotificationBuilder.DisplayNotificationInfo(builder, strE7);
            if (imageDownload != null) {
                try {
                    Task task = imageDownload.h;
                    Preconditions.f(task);
                    bitmap = (Bitmap) Tasks.b(task, 5L);
                    if (bitmap == null) {
                        iconCompat = null;
                    } else {
                        iconCompat = new IconCompat(1);
                        iconCompat.b = bitmap;
                    }
                    builder.h = iconCompat;
                    NotificationCompat.BigPictureStyle bigPictureStyle = new NotificationCompat.BigPictureStyle();
                    if (bitmap == null) {
                        iconCompat2 = null;
                        z = true;
                    } else {
                        z = true;
                        iconCompat2 = new IconCompat(1);
                        iconCompat2.b = bitmap;
                    }
                    bigPictureStyle.b = iconCompat2;
                    bigPictureStyle.c = null;
                    bigPictureStyle.d = z;
                    builder.e(bigPictureStyle);
                } catch (InterruptedException unused8) {
                    Log.w("FirebaseMessaging", "Interrupted while downloading image, showing notification without it");
                    imageDownload.close();
                    Thread.currentThread().interrupt();
                } catch (ExecutionException e3) {
                    Log.w("FirebaseMessaging", "Failed to download image: " + e3.getCause());
                } catch (TimeoutException unused9) {
                    Log.w("FirebaseMessaging", "Failed to download image in time, showing notification without it");
                    imageDownload.close();
                }
            }
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "Showing notification");
            }
            ((NotificationManager) this.b.getSystemService("notification")).notify(displayNotificationInfo.b, 0, displayNotificationInfo.a.a());
            return true;
        }
        int i8 = bundle3.getInt("com.google.firebase.messaging.default_notification_icon", 0);
        if (i8 == 0) {
            try {
                i8 = packageManager.getApplicationInfo(packageName, 0).icon;
            } catch (PackageManager.NameNotFoundException e4) {
                Log.w("FirebaseMessaging", "Couldn't get own application info: " + e4);
            }
        }
        identifier = i8 != 0 ? i8 : 17301651;
        builder.v.icon = identifier;
        strE = notificationParams.e("gcm.n.sound2");
        if (TextUtils.isEmpty(strE)) {
            strE = notificationParams.e("gcm.n.sound");
        }
        if (TextUtils.isEmpty(strE)) {
            defaultUri = null;
        } else if ("default".equals(strE)) {
            defaultUri = RingtoneManager.getDefaultUri(2);
        } else {
            defaultUri = RingtoneManager.getDefaultUri(2);
        }
        if (defaultUri != null) {
            builder.d(defaultUri);
        }
        strE2 = notificationParams.e("gcm.n.click_action");
        if (TextUtils.isEmpty(strE2)) {
            launchIntentForPackage = new Intent(strE2);
            launchIntentForPackage.setPackage(packageName);
            launchIntentForPackage.setFlags(268435456);
        } else {
            strE3 = notificationParams.e("gcm.n.link_android");
            if (TextUtils.isEmpty(strE3)) {
                strE3 = notificationParams.e("gcm.n.link");
            }
            if (TextUtils.isEmpty(strE3)) {
                uri = Uri.parse(strE3);
            } else {
                uri = null;
            }
            if (uri != null) {
                launchIntentForPackage = new Intent("android.intent.action.VIEW");
                launchIntentForPackage.setPackage(packageName);
                launchIntentForPackage.setData(uri);
            } else {
                launchIntentForPackage = packageManager.getLaunchIntentForPackage(packageName);
                if (launchIntentForPackage == null) {
                    Log.w("FirebaseMessaging", "No activity found to launch app");
                }
            }
        }
        if (launchIntentForPackage == null) {
            activity = null;
        } else {
            launchIntentForPackage.addFlags(67108864);
            Bundle bundle5 = notificationParams.a;
            bundle2 = new Bundle(bundle5);
            while (r13.hasNext()) {
                if (str.startsWith("google.c.")) {
                    bundle2.remove(str);
                } else {
                    bundle2.remove(str);
                }
            }
            launchIntentForPackage.putExtras(bundle2);
            if (notificationParams.a("google.c.a.e")) {
                launchIntentForPackage.putExtra("gcm.n.analytics_data", notificationParams.g());
            }
            activity = PendingIntent.getActivity(firebaseMessagingService2, atomicInteger2.incrementAndGet(), launchIntentForPackage, 1140850688);
        }
        builder.g = activity;
        if (notificationParams.a("google.c.a.e")) {
            broadcast = null;
        } else {
            broadcast = PendingIntent.getBroadcast(firebaseMessagingService2, atomicInteger2.incrementAndGet(), new Intent("com.google.android.c2dm.intent.RECEIVE").setPackage(firebaseMessagingService2.getPackageName()).putExtra("wrapped_intent", new Intent("com.google.firebase.messaging.NOTIFICATION_DISMISS").putExtras(notificationParams.g())), 1140850688);
        }
        if (broadcast != null) {
            builder.v.deleteIntent = broadcast;
        }
        strE4 = notificationParams.e("gcm.n.color");
        if (TextUtils.isEmpty(strE4)) {
            numValueOf = Integer.valueOf(Color.parseColor(strE4));
        } else {
            i4 = bundle3.getInt("com.google.firebase.messaging.default_notification_color", 0);
            if (i4 != 0) {
                numValueOf = Integer.valueOf(ContextCompat.c(firebaseMessagingService2, i4));
            } else {
                numValueOf = null;
            }
        }
        if (numValueOf != null) {
            builder.q = numValueOf.intValue();
        }
        builder.c(16, !notificationParams.a("gcm.n.sticky"));
        builder.o = notificationParams.a("gcm.n.local_only");
        strE5 = notificationParams.e("gcm.n.ticker");
        if (strE5 != null) {
            builder.v.tickerText = NotificationCompat.Builder.b(strE5);
        }
        numB = notificationParams.b("gcm.n.notification_priority");
        if (numB == null) {
            if (numB.intValue() >= -2) {
            }
            Log.w("FirebaseMessaging", "notificationPriority is invalid " + numB + ". Skipping setting notificationPriority.");
            numB = null;
        } else {
            numB = null;
        }
        if (numB != null) {
            builder.j = numB.intValue();
        }
        numB2 = notificationParams.b("gcm.n.visibility");
        if (numB2 == null) {
            if (numB2.intValue() >= -1) {
            }
            Log.w("NotificationParams", "visibility is invalid: " + numB2 + ". Skipping setting visibility.");
            numB2 = null;
        } else {
            numB2 = null;
        }
        if (numB2 != null) {
            builder.r = numB2.intValue();
        }
        numB3 = notificationParams.b("gcm.n.notification_count");
        if (numB3 != null) {
            numB3 = null;
        } else if (numB3.intValue() < 0) {
            Log.w("FirebaseMessaging", "notificationCount is invalid: " + numB3 + ". Skipping setting notificationCount.");
            numB3 = null;
        }
        if (numB3 != null) {
            builder.i = numB3.intValue();
        }
        strE6 = notificationParams.e("gcm.n.event_time");
        if (TextUtils.isEmpty(strE6)) {
            lValueOf = Long.valueOf(Long.parseLong(strE6));
        } else {
            lValueOf = null;
        }
        if (lValueOf != null) {
            builder.k = true;
            builder.v.when = lValueOf.longValue();
        }
        jSONArrayC = notificationParams.c("gcm.n.vibrate_timings");
        if (jSONArrayC == null) {
            jArr = null;
        } else {
            if (jSONArrayC.length() > 1) {
                throw new JSONException("vibrateTimings have invalid length");
            }
            length = jSONArrayC.length();
            jArr = new long[length];
            while (i < length) {
                jArr[i] = jSONArrayC.optLong(i);
            }
        }
        if (jArr != null) {
            builder.v.vibrate = jArr;
        }
        jSONArrayC2 = notificationParams.c("gcm.n.light_settings");
        if (jSONArrayC2 == null) {
            iArr = null;
        } else {
            iArr = new int[3];
            if (jSONArrayC2.length() == 3) {
                throw new JSONException("lightSettings don't have all three fields");
            }
            color = Color.parseColor(jSONArrayC2.optString(0));
            if (color != -16777216) {
                throw new IllegalArgumentException("Transparent color is invalid");
            }
            iArr[0] = color;
            iArr[1] = jSONArrayC2.optInt(1);
            iArr[2] = jSONArrayC2.optInt(2);
        }
        if (iArr != null) {
            int i9 = iArr[0];
            i2 = iArr[1];
            int i10 = iArr[2];
            Notification notification3 = builder.v;
            notification3.ledARGB = i9;
            notification3.ledOnMS = i2;
            notification3.ledOffMS = i10;
            if (i2 != 0) {
                i3 = 0;
            } else {
                i3 = 0;
            }
            notification3.flags = i3 | ((-2) & notification3.flags);
        }
        zA = notificationParams.a("gcm.n.default_sound");
        r0 = zA;
        if (notificationParams.a("gcm.n.default_vibrate_timings")) {
            r0 = (zA ? 1 : 0) | 2;
        }
        r1 = r0;
        if (notificationParams.a("gcm.n.default_light_settings")) {
            r1 = (r0 == true ? 1 : 0) | 4;
        }
        notification = builder.v;
        notification.defaults = r1;
        if ((r1 & 4) != 0) {
            notification.flags |= 1;
        }
        strE7 = notificationParams.e("gcm.n.tag");
        if (TextUtils.isEmpty(strE7)) {
            strE7 = "FCM-Notification:" + SystemClock.uptimeMillis();
        }
        CommonNotificationBuilder.DisplayNotificationInfo displayNotificationInfo2 = new CommonNotificationBuilder.DisplayNotificationInfo(builder, strE7);
        if (imageDownload != null) {
            Task task2 = imageDownload.h;
            Preconditions.f(task2);
            bitmap = (Bitmap) Tasks.b(task2, 5L);
            if (bitmap == null) {
                iconCompat = null;
            } else {
                iconCompat = new IconCompat(1);
                iconCompat.b = bitmap;
            }
            builder.h = iconCompat;
            NotificationCompat.BigPictureStyle bigPictureStyle2 = new NotificationCompat.BigPictureStyle();
            if (bitmap == null) {
                iconCompat2 = null;
                z = true;
            } else {
                z = true;
                iconCompat2 = new IconCompat(1);
                iconCompat2.b = bitmap;
            }
            bigPictureStyle2.b = iconCompat2;
            bigPictureStyle2.c = null;
            bigPictureStyle2.d = z;
            builder.e(bigPictureStyle2);
        }
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Showing notification");
        }
        ((NotificationManager) this.b.getSystemService("notification")).notify(displayNotificationInfo2.b, 0, displayNotificationInfo2.a.a());
        return true;
    }
}
