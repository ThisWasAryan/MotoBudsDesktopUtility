package androidx.slice;

import androidx.annotation.RestrictTo;
import androidx.versionedparcelable.VersionedParcel;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public final class SliceSpecParcelizer {
    public static SliceSpec read(VersionedParcel versionedParcel) {
        SliceSpec sliceSpec = new SliceSpec();
        sliceSpec.b = 1;
        sliceSpec.a = versionedParcel.q(1, sliceSpec.a);
        int iM = sliceSpec.b;
        if (versionedParcel.l(2)) {
            iM = versionedParcel.m();
        }
        sliceSpec.b = iM;
        return sliceSpec;
    }

    public static void write(SliceSpec sliceSpec, VersionedParcel versionedParcel) {
        versionedParcel.u(true, false);
        versionedParcel.D(1, sliceSpec.a);
        int i = sliceSpec.b;
        if (1 != i) {
            versionedParcel.t(2);
            versionedParcel.A(i);
        }
    }
}
