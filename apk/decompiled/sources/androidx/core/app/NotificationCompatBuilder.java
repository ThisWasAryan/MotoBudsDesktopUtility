package androidx.core.app;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.content.LocusId;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Icon;
import android.media.AudioAttributes;
import android.net.Uri;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.widget.RemoteViews;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.IconCompat;
import com.motorola.motobuds.R;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@RestrictTo
class NotificationCompatBuilder implements NotificationBuilderWithBuilderAccessor {
    public final Context a;
    public final Notification.Builder b;
    public final NotificationCompat.Builder c;
    public final Bundle d;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @RequiresApi
    public static class Api20Impl {
        @DoNotInline
        public static Notification.Builder a(Notification.Builder builder, Notification.Action action) {
            return builder.addAction(action);
        }

        @DoNotInline
        public static Notification.Action.Builder b(Notification.Action.Builder builder, Bundle bundle) {
            return builder.addExtras(bundle);
        }

        @DoNotInline
        public static Notification.Action.Builder c(Notification.Action.Builder builder, android.app.RemoteInput remoteInput) {
            return builder.addRemoteInput(remoteInput);
        }

        @DoNotInline
        public static Notification.Action d(Notification.Action.Builder builder) {
            return builder.build();
        }

        @DoNotInline
        public static Notification.Action.Builder e(int i, CharSequence charSequence, PendingIntent pendingIntent) {
            return new Notification.Action.Builder(i, charSequence, pendingIntent);
        }

        @DoNotInline
        public static String f(Notification notification) {
            return notification.getGroup();
        }

        @DoNotInline
        public static Notification.Builder g(Notification.Builder builder, String str) {
            return builder.setGroup(str);
        }

        @DoNotInline
        public static Notification.Builder h(Notification.Builder builder, boolean z) {
            return builder.setGroupSummary(z);
        }

        @DoNotInline
        public static Notification.Builder i(Notification.Builder builder, boolean z) {
            return builder.setLocalOnly(z);
        }

