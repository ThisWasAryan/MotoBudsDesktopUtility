package androidx.appsearch.app;

import androidx.appsearch.safeparcel.PackageIdentifierParcel;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public class PackageIdentifier {
    public final PackageIdentifierParcel a;

    public PackageIdentifier(String str, byte[] bArr) {
        str.getClass();
        bArr.getClass();
        this.a = new PackageIdentifierParcel(str, bArr);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof PackageIdentifier) {
            return this.a.equals(((PackageIdentifier) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public PackageIdentifier(PackageIdentifierParcel packageIdentifierParcel) {
        packageIdentifierParcel.getClass();
        this.a = packageIdentifierParcel;
    }
}
