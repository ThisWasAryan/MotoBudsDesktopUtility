package androidx.core.graphics.drawable;

import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.os.Parcelable;
import androidx.annotation.RestrictTo;
import androidx.versionedparcelable.VersionedParcel;
import defpackage.j;
import java.io.ByteArrayOutputStream;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public class IconCompatParcelizer {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static IconCompat read(VersionedParcel versionedParcel) {
        IconCompat iconCompat = new IconCompat();
        iconCompat.a = -1;
        iconCompat.c = null;
        iconCompat.d = null;
        iconCompat.e = 0;
        iconCompat.f = 0;
        iconCompat.g = null;
        iconCompat.h = IconCompat.k;
        iconCompat.i = null;
        iconCompat.a = !versionedParcel.l(1) ? -1 : versionedParcel.m();
        byte[] bArrJ = iconCompat.c;
        if (versionedParcel.l(2)) {
            bArrJ = versionedParcel.j();
        }
        iconCompat.c = bArrJ;
        Parcelable parcelableO = iconCompat.d;
        if (versionedParcel.l(3)) {
            parcelableO = versionedParcel.o();
        }
        iconCompat.d = parcelableO;
        int iM = iconCompat.e;
        if (versionedParcel.l(4)) {
            iM = versionedParcel.m();
        }
        iconCompat.e = iM;
        int iM2 = iconCompat.f;
        if (versionedParcel.l(5)) {
            iM2 = versionedParcel.m();
        }
        iconCompat.f = iM2;
        Parcelable parcelableO2 = iconCompat.g;
        if (versionedParcel.l(6)) {
            parcelableO2 = versionedParcel.o();
        }
        iconCompat.g = (ColorStateList) parcelableO2;
        iconCompat.i = versionedParcel.q(7, iconCompat.i);
        iconCompat.j = versionedParcel.q(8, iconCompat.j);
        iconCompat.h = PorterDuff.Mode.valueOf(iconCompat.i);
        switch (iconCompat.a) {
            case -1:
                Parcelable parcelable = iconCompat.d;
                if (parcelable != null) {
                    iconCompat.b = parcelable;
                    return iconCompat;
                }
                j.x("Invalid icon");
                return null;
            case 0:
            default:
                return iconCompat;
            case 1:
            case 5:
                Parcelable parcelable2 = iconCompat.d;
                if (parcelable2 != null) {
                    iconCompat.b = parcelable2;
                    return iconCompat;
                }
                byte[] bArr = iconCompat.c;
                iconCompat.b = bArr;
                iconCompat.a = 3;
                iconCompat.e = 0;
                iconCompat.f = bArr.length;
                return iconCompat;
            case 2:
            case 4:
            case 6:
                String str = new String(iconCompat.c, Charset.forName("UTF-16"));
                iconCompat.b = str;
                if (iconCompat.a == 2 && iconCompat.j == null) {
                    iconCompat.j = str.split(":", -1)[0];
                }
                return iconCompat;
            case 3:
                iconCompat.b = iconCompat.c;
                return iconCompat;
        }
    }

    public static void write(IconCompat iconCompat, VersionedParcel versionedParcel) {
        versionedParcel.u(true, true);
        boolean zF = versionedParcel.f();
        iconCompat.i = iconCompat.h.name();
        switch (iconCompat.a) {
            case -1:
                if (zF) {
                    j.x("Can't serialize Icon created with IconCompat#createFromIcon");
                    return;
                }
                iconCompat.d = (Parcelable) iconCompat.b;
                break;
            case 1:
            case 5:
                Object obj = iconCompat.b;
                if (!zF) {
                    iconCompat.d = (Parcelable) obj;
                } else {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    ((Bitmap) obj).compress(Bitmap.CompressFormat.PNG, 90, byteArrayOutputStream);
                    iconCompat.c = byteArrayOutputStream.toByteArray();
                }
                break;
            case 2:
                iconCompat.c = ((String) iconCompat.b).getBytes(Charset.forName("UTF-16"));
                break;
            case 3:
                iconCompat.c = (byte[]) iconCompat.b;
                break;
            case 4:
            case 6:
                iconCompat.c = iconCompat.b.toString().getBytes(Charset.forName("UTF-16"));
                break;
        }
        int i = iconCompat.a;
        if (-1 != i) {
            versionedParcel.t(1);
            versionedParcel.A(i);
        }
        byte[] bArr = iconCompat.c;
        if (bArr != null) {
            versionedParcel.t(2);
            versionedParcel.y(bArr);
        }
        Parcelable parcelable = iconCompat.d;
        if (parcelable != null) {
            versionedParcel.t(3);
            versionedParcel.C(parcelable);
        }
        int i2 = iconCompat.e;
        if (i2 != 0) {
            versionedParcel.t(4);
            versionedParcel.A(i2);
        }
        int i3 = iconCompat.f;
        if (i3 != 0) {
            versionedParcel.t(5);
            versionedParcel.A(i3);
        }
        ColorStateList colorStateList = iconCompat.g;
        if (colorStateList != null) {
            versionedParcel.t(6);
            versionedParcel.C(colorStateList);
        }
        String str = iconCompat.i;
        if (str != null) {
            versionedParcel.D(7, str);
        }
        String str2 = iconCompat.j;
        if (str2 != null) {
            versionedParcel.D(8, str2);
        }
    }
}