        @DoNotInline
        public static Notification.Builder j(Notification.Builder builder, String str) {
            return builder.setSortKey(str);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @RequiresApi
    public static class Api21Impl {
        @DoNotInline
        public static Notification.Builder a(Notification.Builder builder, String str) {
            return builder.addPerson(str);
        }

        @DoNotInline
        public static Notification.Builder b(Notification.Builder builder, String str) {
            return builder.setCategory(str);
        }

        @DoNotInline
        public static Notification.Builder c(Notification.Builder builder, int i) {
            return builder.setColor(i);
        }

        @DoNotInline
        public static Notification.Builder d(Notification.Builder builder, Notification notification) {
            return builder.setPublicVersion(notification);
        }

        @DoNotInline
        public static Notification.Builder e(Notification.Builder builder, Uri uri, Object obj) {
            return builder.setSound(uri, (AudioAttributes) obj);
        }

        @DoNotInline
        public static Notification.Builder f(Notification.Builder builder, int i) {
            return builder.setVisibility(i);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @RequiresApi
    public static class Api23Impl {
        @DoNotInline
        public static Notification.Action.Builder a(Icon icon, CharSequence charSequence, PendingIntent pendingIntent) {
            return new Notification.Action.Builder(icon, charSequence, pendingIntent);
        }

        @DoNotInline
        public static Notification.Builder b(Notification.Builder builder, Icon icon) {
            return builder.setLargeIcon(icon);
        }

        @DoNotInline
        public static Notification.Builder c(Notification.Builder builder, Object obj) {
            return builder.setSmallIcon((Icon) obj);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @RequiresApi
    public static class Api24Impl {
        @DoNotInline
        public static Notification.Action.Builder a(Notification.Action.Builder builder, boolean z) {
            return builder.setAllowGeneratedReplies(z);
        }

        @DoNotInline
        public static Notification.Builder b(Notification.Builder builder, RemoteViews remoteViews) {
            return builder.setCustomBigContentView(remoteViews);
        }

        @DoNotInline
        public static Notification.Builder c(Notification.Builder builder, RemoteViews remoteViews) {
            return builder.setCustomContentView(remoteViews);
        }

        @DoNotInline
        public static Notification.Builder d(Notification.Builder builder, RemoteViews remoteViews) {
            return builder.setCustomHeadsUpContentView(remoteViews);
        }

        @DoNotInline
        public static Notification.Builder e(Notification.Builder builder, CharSequence[] charSequenceArr) {
            return builder.setRemoteInputHistory(charSequenceArr);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @RequiresApi
    public static class Api26Impl {
        @DoNotInline
        public static Notification.Builder a(Context context, String str) {
            return new Notification.Builder(context, str);
        }

        @DoNotInline
        public static Notification.Builder b(Notification.Builder builder, int i) {
            return builder.setBadgeIconType(i);
        }

        @DoNotInline
        public static Notification.Builder c(Notification.Builder builder, boolean z) {
            return builder.setColorized(z);
        }

        @DoNotInline
        public static Notification.Builder d(Notification.Builder builder, int i) {
            return builder.setGroupAlertBehavior(i);
        }

        @DoNotInline
        public static Notification.Builder e(Notification.Builder builder, CharSequence charSequence) {
            return builder.setSettingsText(charSequence);
        }

        @DoNotInline
        public static Notification.Builder f(Notification.Builder builder, String str) {
            return builder.setShortcutId(str);
        }

        @DoNotInline
        public static Notification.Builder g(Notification.Builder builder, long j) {
            return builder.setTimeoutAfter(j);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @RequiresApi
    public static class Api28Impl {
        @DoNotInline
        public static Notification.Builder a(Notification.Builder builder, android.app.Person person) {
            return builder.addPerson(person);
        }

        @DoNotInline
        public static Notification.Action.Builder b(Notification.Action.Builder builder, int i) {
            return builder.setSemanticAction(i);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @RequiresApi
    public static class Api29Impl {
        @DoNotInline
        public static Notification.Builder a(Notification.Builder builder, boolean z) {
            return builder.setAllowSystemGeneratedContextualActions(z);
        }

        @DoNotInline
        public static Notification.Builder b(Notification.Builder builder, Notification.BubbleMetadata bubbleMetadata) {
            return builder.setBubbleMetadata(bubbleMetadata);
        }

        @DoNotInline
        public static Notification.Action.Builder c(Notification.Action.Builder builder, boolean z) {
            return builder.setContextual(z);
        }

        @DoNotInline
        public static Notification.Builder d(Notification.Builder builder, Object obj) {
            return builder.setLocusId((LocusId) obj);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @RequiresApi
    public static class Api31Impl {
        @DoNotInline
        public static Notification.Action.Builder a(Notification.Action.Builder builder, boolean z) {
            return builder.setAuthenticationRequired(z);
        }

        @DoNotInline
        public static Notification.Builder b(Notification.Builder builder, int i) {
            return builder.setForegroundServiceBehavior(i);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v1, types: [android.os.BaseBundle, android.os.Bundle] */
    /* JADX WARN: Type inference failed for: r15v5, types: [android.os.Bundle[]] */
    /* JADX WARN: Type inference failed for: r15v6, types: [android.os.Parcelable[]] */
    /* JADX WARN: Type inference failed for: r15v7 */
    /* JADX WARN: Type inference failed for: r2v41, types: [android.os.Bundle] */
    /* JADX WARN: Type inference failed for: r2v42, types: [android.os.Bundle] */
    /* JADX WARN: Type inference failed for: r2v50 */
    /* JADX WARN: Type inference failed for: r2v51 */
    /* JADX WARN: Type inference failed for: r3v8, types: [android.os.Bundle] */
    /* JADX WARN: Type inference failed for: r5v4, types: [android.os.Bundle] */
    /* JADX WARN: Type inference failed for: r6v22, types: [android.os.Bundle] */
    public NotificationCompatBuilder(NotificationCompat.Builder builder) {
        ?? r15;
        int i;
        new ArrayList();
        this.d = new Bundle();
        this.c = builder;
        Context context = builder.a;
        ArrayList arrayList = builder.d;
        this.a = context;
        Notification.Builder builderA = Api26Impl.a(context, builder.t);
        this.b = builderA;
        Notification notification = builder.v;
        Resources resources = null;
        int i2 = 2;
        int i3 = 0;
        builderA.setWhen(notification.when).setSmallIcon(notification.icon, notification.iconLevel).setContent(notification.contentView).setTicker(notification.tickerText, null).setVibrate(notification.vibrate).setLights(notification.ledARGB, notification.ledOnMS, notification.ledOffMS).setOngoing((notification.flags & 2) != 0).setOnlyAlertOnce((notification.flags & 8) != 0).setAutoCancel((notification.flags & 16) != 0).setDefaults(notification.defaults).setContentTitle(builder.e).setContentText(builder.f).setContentInfo(null).setContentIntent(builder.g).setDeleteIntent(notification.deleteIntent).setFullScreenIntent(null, (notification.flags & 128) != 0).setNumber(builder.i).setProgress(builder.m, builder.n, false);
        IconCompat iconCompat = builder.h;
        Api23Impl.b(builderA, iconCompat == null ? null : iconCompat.g(context));
        builderA.setSubText(null).setUsesChronometer(false).setPriority(builder.j);
        NotificationCompat.Style style = builder.l;
        if (style instanceof NotificationCompat.CallStyle) {
            NotificationCompat.CallStyle callStyle = (NotificationCompat.CallStyle) style;
            int iC = ContextCompat.c(callStyle.a.a, R.color.call_notification_decline_color);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) callStyle.a.a.getResources().getString(R.string.call_notification_hang_up_action));
            spannableStringBuilder.setSpan(new ForegroundColorSpan(iC), 0, spannableStringBuilder.length(), 18);
            Context context2 = callStyle.a.a;
            PorterDuff.Mode mode = IconCompat.k;
            context2.getClass();
            NotificationCompat.Action.Builder builder2 = new NotificationCompat.Action.Builder(IconCompat.c(context2.getResources(), context2.getPackageName(), R.drawable.ic_call_decline), spannableStringBuilder);
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            if (!arrayList2.isEmpty()) {
            }
            NotificationCompat.Action action = new NotificationCompat.Action(builder2.a, builder2.b, null, builder2.d, arrayList3.isEmpty() ? null : (RemoteInput[]) arrayList3.toArray(new RemoteInput[arrayList3.size()]), builder2.c, 0, builder2.e, false, false);
            action.a.putBoolean("key_action_priority", true);
            ArrayList arrayList4 = new ArrayList(3);
            arrayList4.add(action);
            ArrayList arrayList5 = callStyle.a.b;
            if (arrayList5 != null) {
                int size = arrayList5.size();
                int i4 = 0;
                while (i4 < size) {
                    Object obj = arrayList5.get(i4);
                    i4++;
                    NotificationCompat.Action action2 = (NotificationCompat.Action) obj;
                    if (action2.g) {
                        arrayList4.add(action2);
                    } else if (!action2.a.getBoolean("key_action_priority") && i2 > 1) {
                        arrayList4.add(action2);
                        i2--;
                    }
                }
            }
            int size2 = arrayList4.size();
            int i5 = 0;
            while (i5 < size2) {
                Object obj2 = arrayList4.get(i5);
                i5++;
                a((NotificationCompat.Action) obj2);
            }
        } else {
            ArrayList arrayList6 = builder.b;
            int size3 = arrayList6.size();
            int i6 = 0;
            while (i6 < size3) {
                Object obj3 = arrayList6.get(i6);
                i6++;
                a((NotificationCompat.Action) obj3);
            }
        }
        Bundle bundle = builder.p;
        if (bundle != null) {
            this.d.putAll(bundle);
        }
        this.b.setShowWhen(builder.k);
        Api20Impl.i(this.b, builder.o);
        Api20Impl.g(this.b, null);
        Api20Impl.j(this.b, null);
        Api20Impl.h(this.b, false);
        Api21Impl.b(this.b, null);
        Api21Impl.c(this.b, builder.q);
        Api21Impl.f(this.b, builder.r);
        Api21Impl.d(this.b, null);
        Api21Impl.e(this.b, notification.sound, notification.audioAttributes);
        ArrayList arrayList7 = builder.w;
        if (arrayList7 != null && !arrayList7.isEmpty()) {
            int size4 = arrayList7.size();
            int i7 = 0;
            while (i7 < size4) {
                Object obj4 = arrayList7.get(i7);
                i7++;
                Api21Impl.a(this.b, (String) obj4);
            }
        }
        if (arrayList.size() > 0) {
            if (builder.p == null) {
                builder.p = new Bundle();
            }
            Bundle bundle2 = builder.p.getBundle("android.car.EXTENSIONS");
            ?? bundle3 = bundle2 == null ? new Bundle() : bundle2;
            ?? bundle4 = new Bundle((Bundle) bundle3);
            ?? bundle5 = new Bundle();
            int i8 = 0;
            while (i8 < arrayList.size()) {
                String string = Integer.toString(i8);
                NotificationCompat.Action action3 = (NotificationCompat.Action) arrayList.get(i8);
                ?? bundle6 = new Bundle();
                if (action3.b == null && (i = action3.h) != 0) {
                    action3.b = IconCompat.c(resources, "", i);
                }
                IconCompat iconCompat2 = action3.b;
                Bundle bundle7 = action3.a;
                bundle6.putInt("icon", iconCompat2 != null ? iconCompat2.d() : i3);
                bundle6.putCharSequence("title", action3.i);
                bundle6.putParcelable("actionIntent", action3.j);
                Bundle bundle8 = bundle7 != null ? new Bundle(bundle7) : new Bundle();
                bundle8.putBoolean("android.support.allowGeneratedReplies", action3.d);
                bundle6.putBundle("extras", bundle8);
                RemoteInput[] remoteInputArr = action3.c;
                if (remoteInputArr == null) {
                    r15 = resources;
                } else {
                    r15 = new Bundle[remoteInputArr.length];
                    while (i3 < remoteInputArr.length) {
                        RemoteInput remoteInput = remoteInputArr[i3];
                        ArrayList arrayList8 = arrayList;
                        Bundle bundle9 = new Bundle();
                        int i9 = i3;
                        bundle9.putString("resultKey", remoteInput.a);
                        bundle9.putCharSequence("label", remoteInput.b);
                        bundle9.putCharSequenceArray("choices", remoteInput.c);
                        bundle9.putBoolean("allowFreeFormInput", remoteInput.d);
                        bundle9.putBundle("extras", remoteInput.f);
                        r15[i9] = bundle9;
                        i3 = i9 + 1;
                        arrayList = arrayList8;
                        i8 = i8;
                    }
                }
                ArrayList arrayList9 = arrayList;
                int i10 = i8;
                bundle6.putParcelableArray("remoteInputs", r15);
                bundle6.putBoolean("showsUserInterface", action3.e);
                bundle6.putInt("semanticAction", action3.f);
                bundle5.putBundle(string, bundle6);
                i8 = i10 + 1;
                arrayList = arrayList9;
                resources = null;
                i3 = 0;
            }
            bundle3.putBundle("invisible_actions", bundle5);
            bundle4.putBundle("invisible_actions", bundle5);
            if (builder.p == null) {
                builder.p = new Bundle();
            }
            builder.p.putBundle("android.car.EXTENSIONS", bundle3);
            this.d.putBundle("android.car.EXTENSIONS", bundle4);
        }
        this.b.setExtras(builder.p);
        Api24Impl.e(this.b, null);
        RemoteViews remoteViews = builder.s;
        if (remoteViews != null) {
            Api24Impl.c(this.b, remoteViews);
        }
        Api26Impl.b(this.b, 0);
        Api26Impl.e(this.b, null);
        Api26Impl.f(this.b, null);
        Api26Impl.g(this.b, 0L);
        Api26Impl.d(this.b, 0);
        if (!TextUtils.isEmpty(builder.t)) {
            this.b.setSound(null).setDefaults(0).setLights(0, 0, 0).setVibrate(null);
        }
        ArrayList arrayList10 = builder.c;
        int size5 = arrayList10.size();
        int i11 = 0;
        while (i11 < size5) {
            Object obj5 = arrayList10.get(i11);
            i11++;
            Person person = (Person) obj5;
            Notification.Builder builder3 = this.b;
            person.getClass();
            Api28Impl.a(builder3, Person.Api28Impl.b(person));
        }
        Api29Impl.a(this.b, builder.u);
        Api29Impl.b(this.b, null);
    }

    public final void a(NotificationCompat.Action action) {
        int i;
        if (action.b == null && (i = action.h) != 0) {
            action.b = IconCompat.c(null, "", i);
        }
        IconCompat iconCompat = action.b;
        int i2 = action.f;
        boolean z = action.d;
        Bundle bundle = action.a;
        Notification.Action.Builder builderA = Api23Impl.a(iconCompat != null ? iconCompat.f() : null, action.i, action.j);
        RemoteInput[] remoteInputArr = action.c;
        if (remoteInputArr != null) {
            android.app.RemoteInput[] remoteInputArr2 = new android.app.RemoteInput[remoteInputArr.length];
            for (int i3 = 0; i3 < remoteInputArr.length; i3++) {
                remoteInputArr2[i3] = RemoteInput.a(remoteInputArr[i3]);
            }
            for (android.app.RemoteInput remoteInput : remoteInputArr2) {
                Api20Impl.c(builderA, remoteInput);
            }
        }
        Bundle bundle2 = bundle != null ? new Bundle(bundle) : new Bundle();
        bundle2.putBoolean("android.support.allowGeneratedReplies", z);
        Api24Impl.a(builderA, z);
        bundle2.putInt("android.support.action.semanticAction", i2);
        Api28Impl.b(builderA, i2);
        Api29Impl.c(builderA, action.g);
        Api31Impl.a(builderA, action.k);
        bundle2.putBoolean("android.support.action.showsUserInterface", action.e);
        Api20Impl.b(builderA, bundle2);
        Api20Impl.a(this.b, Api20Impl.d(builderA));
    }
}
