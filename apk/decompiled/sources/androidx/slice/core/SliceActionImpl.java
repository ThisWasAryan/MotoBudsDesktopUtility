package androidx.slice.core;

import android.app.PendingIntent;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.core.graphics.drawable.IconCompat;
import androidx.slice.Slice;
import androidx.slice.SliceItem;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@RequiresApi
@RestrictTo
public class SliceActionImpl implements SliceAction {
    public final PendingIntent a;
    public final IconCompat b;
    public final int c;
    public final CharSequence d;
    public final ActionType e;
    public final boolean f;

    /* JADX INFO: renamed from: androidx.slice.core.SliceActionImpl$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[ActionType.values().length];
            a = iArr;
            try {
                iArr[1] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[2] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[3] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static final class ActionType {
        public static final ActionType f;
        public static final ActionType g;
        public static final /* synthetic */ ActionType[] h;

        static {
            ActionType actionType = new ActionType("DEFAULT", 0);
            f = actionType;
            ActionType actionType2 = new ActionType("TOGGLE", 1);
            g = actionType2;
            h = new ActionType[]{actionType, actionType2, new ActionType("DATE_PICKER", 2), new ActionType("TIME_PICKER", 3)};
        }

        public static ActionType valueOf(String str) {
            return (ActionType) Enum.valueOf(ActionType.class, str);
        }

        public static ActionType[] values() {
            return (ActionType[]) h.clone();
        }
    }

    public SliceActionImpl(PendingIntent pendingIntent, CharSequence charSequence) {
        this.c = 5;
        this.a = pendingIntent;
        this.d = charSequence;
        this.e = ActionType.g;
        this.f = true;
    }

    public final Slice.Builder a(Slice.Builder builder) {
        String[] strArr;
        Slice.Builder builder2 = new Slice.Builder(builder);
        IconCompat iconCompat = this.b;
        if (iconCompat != null) {
            int i = this.c;
            if (i == 6) {
                strArr = new String[]{"show_label"};
            } else {
                strArr = i == 0 ? new String[0] : new String[]{"no_tint"};
            }
            builder2.b(iconCompat, strArr);
        }
        CharSequence charSequence = this.d;
        if (charSequence != null) {
            builder2.b.add(new SliceItem(charSequence, "text", null, new String[]{"title"}));
        }
        if (this.e == ActionType.g && this.f) {
            builder2.a("selected");
        }
        return builder2;
    }

    public SliceActionImpl(PendingIntent pendingIntent, IconCompat iconCompat, CharSequence charSequence) {
        this.e = ActionType.f;
        this.a = pendingIntent;
        this.b = iconCompat;
        this.d = charSequence;
        this.c = 0;
    }
}
