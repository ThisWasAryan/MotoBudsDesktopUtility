package androidx.slice;

import android.app.PendingIntent;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.Spanned;
import androidx.annotation.RestrictTo;
import androidx.core.text.HtmlCompat;
import androidx.core.util.Pair;
import androidx.versionedparcelable.VersionedParcel;
import androidx.versionedparcelable.VersionedParcelable;
import defpackage.j;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public final class SliceItemParcelizer {
    public static SliceItem read(VersionedParcel versionedParcel) {
        Object pair;
        SliceItem sliceItem = new SliceItem();
        String[] strArr = Slice.e;
        sliceItem.a = strArr;
        sliceItem.b = "text";
        sliceItem.c = null;
        byte b = 1;
        Object[] objArrG = strArr;
        if (versionedParcel.l(1)) {
            objArrG = versionedParcel.g(strArr);
        }
        sliceItem.a = (String[]) objArrG;
        sliceItem.b = versionedParcel.q(2, sliceItem.b);
        sliceItem.c = versionedParcel.q(3, sliceItem.c);
        VersionedParcelable versionedParcelableS = sliceItem.e;
        if (versionedParcel.l(4)) {
            versionedParcelableS = versionedParcel.s();
        }
        SliceItemHolder sliceItemHolder = (SliceItemHolder) versionedParcelableS;
        sliceItem.e = sliceItemHolder;
        if (sliceItemHolder != null) {
            String str = sliceItem.b;
            str.getClass();
            switch (str.hashCode()) {
                case -1422950858:
                    b = !str.equals("action") ? (byte) -1 : (byte) 0;
                    break;
                case -1377881982:
                    if (!str.equals("bundle")) {
                        b = -1;
                    }
                    break;
                case 104431:
                    b = !str.equals("int") ? (byte) -1 : (byte) 2;
                    break;
                case 3327612:
                    b = !str.equals("long") ? (byte) -1 : (byte) 3;
                    break;
                case 3556653:
                    b = !str.equals("text") ? (byte) -1 : (byte) 4;
                    break;
                case 100313435:
                    b = !str.equals("image") ? (byte) -1 : (byte) 5;
                    break;
                case 100358090:
                    b = !str.equals("input") ? (byte) -1 : (byte) 6;
                    break;
                case 109526418:
                    b = !str.equals("slice") ? (byte) -1 : (byte) 7;
                    break;
                default:
                    b = -1;
                    break;
            }
            switch (b) {
                case 0:
                    Parcelable parcelable = sliceItemHolder.b;
                    if (parcelable == null && sliceItemHolder.a == null) {
                        pair = null;
                    } else {
                        if (parcelable == null) {
                            parcelable = null;
                        }
                        pair = new Pair(parcelable, (Slice) sliceItemHolder.a);
                    }
                    break;
                case 1:
                    pair = sliceItemHolder.f;
                    break;
                case 2:
                    pair = Integer.valueOf(sliceItemHolder.d);
                    break;
                case 3:
                    pair = Long.valueOf(sliceItemHolder.e);
                    break;
                case 4:
                    String str2 = sliceItemHolder.c;
                    pair = (str2 != null && str2.length() != 0) ? HtmlCompat.a(sliceItemHolder.c) : "";
                    break;
                case 5:
                case 7:
                    pair = sliceItemHolder.a;
                    break;
                case 6:
                    pair = sliceItemHolder.b;
                    break;
                default:
                    j.x("Unrecognized format ".concat(str));
                    return null;
            }
            sliceItem.d = pair;
            SliceItemHolder sliceItemHolder2 = sliceItem.e;
            SliceItemHolder.SliceItemPool sliceItemPool = sliceItemHolder2.g;
            if (sliceItemPool != null) {
                sliceItemHolder2.b = null;
                sliceItemHolder2.a = null;
                sliceItemHolder2.d = 0;
                sliceItemHolder2.e = 0L;
                sliceItemHolder2.c = null;
                sliceItemPool.a.add(sliceItemHolder2);
            }
        } else {
            sliceItem.d = null;
        }
        sliceItem.e = null;
        return sliceItem;
    }

    public static void write(SliceItem sliceItem, VersionedParcel versionedParcel) {
        versionedParcel.u(true, true);
        boolean zF = versionedParcel.f();
        String str = sliceItem.b;
        Object obj = sliceItem.d;
        SliceItemHolder sliceItemHolder = new SliceItemHolder();
        sliceItemHolder.a = null;
        sliceItemHolder.b = null;
        sliceItemHolder.c = null;
        byte b = 0;
        sliceItemHolder.d = 0;
        sliceItemHolder.e = 0L;
        sliceItemHolder.f = null;
        str.getClass();
        switch (str.hashCode()) {
            case -1422950858:
                if (!str.equals("action")) {
                    b = -1;
                }
                break;
            case -1377881982:
                b = !str.equals("bundle") ? (byte) -1 : (byte) 1;
                break;
            case 104431:
                b = !str.equals("int") ? (byte) -1 : (byte) 2;
                break;
            case 3327612:
                b = !str.equals("long") ? (byte) -1 : (byte) 3;
                break;
            case 3556653:
                b = !str.equals("text") ? (byte) -1 : (byte) 4;
                break;
            case 100313435:
                b = !str.equals("image") ? (byte) -1 : (byte) 5;
                break;
            case 100358090:
                b = !str.equals("input") ? (byte) -1 : (byte) 6;
                break;
            case 109526418:
                b = !str.equals("slice") ? (byte) -1 : (byte) 7;
                break;
            default:
                b = -1;
                break;
        }
        switch (b) {
            case 0:
                Pair pair = (Pair) obj;
                Object obj2 = pair.a;
                if (obj2 instanceof PendingIntent) {
                    sliceItemHolder.b = (Parcelable) obj2;
                } else if (!zF) {
                    j.x("Cannot write callback to parcel");
                    return;
                }
                sliceItemHolder.a = (VersionedParcelable) pair.b;
                break;
            case 1:
                sliceItemHolder.f = (Bundle) obj;
                break;
            case 2:
                sliceItemHolder.d = ((Integer) obj).intValue();
                break;
            case 3:
                sliceItemHolder.e = ((Long) obj).longValue();
                break;
            case 4:
                sliceItemHolder.c = obj instanceof Spanned ? HtmlCompat.b((Spanned) obj) : (String) obj;
                break;
            case 5:
            case 7:
                sliceItemHolder.a = (VersionedParcelable) obj;
                break;
            case 6:
                sliceItemHolder.b = (Parcelable) obj;
                break;
        }
        sliceItem.e = sliceItemHolder;
        if (!Arrays.equals(Slice.e, sliceItem.a)) {
            String[] strArr = sliceItem.a;
            versionedParcel.t(1);
            versionedParcel.v(strArr);
        }
        if (!"text".equals(sliceItem.b)) {
            versionedParcel.D(2, sliceItem.b);
        }
        String str2 = sliceItem.c;
        if (str2 != null) {
            versionedParcel.D(3, str2);
        }
        SliceItemHolder sliceItemHolder2 = sliceItem.e;
        versionedParcel.t(4);
        versionedParcel.G(sliceItemHolder2);
    }
}
