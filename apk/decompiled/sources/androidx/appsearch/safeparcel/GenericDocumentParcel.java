package androidx.appsearch.safeparcel;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.OptIn;
import androidx.annotation.RestrictTo;
import androidx.collection.ArrayMap;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"BanParcelableUsage"})
@RestrictTo
@SafeParcelable.Class
public final class GenericDocumentParcel extends AbstractSafeParcelable implements Parcelable {
    public static final Parcelable.Creator<GenericDocumentParcel> CREATOR = new GenericDocumentParcelCreator();
    public final String f;
    public final String g;
    public final String h;
    public final long i;
    public final long j;
    public final int k;
    public final ArrayList l;
    public final List m;
    public final ArrayMap n;
    public Integer o;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @OptIn
    public static final class Builder {
        public String a;
        public String b;
        public String c;
        public long d;
        public long e;
        public int f;
        public ArrayMap g;
        public List h;

        public Builder(String str, String str2, String str3) {
            Objects.requireNonNull(str);
            this.a = str;
            Objects.requireNonNull(str2);
            this.b = str2;
            Objects.requireNonNull(str3);
            this.c = str3;
            this.d = -1L;
            this.e = 0L;
            this.f = 0;
            this.g = new ArrayMap(0);
        }

        public final GenericDocumentParcel a() {
            if (this.d == -1) {
                this.d = System.currentTimeMillis();
            }
            return new GenericDocumentParcel(this.a, this.b, this.c, this.d, this.e, this.f, new ArrayList(this.g.values()), this.h);
        }
    }

    public GenericDocumentParcel(String str, String str2, String str3, long j, long j2, int i, ArrayList arrayList, List list) {
        ArrayMap arrayMap = new ArrayMap(arrayList.size());
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            PropertyParcel propertyParcel = (PropertyParcel) arrayList.get(i2);
            arrayMap.put(propertyParcel.f, propertyParcel);
        }
        Objects.requireNonNull(str);
        this.f = str;
        Objects.requireNonNull(str2);
        this.g = str2;
        Objects.requireNonNull(str3);
        this.h = str3;
        this.i = j;
        this.j = j2;
        this.k = i;
        this.l = arrayList;
        this.n = arrayMap;
        this.m = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GenericDocumentParcel)) {
            return false;
        }
        GenericDocumentParcel genericDocumentParcel = (GenericDocumentParcel) obj;
        return this.f.equals(genericDocumentParcel.f) && this.g.equals(genericDocumentParcel.g) && this.h.equals(genericDocumentParcel.h) && this.j == genericDocumentParcel.j && this.i == genericDocumentParcel.i && this.k == genericDocumentParcel.k && Objects.equals(this.l, genericDocumentParcel.l) && Objects.equals(this.n, genericDocumentParcel.n) && Objects.equals(this.m, genericDocumentParcel.m);
    }

    public final int hashCode() {
        if (this.o == null) {
            this.o = Integer.valueOf(Objects.hash(this.f, this.g, this.h, Long.valueOf(this.j), Integer.valueOf(this.k), Long.valueOf(this.i), Integer.valueOf(Objects.hashCode(this.l)), Integer.valueOf(Objects.hashCode(this.n)), Integer.valueOf(Objects.hashCode(this.m))));
        }
        return this.o.intValue();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        Bundle bundle = new Bundle();
        bundle.putString("namespace", this.f);
        bundle.putString("id", this.g);
        bundle.putString("schemaType", this.h);
        bundle.putStringArrayList("parentTypes", (ArrayList) this.m);
        bundle.putInt("score", this.k);
        bundle.putLong("creationTimestampMillis", this.i);
        bundle.putLong("ttlMillis", this.j);
        Bundle bundle2 = new Bundle();
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.l;
            if (i2 >= arrayList.size()) {
                bundle.putBundle("properties", bundle2);
                parcel.writeBundle(bundle);
                return;
            } else {
                PropertyParcel propertyParcel = (PropertyParcel) arrayList.get(i2);
                bundle2.putParcelable(propertyParcel.f, propertyParcel);
                i2++;
            }
        }
    }
}
