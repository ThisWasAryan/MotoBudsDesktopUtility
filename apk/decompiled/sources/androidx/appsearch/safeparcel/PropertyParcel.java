package androidx.appsearch.safeparcel;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.RestrictTo;
import androidx.appsearch.app.EmbeddingVector;
import androidx.appsearch.app.ExperimentalAppSearchApi;
import defpackage.j;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"BanParcelableUsage"})
@RestrictTo
@SafeParcelable.Class
public final class PropertyParcel extends AbstractSafeParcelable implements Parcelable {
    public static final Parcelable.Creator<PropertyParcel> CREATOR = new PropertyParcelCreator();
    public final String f;
    public final String[] g;
    public final long[] h;
    public final double[] i;
    public final boolean[] j;
    public final byte[][] k;
    public final GenericDocumentParcel[] l;
    public final EmbeddingVector[] m;
    public Integer n;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @ExperimentalAppSearchApi
    public static final class Builder {
        public String a;
        public String[] b;
        public long[] c;
        public double[] d;
        public boolean[] e;
        public byte[][] f;
        public GenericDocumentParcel[] g;
        public EmbeddingVector[] h;

        public final PropertyParcel a() {
            return new PropertyParcel(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h);
        }
    }

    public PropertyParcel(String str, String[] strArr, long[] jArr, double[] dArr, boolean[] zArr, byte[][] bArr, GenericDocumentParcel[] genericDocumentParcelArr, EmbeddingVector[] embeddingVectorArr) {
        Objects.requireNonNull(str);
        this.f = str;
        this.g = strArr;
        this.h = jArr;
        this.i = dArr;
        this.j = zArr;
        this.k = bArr;
        this.l = genericDocumentParcelArr;
        this.m = embeddingVectorArr;
        int i = strArr != null ? 1 : 0;
        i = jArr != null ? i + 1 : i;
        i = dArr != null ? i + 1 : i;
        i = zArr != null ? i + 1 : i;
        i = bArr != null ? i + 1 : i;
        i = genericDocumentParcelArr != null ? i + 1 : i;
        i = embeddingVectorArr != null ? i + 1 : i;
        if (i == 0 || i > 1) {
            j.x("One and only one type array can be set in PropertyParcel");
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PropertyParcel)) {
            return false;
        }
        PropertyParcel propertyParcel = (PropertyParcel) obj;
        return this.f.equals(propertyParcel.f) && Arrays.equals(this.g, propertyParcel.g) && Arrays.equals(this.h, propertyParcel.h) && Arrays.equals(this.i, propertyParcel.i) && Arrays.equals(this.j, propertyParcel.j) && Arrays.deepEquals(this.k, propertyParcel.k) && Arrays.equals(this.l, propertyParcel.l) && Arrays.deepEquals(this.m, propertyParcel.m) && Arrays.deepEquals(null, null);
    }

    public final int hashCode() {
        int iDeepHashCode;
        if (this.n == null) {
            String[] strArr = this.g;
            if (strArr != null) {
                iDeepHashCode = Arrays.hashCode(strArr);
            } else {
                long[] jArr = this.h;
                if (jArr != null) {
                    iDeepHashCode = Arrays.hashCode(jArr);
                } else {
                    double[] dArr = this.i;
                    if (dArr != null) {
                        iDeepHashCode = Arrays.hashCode(dArr);
                    } else {
                        boolean[] zArr = this.j;
                        if (zArr != null) {
                            iDeepHashCode = Arrays.hashCode(zArr);
                        } else {
                            byte[][] bArr = this.k;
                            if (bArr != null) {
                                iDeepHashCode = Arrays.deepHashCode(bArr);
                            } else {
                                GenericDocumentParcel[] genericDocumentParcelArr = this.l;
                                if (genericDocumentParcelArr != null) {
                                    iDeepHashCode = Arrays.hashCode(genericDocumentParcelArr);
                                } else {
                                    EmbeddingVector[] embeddingVectorArr = this.m;
                                    iDeepHashCode = embeddingVectorArr != null ? Arrays.deepHashCode(embeddingVectorArr) : 0;
                                }
                            }
                        }
                    }
                }
            }
            this.n = Integer.valueOf(Objects.hash(this.f, Integer.valueOf(iDeepHashCode)));
        }
        return this.n.intValue();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        Bundle bundle = new Bundle();
        bundle.putString("propertyName", this.f);
        String[] strArr = this.g;
        if (strArr != null) {
            bundle.putStringArray("stringArray", strArr);
        } else {
            long[] jArr = this.h;
            if (jArr != null) {
                bundle.putLongArray("longArray", jArr);
            } else {
                double[] dArr = this.i;
                if (dArr != null) {
                    bundle.putDoubleArray("doubleArray", dArr);
                } else {
                    boolean[] zArr = this.j;
                    if (zArr != null) {
                        bundle.putBooleanArray("booleanArray", zArr);
                    } else {
                        int i2 = 0;
                        byte[][] bArr = this.k;
                        if (bArr != null) {
                            ArrayList<? extends Parcelable> arrayList = new ArrayList<>(bArr.length);
                            while (i2 < bArr.length) {
                                Bundle bundle2 = new Bundle();
                                bundle2.putByteArray("byteArray", bArr[i2]);
                                arrayList.add(bundle2);
                                i2++;
                            }
                            bundle.putParcelableArrayList("bytesArray", arrayList);
                        } else {
                            GenericDocumentParcel[] genericDocumentParcelArr = this.l;
                            if (genericDocumentParcelArr != null) {
                                bundle.putParcelableArray("docArray", genericDocumentParcelArr);
                            } else {
                                EmbeddingVector[] embeddingVectorArr = this.m;
                                if (embeddingVectorArr != null) {
                                    ArrayList<? extends Parcelable> arrayList2 = new ArrayList<>(embeddingVectorArr.length);
                                    while (i2 < embeddingVectorArr.length) {
                                        Bundle bundle3 = new Bundle();
                                        bundle3.putFloatArray("embeddingValue", embeddingVectorArr[i2].f);
                                        bundle3.putString("embeddingModelSignature", embeddingVectorArr[i2].g);
                                        arrayList2.add(bundle3);
                                        i2++;
                                    }
                                    bundle.putParcelableArrayList("embeddingArray", arrayList2);
                                }
                            }
                        }
                    }
                }
            }
        }
        parcel.writeBundle(bundle);
    }
}
