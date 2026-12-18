package androidx.slice.builders;

import android.content.Context;
import android.net.Uri;
import androidx.annotation.RequiresApi;
import androidx.slice.Slice;
import androidx.slice.SliceManager;
import androidx.slice.SliceProvider;
import androidx.slice.SliceSpec;
import androidx.slice.SliceSpecs;
import androidx.slice.SystemClock;
import androidx.slice.builders.impl.ListBuilderBasicImpl;
import androidx.slice.builders.impl.ListBuilderImpl;
import defpackage.j;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@RequiresApi
public abstract class TemplateSliceBuilder {
    public final Slice.Builder a;
    public final ArrayList b;

    public TemplateSliceBuilder(Context context, Uri uri) {
        androidx.slice.builders.impl.ListBuilder listBuilderBasicImpl;
        this.a = new Slice.Builder(uri);
        this.b = SliceProvider.j != null ? new ArrayList(SliceProvider.j) : new ArrayList(SliceManager.a(context).b(uri));
        ListBuilder listBuilder = (ListBuilder) this;
        Slice.Builder builder = listBuilder.a;
        SliceSpec sliceSpec = SliceSpecs.c;
        if (listBuilder.a(sliceSpec)) {
            listBuilderBasicImpl = new ListBuilderImpl(builder, sliceSpec, new SystemClock());
        } else {
            SliceSpec sliceSpec2 = SliceSpecs.b;
            if (listBuilder.a(sliceSpec2)) {
                listBuilderBasicImpl = new ListBuilderImpl(builder, sliceSpec2, new SystemClock());
            } else {
                SliceSpec sliceSpec3 = SliceSpecs.a;
                listBuilderBasicImpl = listBuilder.a(sliceSpec3) ? new ListBuilderBasicImpl(builder, sliceSpec3) : null;
            }
        }
        if (listBuilderBasicImpl != null) {
            listBuilder.c = listBuilderBasicImpl;
        } else {
            j.x("No valid specs found");
            throw null;
        }
    }

    public final boolean a(SliceSpec sliceSpec) {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            SliceSpec sliceSpec2 = (SliceSpec) arrayList.get(i);
            if (sliceSpec2.a.equals(sliceSpec.a) && sliceSpec2.b >= sliceSpec.b) {
                return true;
            }
        }
        return false;
    }
}
