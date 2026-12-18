package androidx.slice;

import android.net.Uri;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.core.graphics.drawable.IconCompat;
import androidx.versionedparcelable.CustomVersionedParcelable;
import androidx.versionedparcelable.VersionedParcelable;
import defpackage.l;
import defpackage.yb;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@RequiresApi
public final class Slice extends CustomVersionedParcelable implements VersionedParcelable {
    public static final String[] e = new String[0];
    public static final SliceItem[] f = new SliceItem[0];
    public SliceSpec a;
    public SliceItem[] b;
    public String[] c;
    public String d;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface SliceHint {
    }

    public static void a(StringBuilder sb, String[] strArr) {
        if (strArr == null || strArr.length == 0) {
            return;
        }
        sb.append('(');
        int length = strArr.length - 1;
        for (int i = 0; i < length; i++) {
            sb.append(strArr[i]);
            sb.append(", ");
        }
        sb.append(strArr[length]);
        sb.append(")");
    }

    public static boolean b(IconCompat iconCompat) {
        if (iconCompat == null) {
            return false;
        }
        if (iconCompat.a != 2 || iconCompat.d() != 0) {
            return true;
        }
        yb.i(iconCompat.d(), "Failed to add icon, invalid resource id: ");
        return false;
    }

    public final String c(String str) {
        StringBuilder sbR = l.r(str, "Slice ");
        String[] strArr = this.c;
        if (strArr.length > 0) {
            a(sbR, strArr);
            sbR.append(' ');
        }
        sbR.append('[');
        sbR.append(this.d);
        sbR.append("] {\n");
        String strConcat = str.concat("  ");
        int i = 0;
        while (true) {
            SliceItem[] sliceItemArr = this.b;
            if (i >= sliceItemArr.length) {
                return l.o(sbR, str, '}');
            }
            sbR.append(sliceItemArr[i].c(strConcat));
            i++;
        }
    }

    public final String toString() {
        return c("");
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @RestrictTo
    public static class Builder {
        public final Uri a;
        public final ArrayList b = new ArrayList();
        public final ArrayList c = new ArrayList();
        public SliceSpec d;
        public final int e;

        public Builder(Builder builder) {
            Uri.Builder builderAppendPath = builder.a.buildUpon().appendPath("_gen");
            int i = builder.e;
            builder.e = i + 1;
            this.a = builderAppendPath.appendPath(String.valueOf(i)).build();
        }

        public final void a(String... strArr) {
            this.c.addAll(Arrays.asList(strArr));
        }

        public final void b(IconCompat iconCompat, String... strArr) {
            iconCompat.getClass();
            if (Slice.b(iconCompat)) {
                this.b.add(new SliceItem(iconCompat, "image", null, strArr));
            }
        }

        public final void c(Slice slice) {
            slice.getClass();
            this.b.add(new SliceItem(slice, "slice", null, slice.c));
        }

        public final Slice d() {
            ArrayList arrayList = this.c;
            String[] strArr = (String[]) arrayList.toArray(new String[arrayList.size()]);
            SliceSpec sliceSpec = this.d;
            Slice slice = new Slice();
            slice.a = null;
            slice.b = Slice.f;
            slice.d = null;
            slice.c = strArr;
            ArrayList arrayList2 = this.b;
            slice.b = (SliceItem[]) arrayList2.toArray(new SliceItem[arrayList2.size()]);
            slice.d = this.a.toString();
            slice.a = sliceSpec;
            return slice;
        }

        public Builder(Uri uri) {
            this.a = uri;
        }
    }
}
