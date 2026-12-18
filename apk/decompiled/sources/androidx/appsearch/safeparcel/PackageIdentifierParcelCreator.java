package androidx.appsearch.safeparcel;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.RestrictTo;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public class PackageIdentifierParcelCreator implements Parcelable.Creator<PackageIdentifierParcel> {
    @Override // android.os.Parcelable.Creator
    public final PackageIdentifierParcel createFromParcel(Parcel parcel) {
        Bundle bundle = parcel.readBundle(getClass().getClassLoader());
        bundle.getClass();
        String string = bundle.getString("packageName");
        string.getClass();
        byte[] byteArray = bundle.getByteArray("sha256Certificate");
        byteArray.getClass();
        return new PackageIdentifierParcel(string, byteArray);
    }

    @Override // android.os.Parcelable.Creator
    public final PackageIdentifierParcel[] newArray(int i) {
        return new PackageIdentifierParcel[i];
    }
}
