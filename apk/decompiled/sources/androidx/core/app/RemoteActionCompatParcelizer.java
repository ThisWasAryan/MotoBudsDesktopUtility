package androidx.core.app;

import android.app.PendingIntent;
import android.os.Parcelable;
import androidx.annotation.RestrictTo;
import androidx.core.graphics.drawable.IconCompat;
import androidx.versionedparcelable.VersionedParcel;
import androidx.versionedparcelable.VersionedParcelable;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public class RemoteActionCompatParcelizer {
    public static RemoteActionCompat read(VersionedParcel versionedParcel) {
        RemoteActionCompat remoteActionCompat = new RemoteActionCompat();
        VersionedParcelable versionedParcelableS = remoteActionCompat.a;
        if (versionedParcel.l(1)) {
            versionedParcelableS = versionedParcel.s();
        }
        remoteActionCompat.a = (IconCompat) versionedParcelableS;
        CharSequence charSequenceK = remoteActionCompat.b;
        if (versionedParcel.l(2)) {
            charSequenceK = versionedParcel.k();
        }
        remoteActionCompat.b = charSequenceK;
        CharSequence charSequenceK2 = remoteActionCompat.c;
        if (versionedParcel.l(3)) {
            charSequenceK2 = versionedParcel.k();
        }
        remoteActionCompat.c = charSequenceK2;
        Parcelable parcelableO = remoteActionCompat.d;
        if (versionedParcel.l(4)) {
            parcelableO = versionedParcel.o();
        }
        remoteActionCompat.d = (PendingIntent) parcelableO;
        boolean zH = remoteActionCompat.e;
        if (versionedParcel.l(5)) {
            zH = versionedParcel.h();
        }
        remoteActionCompat.e = zH;
        boolean zH2 = remoteActionCompat.f;
        if (versionedParcel.l(6)) {
            zH2 = versionedParcel.h();
        }
        remoteActionCompat.f = zH2;
        return remoteActionCompat;
    }

    public static void write(RemoteActionCompat remoteActionCompat, VersionedParcel versionedParcel) {
        versionedParcel.u(false, false);
        IconCompat iconCompat = remoteActionCompat.a;
        versionedParcel.t(1);
        versionedParcel.G(iconCompat);
        CharSequence charSequence = remoteActionCompat.b;
        versionedParcel.t(2);
        versionedParcel.z(charSequence);
        CharSequence charSequence2 = remoteActionCompat.c;
        versionedParcel.t(3);
        versionedParcel.z(charSequence2);
        PendingIntent pendingIntent = remoteActionCompat.d;
        versionedParcel.t(4);
        versionedParcel.C(pendingIntent);
        boolean z = remoteActionCompat.e;
        versionedParcel.t(5);
        versionedParcel.w(z);
        boolean z2 = remoteActionCompat.f;
        versionedParcel.t(6);
        versionedParcel.w(z2);
    }
}
