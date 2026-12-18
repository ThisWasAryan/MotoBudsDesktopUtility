package androidx.slice.builders.impl;

import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.core.graphics.drawable.IconCompat;
import androidx.slice.Slice;
import androidx.slice.SliceItem;
import androidx.slice.builders.SliceAction;
import androidx.slice.core.SliceActionImpl;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@RequiresApi
@RestrictTo
public class ListBuilderBasicImpl extends TemplateBuilderImpl implements ListBuilder {
    public CharSequence d;
    public SliceAction e;
    public IconCompat f;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @RequiresApi
    public static class ConvertPersistableBundleApi21Impl {
    }

    @Override // androidx.slice.builders.impl.ListBuilder
    public final void a() {
        this.a.b.add(new SliceItem(-1L, "long", "millis", new String[]{"ttl"}));
    }

    @Override // androidx.slice.builders.impl.ListBuilder
    public final void b(androidx.slice.builders.ListBuilder.RowBuilder rowBuilder) {
        SliceAction sliceAction;
        String str;
        if (this.d == null && (str = rowBuilder.b) != null) {
            this.d = str;
        }
        if (this.e != null || (sliceAction = rowBuilder.a) == null) {
            return;
        }
        this.e = sliceAction;
    }

    @Override // androidx.slice.builders.impl.TemplateBuilderImpl
    public final void c(Slice.Builder builder) {
        IconCompat iconCompat;
        CharSequence charSequence;
        Slice.Builder builder2 = new Slice.Builder(this.a);
        SliceAction sliceAction = this.e;
        if (sliceAction != null) {
            SliceActionImpl sliceActionImpl = sliceAction.a;
            if (this.d == null && (charSequence = sliceActionImpl.d) != null) {
                this.d = charSequence;
            }
            if (this.f == null && (iconCompat = sliceActionImpl.b) != null) {
                this.f = iconCompat;
            }
            sliceAction.a(builder2);
        }
        CharSequence charSequence2 = this.d;
        if (charSequence2 != null) {
            builder2.b.add(new SliceItem(charSequence2, "text", null, new String[]{"title"}));
        }
        IconCompat iconCompat2 = this.f;
        if (iconCompat2 != null) {
            builder.b(iconCompat2, "title");
        }
        builder.c(builder2.d());
    }
}
