package androidx.slice;

import androidx.annotation.RestrictTo;
import androidx.versionedparcelable.VersionedParcel;
import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public final class SliceParcelizer {
    /* JADX WARN: Multi-variable type inference failed */
    public static Slice read(VersionedParcel versionedParcel) {
        Slice slice = new Slice();
        slice.a = null;
        slice.b = Slice.f;
        slice.c = Slice.e;
        slice.d = null;
        slice.a = (SliceSpec) (!versionedParcel.l(1) ? null : versionedParcel.s());
        Object[] objArrG = slice.b;
        if (versionedParcel.l(2)) {
            objArrG = versionedParcel.g(objArrG);
        }
        slice.b = (SliceItem[]) objArrG;
        Object[] objArrG2 = slice.c;
        if (versionedParcel.l(3)) {
            objArrG2 = versionedParcel.g(objArrG2);
        }
        slice.c = (String[]) objArrG2;
        slice.d = versionedParcel.q(4, slice.d);
        for (int length = slice.b.length - 1; length >= 0; length--) {
            Object[] objArr = slice.b;
            SliceItem sliceItem = objArr[length];
            if (sliceItem.d == null) {
                for (Object[] objArr2 : objArr) {
                    if (Objects.equals(objArr2, sliceItem)) {
                        int length2 = objArr.length;
                        for (int i = 0; i < length2; i++) {
                            if (Objects.equals(objArr[i], sliceItem)) {
                                if (length2 != 1) {
                                    Object[] objArr3 = (Object[]) Array.newInstance((Class<?>) SliceItem.class, length2 - 1);
                                    System.arraycopy(objArr, 0, objArr3, 0, i);
                                    System.arraycopy(objArr, i + 1, objArr3, i, (length2 - i) - 1);
                                    objArr = objArr3;
                                    break;
                                }
                                objArr = 0;
                                break;
                            }
                        }
                        break;
                    }
                }
                SliceItem[] sliceItemArr = (SliceItem[]) objArr;
                slice.b = sliceItemArr;
                if (sliceItemArr == null) {
                    slice.b = new SliceItem[0];
                }
            }
        }
        return slice;
    }

    public static void write(Slice slice, VersionedParcel versionedParcel) {
        versionedParcel.u(true, false);
        slice.getClass();
        SliceSpec sliceSpec = slice.a;
        if (sliceSpec != null) {
            versionedParcel.t(1);
            versionedParcel.G(sliceSpec);
        }
        if (!Arrays.equals(Slice.f, slice.b)) {
            SliceItem[] sliceItemArr = slice.b;
            versionedParcel.t(2);
            versionedParcel.v(sliceItemArr);
        }
        if (!Arrays.equals(Slice.e, slice.c)) {
            String[] strArr = slice.c;
            versionedParcel.t(3);
            versionedParcel.v(strArr);
        }
        String str = slice.d;
        if (str != null) {
            versionedParcel.D(4, str);
        }
    }
}
