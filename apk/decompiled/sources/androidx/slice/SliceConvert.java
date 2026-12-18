package androidx.slice;

import android.app.PendingIntent;
import android.app.RemoteInput;
import android.net.Uri;
import android.os.Bundle;
import androidx.annotation.RequiresApi;
import androidx.collection.ArraySet;
import androidx.core.graphics.drawable.IconCompat;
import androidx.core.util.Pair;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@RequiresApi
public class SliceConvert {
    public static android.app.slice.Slice a(Slice slice) {
        if (slice == null || Uri.parse(slice.d) == null) {
            return null;
        }
        Uri uri = Uri.parse(slice.d);
        SliceSpec sliceSpec = slice.a;
        android.app.slice.Slice.Builder builder = new android.app.slice.Slice.Builder(uri, sliceSpec == null ? null : new android.app.slice.SliceSpec(sliceSpec.a, sliceSpec.b));
        builder.addHints(Arrays.asList(slice.c));
        for (SliceItem sliceItem : slice.b) {
            String str = sliceItem.b;
            str.getClass();
            switch (str) {
                case "action":
                    Object obj = ((Pair) sliceItem.d).a;
                    builder.addAction(obj instanceof PendingIntent ? (PendingIntent) obj : null, a(sliceItem.a()), sliceItem.c);
                    break;
                case "bundle":
                    builder.addBundle((Bundle) sliceItem.d, sliceItem.c, Arrays.asList(sliceItem.a));
                    break;
                case "int":
                    builder.addInt(((Integer) sliceItem.d).intValue(), sliceItem.c, Arrays.asList(sliceItem.a));
                    break;
                case "long":
                    builder.addLong(((Long) sliceItem.d).longValue(), sliceItem.c, Arrays.asList(sliceItem.a));
                    break;
                case "text":
                    builder.addText((CharSequence) sliceItem.d, sliceItem.c, Arrays.asList(sliceItem.a));
                    break;
                case "image":
                    builder.addIcon(((IconCompat) sliceItem.d).f(), sliceItem.c, Arrays.asList(sliceItem.a));
                    break;
                case "input":
                    builder.addRemoteInput((RemoteInput) sliceItem.d, sliceItem.c, Arrays.asList(sliceItem.a));
                    break;
                case "slice":
                    builder.addSubSlice(a(sliceItem.a()), sliceItem.c);
                    break;
            }
        }
        return builder.build();
    }

    public static ArraySet b(Set set) {
        ArraySet arraySet = new ArraySet(0);
        if (set != null) {
            Iterator it = set.iterator();
            while (it.hasNext()) {
                android.app.slice.SliceSpec sliceSpec = (android.app.slice.SliceSpec) it.next();
                arraySet.add(sliceSpec == null ? null : new SliceSpec(sliceSpec.getType(), sliceSpec.getRevision()));
            }
        }
        return arraySet;
    }
}
