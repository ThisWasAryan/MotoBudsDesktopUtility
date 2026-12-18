package androidx.slice.builders.impl;

import android.app.PendingIntent;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.core.graphics.drawable.IconCompat;
import androidx.core.util.Pair;
import androidx.slice.Slice;
import androidx.slice.SliceItem;
import androidx.slice.builders.SliceAction;
import androidx.slice.core.SliceActionImpl;
import androidx.slice.core.SliceQuery;
import defpackage.j;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@RequiresApi
@RestrictTo
public class ListBuilderImpl extends TemplateBuilderImpl implements ListBuilder {
    public boolean d;
    public boolean e;
    public boolean f;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @RequiresApi
    public static class ConvertPersistableBundleApi21Impl {
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static class HeaderBuilderImpl extends TemplateBuilderImpl {
        @Override // androidx.slice.builders.impl.TemplateBuilderImpl
        public final void c(Slice.Builder builder) {
            throw new IllegalStateException("Header requires a title or subtitle to be set.");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static class InputRangeBuilderImpl extends RangeBuilderImpl {
        @Override // androidx.slice.builders.impl.ListBuilderImpl.RangeBuilderImpl, androidx.slice.builders.impl.TemplateBuilderImpl
        public final void c(Slice.Builder builder) {
            throw new IllegalStateException("Input ranges must have an associated action.");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static class RangeBuilderImpl extends TemplateBuilderImpl {
        @Override // androidx.slice.builders.impl.TemplateBuilderImpl
        public void c(Slice.Builder builder) {
            throw new IllegalArgumentException("Invalid range values, min=0, value=0, max=0 ensure value falls within (min, max) and min < max.");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static class RatingBuilderImpl extends TemplateBuilderImpl {
        @Override // androidx.slice.builders.impl.TemplateBuilderImpl
        public final void c(Slice.Builder builder) {
            throw new IllegalStateException("Star rating must have an associated action.");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static class RowBuilderImpl extends TemplateBuilderImpl {
        public SliceAction d;
        public SliceItem e;
        public final ArrayList f;

        public RowBuilderImpl(Slice.Builder builder) {
            super(builder, null);
            this.f = new ArrayList();
        }

        @Override // androidx.slice.builders.impl.TemplateBuilderImpl
        public final void c(Slice.Builder builder) {
            SliceItem sliceItem = this.e;
            if (sliceItem != null) {
                builder.b.add(sliceItem);
            }
            int i = 0;
            while (true) {
                ArrayList arrayList = this.f;
                if (i >= arrayList.size()) {
                    break;
                }
                builder.c((Slice) arrayList.get(i));
                i++;
            }
            SliceAction sliceAction = this.d;
            if (sliceAction != null) {
                sliceAction.a(builder);
            }
        }
    }

    @Override // androidx.slice.builders.impl.ListBuilder
    public final void a() {
        this.a.b.add(new SliceItem(-1L, "long", "millis", new String[]{"ttl"}));
    }

    @Override // androidx.slice.builders.impl.ListBuilder
    public final void b(androidx.slice.builders.ListBuilder.RowBuilder rowBuilder) {
        Slice.Builder builder;
        Object obj;
        String str;
        Slice.Builder builder2 = this.a;
        RowBuilderImpl rowBuilderImpl = new RowBuilderImpl(new Slice.Builder(builder2));
        rowBuilderImpl.d = rowBuilder.a;
        String str2 = rowBuilder.b;
        Object obj2 = null;
        if (str2 != null) {
            rowBuilderImpl.e = new SliceItem(str2, "text", null, new String[]{"title"});
        }
        ArrayList arrayList = rowBuilder.c;
        ArrayList arrayList2 = rowBuilder.d;
        ArrayList arrayList3 = rowBuilder.e;
        int i = 0;
        while (true) {
            int size = arrayList.size();
            builder = rowBuilderImpl.a;
            if (i >= size) {
                break;
            }
            int iIntValue = ((Integer) arrayList2.get(i)).intValue();
            ArrayList arrayList4 = rowBuilderImpl.f;
            if (iIntValue != 0) {
                if (iIntValue == 1) {
                    Pair pair = (Pair) arrayList.get(i);
                    IconCompat iconCompat = (IconCompat) pair.a;
                    int iIntValue2 = ((Integer) pair.b).intValue();
                    boolean zBooleanValue = ((Boolean) arrayList3.get(i)).booleanValue();
                    Slice.Builder builder3 = new Slice.Builder(builder);
                    ArrayList arrayList5 = new ArrayList();
                    if (iIntValue2 == 6) {
                        arrayList5.add("show_label");
                    }
                    if (iIntValue2 != 0) {
                        arrayList5.add("no_tint");
                    }
                    if (iIntValue2 == 2 || iIntValue2 == 4) {
                        arrayList5.add("large");
                    }
                    if (iIntValue2 == 3 || iIntValue2 == 4) {
                        arrayList5.add("raw");
                    }
                    if (zBooleanValue) {
                        arrayList5.add("partial");
                    }
                    iconCompat.getClass();
                    if (Slice.b(iconCompat)) {
                        builder3.b(iconCompat, (String[]) arrayList5.toArray(new String[arrayList5.size()]));
                    }
                    if (zBooleanValue) {
                        builder3.a("partial");
                    }
                    arrayList4.add(builder3.d());
                } else if (iIntValue != 2) {
                    obj = obj2;
                } else {
                    SliceAction sliceAction = (SliceAction) arrayList.get(i);
                    boolean zBooleanValue2 = ((Boolean) arrayList3.get(i)).booleanValue();
                    Slice.Builder builder4 = new Slice.Builder(builder);
                    if (zBooleanValue2) {
                        builder4.a("partial");
                    }
                    SliceActionImpl sliceActionImpl = sliceAction.a;
                    builder4.a("shortcut");
                    PendingIntent pendingIntent = sliceActionImpl.a;
                    Slice sliceD = sliceActionImpl.a(builder4).d();
                    int iOrdinal = sliceActionImpl.e.ordinal();
                    if (iOrdinal == 1) {
                        str = "toggle";
                    } else if (iOrdinal != 2) {
                        str = iOrdinal != 3 ? null : "time_picker";
                    } else {
                        str = "date_picker";
                    }
                    pendingIntent.getClass();
                    builder4.b.add(new SliceItem(new Pair(pendingIntent, sliceD), "action", str, sliceD.c));
                    arrayList4.add(builder4.d());
                }
                obj = null;
            } else {
                Long l = (Long) arrayList.get(i);
                l.getClass();
                Slice.Builder builder5 = new Slice.Builder(builder);
                obj = null;
                builder5.b.add(new SliceItem(l, "long", null, new String[0]));
                arrayList4.add(builder5.d());
            }
            i++;
            obj2 = obj;
        }
        SliceItem sliceItem = rowBuilderImpl.e;
        boolean z = sliceItem != null;
        if (!this.d) {
            this.d = true;
            this.e = true;
            this.f = z;
        }
        boolean z2 = sliceItem != null;
        if (!this.d) {
            this.d = true;
            this.e = true;
            this.f = z2;
        }
        builder.a("list_item");
        builder2.c(rowBuilderImpl.d());
    }

    @Override // androidx.slice.builders.impl.TemplateBuilderImpl
    public final void c(Slice.Builder builder) {
        this.c.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        builder.b.add(new SliceItem(Long.valueOf(jCurrentTimeMillis), "long", "millis", new String[]{"last_updated"}));
    }

    @Override // androidx.slice.builders.impl.TemplateBuilderImpl
    public final Slice d() {
        Slice sliceD = super.d();
        boolean z = SliceQuery.a(sliceD, null, new String[]{"partial"}, new String[]{null}) != null;
        boolean z2 = SliceQuery.a(sliceD, "slice", new String[]{"list_item"}, new String[]{null}) == null;
        String[] strArr = {"shortcut", "title"};
        SliceItem sliceItemA = SliceQuery.a(sliceD, "action", strArr, null);
        ArrayList arrayListB = SliceQuery.b(sliceD, strArr);
        if (!z && !z2 && sliceItemA == null && arrayListB.isEmpty()) {
            j.m("A slice requires a primary action; ensure one of your builders has called #setPrimaryAction with a valid SliceAction.");
            return null;
        }
        boolean z3 = this.d;
        if (z3 && !this.e) {
            j.m("A slice cannot have the first row be constructed from a GridRowBuilder, consider using #setHeader.");
            return null;
        }
        if (!z3 || this.f) {
            return sliceD;
        }
        j.m("A slice requires the first row to have some text.");
        return null;
    }
}
