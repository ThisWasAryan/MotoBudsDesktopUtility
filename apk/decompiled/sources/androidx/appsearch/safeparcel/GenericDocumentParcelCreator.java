package androidx.appsearch.safeparcel;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.RestrictTo;
import defpackage.j;
import java.util.ArrayList;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public class GenericDocumentParcelCreator implements Parcelable.Creator<GenericDocumentParcel> {
    @Override // android.os.Parcelable.Creator
    public final GenericDocumentParcel createFromParcel(Parcel parcel) {
        Bundle bundle = parcel.readBundle(getClass().getClassLoader());
        String string = bundle.getString("namespace");
        String string2 = bundle.getString("id");
        String string3 = bundle.getString("schemaType");
        if (string == null || string2 == null || string3 == null) {
            j.x("GenericDocumentParcel bundle doesn't have namespace, id, or schemaType.");
            return null;
        }
        GenericDocumentParcel.Builder builder = new GenericDocumentParcel.Builder(string, string2, string3);
        ArrayList<String> stringArrayList = bundle.getStringArrayList("parentTypes");
        if (stringArrayList != null) {
            builder.h = new ArrayList(stringArrayList);
        }
        builder.f = bundle.getInt("score");
        builder.d = bundle.getLong("creationTimestampMillis");
        long j = bundle.getLong("ttlMillis");
        if (j < 0) {
            j.x("Document ttlMillis cannot be negative.");
            return null;
        }
        builder.e = j;
        Bundle bundle2 = bundle.getBundle("properties");
        if (bundle2 != null) {
            for (String str : bundle2.keySet()) {
                PropertyParcel propertyParcel = (PropertyParcel) bundle2.getParcelable(str);
                Objects.requireNonNull(propertyParcel);
                builder.g.put(str, propertyParcel);
            }
        }
        return builder.a();
    }

    @Override // android.os.Parcelable.Creator
    public final GenericDocumentParcel[] newArray(int i) {
        return new GenericDocumentParcel[i];
    }
}
