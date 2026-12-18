package androidx.slice.builders;

import android.app.PendingIntent;
import androidx.annotation.RequiresApi;
import androidx.core.graphics.drawable.IconCompat;
import androidx.core.util.Pair;
import androidx.slice.Slice;
import androidx.slice.SliceItem;
import androidx.slice.core.SliceActionImpl;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@RequiresApi
public class SliceAction implements androidx.slice.core.SliceAction {
    public final SliceActionImpl a;

    public SliceAction(PendingIntent pendingIntent, IconCompat iconCompat, String str) {
        this.a = new SliceActionImpl(pendingIntent, iconCompat, str);
    }

    public final void a(Slice.Builder builder) {
        String str;
        SliceActionImpl sliceActionImpl = this.a;
        PendingIntent pendingIntent = sliceActionImpl.a;
        pendingIntent.getClass();
        Slice.Builder builderA = sliceActionImpl.a(builder);
        builderA.a("shortcut", "title");
        Slice sliceD = builderA.d();
        int iOrdinal = sliceActionImpl.e.ordinal();
        if (iOrdinal == 1) {
            str = "toggle";
        } else if (iOrdinal != 2) {
            str = iOrdinal != 3 ? null : "time_picker";
        } else {
            str = "date_picker";
        }
        builder.getClass();
        builder.b.add(new SliceItem(new Pair(pendingIntent, sliceD), "action", str, sliceD.c));
    }

    public SliceAction(PendingIntent pendingIntent, String str) {
        this.a = new SliceActionImpl(pendingIntent, str);
    }
}
