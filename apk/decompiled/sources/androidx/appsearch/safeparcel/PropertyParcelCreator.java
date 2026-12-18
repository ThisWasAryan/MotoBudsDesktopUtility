package androidx.appsearch.safeparcel;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.RestrictTo;
import androidx.appsearch.app.EmbeddingVector;
import defpackage.j;
import java.util.ArrayList;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public class PropertyParcelCreator implements Parcelable.Creator<PropertyParcel> {
    @Override // android.os.Parcelable.Creator
    public final PropertyParcel createFromParcel(Parcel parcel) {
        byte[] byteArray;
        Bundle bundle = parcel.readBundle(getClass().getClassLoader());
        Objects.requireNonNull(bundle);
        String string = bundle.getString("propertyName");
        Objects.requireNonNull(string);
        PropertyParcel.Builder builder = new PropertyParcel.Builder();
        builder.a = string;
        String[] stringArray = bundle.getStringArray("stringArray");
        long[] longArray = bundle.getLongArray("longArray");
        double[] doubleArray = bundle.getDoubleArray("doubleArray");
        boolean[] booleanArray = bundle.getBooleanArray("booleanArray");
        ArrayList parcelableArrayList = bundle.getParcelableArrayList("bytesArray");
        Parcelable[] parcelableArray = bundle.getParcelableArray("docArray");
        ArrayList parcelableArrayList2 = bundle.getParcelableArrayList("embeddingArray");
        if (stringArray != null) {
            builder.b = stringArray;
        } else if (longArray != null) {
            builder.c = longArray;
        } else if (doubleArray != null) {
            builder.d = doubleArray;
        } else if (booleanArray != null) {
            builder.e = booleanArray;
        } else {
            int i = 0;
            if (parcelableArrayList != null) {
                byte[][] bArr = new byte[parcelableArrayList.size()][];
                while (i < parcelableArrayList.size()) {
                    Bundle bundle2 = (Bundle) parcelableArrayList.get(i);
                    if (bundle2 != null && (byteArray = bundle2.getByteArray("byteArray")) != null) {
                        bArr[i] = byteArray;
                    }
                    i++;
                }
                builder.f = bArr;
            } else if (parcelableArray != null) {
                GenericDocumentParcel[] genericDocumentParcelArr = new GenericDocumentParcel[parcelableArray.length];
                System.arraycopy(parcelableArray, 0, genericDocumentParcelArr, 0, parcelableArray.length);
                builder.g = genericDocumentParcelArr;
            } else {
                if (parcelableArrayList2 == null) {
                    j.x("property bundle passed in doesn't have any value set.");
                    return null;
                }
                EmbeddingVector[] embeddingVectorArr = new EmbeddingVector[parcelableArrayList2.size()];
                while (i < parcelableArrayList2.size()) {
                    Bundle bundle3 = (Bundle) parcelableArrayList2.get(i);
                    if (bundle3 != null) {
                        float[] floatArray = bundle3.getFloatArray("embeddingValue");
                        String string2 = bundle3.getString("embeddingModelSignature");
                        if (floatArray != null && string2 != null) {
                            embeddingVectorArr[i] = new EmbeddingVector(string2, floatArray);
                        }
                    }
                    i++;
                }
                builder.h = embeddingVectorArr;
            }
        }
        return builder.a();
    }

    @Override // android.os.Parcelable.Creator
    public final PropertyParcel[] newArray(int i) {
        return new PropertyParcel[i];
    }
}
