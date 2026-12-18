package androidx.appsearch.safeparcel;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.RestrictTo;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"BanParcelableUsage"})
@RestrictTo
@SafeParcelable.Class
public final class PackageIdentifierParcel extends AbstractSafeParcelable implements Parcelable {
    public static final Parcelable.Creator<PackageIdentifierParcel> CREATOR = new PackageIdentifierParcelCreator();
    public final String f;
    public final byte[] g;

    public PackageIdentifierParcel(String str, byte[] bArr) {
        str.getClass();
        this.f = str;
        bArr.getClass();
        this.g = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PackageIdentifierParcel)) {
            return false;
        }
        PackageIdentifierParcel packageIdentifierParcel = (PackageIdentifierParcel) obj;
        return this.f.equals(packageIdentifierParcel.f) && Arrays.equals(this.g, packageIdentifierParcel.g);
    }

    public final int hashCode() {
        return Objects.hash(this.f, Integer.valueOf(Arrays.hashCode(this.g)));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        Bundle bundle = new Bundle();
        bundle.putString("packageName", this.f);
        bundle.putByteArray("sha256Certificate", this.g);
        parcel.writeBundle(bundle);
    }
}
