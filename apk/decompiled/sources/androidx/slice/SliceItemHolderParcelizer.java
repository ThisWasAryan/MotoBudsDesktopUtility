package androidx.slice;

import android.os.Bundle;
import android.os.Parcelable;
import androidx.annotation.RestrictTo;
import androidx.versionedparcelable.VersionedParcel;
import androidx.versionedparcelable.VersionedParcelable;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public final class SliceItemHolderParcelizer {
    private static SliceItemHolder.SliceItemPool sBuilder = new SliceItemHolder.SliceItemPool();

    public static SliceItemHolder read(VersionedParcel versionedParcel) {
        SliceItemHolder sliceItemHolder;
        SliceItemHolder.SliceItemPool sliceItemPool = sBuilder;
        ArrayList arrayList = sliceItemPool.a;
        if (arrayList.size() > 0) {
            sliceItemHolder = (SliceItemHolder) arrayList.remove(arrayList.size() - 1);
        } else {
            SliceItemHolder sliceItemHolder2 = new SliceItemHolder();
            sliceItemHolder2.a = null;
            sliceItemHolder2.b = null;
            sliceItemHolder2.c = null;
            sliceItemHolder2.d = 0;
            sliceItemHolder2.e = 0L;
            sliceItemHolder2.f = null;
            sliceItemHolder2.g = sliceItemPool;
            sliceItemHolder = sliceItemHolder2;
        }
        VersionedParcelable versionedParcelableS = sliceItemHolder.a;
        if (versionedParcel.l(1)) {
            versionedParcelableS = versionedParcel.s();
        }
        sliceItemHolder.a = versionedParcelableS;
        Parcelable parcelableO = sliceItemHolder.b;
        if (versionedParcel.l(2)) {
            parcelableO = versionedParcel.o();
        }
        sliceItemHolder.b = parcelableO;
        sliceItemHolder.c = versionedParcel.q(3, sliceItemHolder.c);
        int iM = sliceItemHolder.d;
        if (versionedParcel.l(4)) {
            iM = versionedParcel.m();
        }
        sliceItemHolder.d = iM;
        long jN = sliceItemHolder.e;
        if (versionedParcel.l(5)) {
            jN = versionedParcel.n();
        }
        sliceItemHolder.e = jN;
        Bundle bundleI = sliceItemHolder.f;
        if (versionedParcel.l(6)) {
            bundleI = versionedParcel.i();
        }
        sliceItemHolder.f = bundleI;
        return sliceItemHolder;
    }

    public static void write(SliceItemHolder sliceItemHolder, VersionedParcel versionedParcel) {
        versionedParcel.u(true, true);
        VersionedParcelable versionedParcelable = sliceItemHolder.a;
        if (versionedParcelable != null) {
            versionedParcel.t(1);
            versionedParcel.G(versionedParcelable);
        }
        Parcelable parcelable = sliceItemHolder.b;
        if (parcelable != null) {
            versionedParcel.t(2);
            versionedParcel.C(parcelable);
        }
        String str = sliceItemHolder.c;
        if (str != null) {
            versionedParcel.D(3, str);
        }
        int i = sliceItemHolder.d;
        if (i != 0) {
            versionedParcel.t(4);
            versionedParcel.A(i);
        }
        long j = sliceItemHolder.e;
        if (0 != j) {
            versionedParcel.t(5);
            versionedParcel.B(j);
        }
        Bundle bundle = sliceItemHolder.f;
        if (bundle != null) {
            versionedParcel.t(6);
            versionedParcel.x(bundle);
        }
    }
}
