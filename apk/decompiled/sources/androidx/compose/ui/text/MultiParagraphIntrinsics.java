package androidx.compose.ui.text;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.platform.AndroidParagraphIntrinsics;
import androidx.compose.ui.unit.Density;
import defpackage.j;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/ui/text/MultiParagraphIntrinsics;", "Landroidx/compose/ui/text/ParagraphIntrinsics;", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class MultiParagraphIntrinsics implements ParagraphIntrinsics {
    public final AnnotatedString a;
    public final List b;
    public final Lazy c;
    public final Lazy d;
    public final ArrayList e;

    public MultiParagraphIntrinsics(AnnotatedString annotatedString, TextStyle textStyle, List list, Density density, FontFamily.Resolver resolver) {
        int i;
        AnnotatedString annotatedString2 = annotatedString;
        TextStyle textStyle2 = textStyle;
        this.a = annotatedString2;
        this.b = list;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.g;
        this.c = LazyKt.a(lazyThreadSafetyMode, new Function0<Float>() { // from class: androidx.compose.ui.text.MultiParagraphIntrinsics$minIntrinsicWidth$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Object obj;
                ArrayList arrayList = this.g.e;
                if (arrayList.isEmpty()) {
                    obj = null;
                } else {
                    Object obj2 = arrayList.get(0);
                    float fB = ((ParagraphIntrinsicInfo) obj2).a.b();
                    int i2 = 1;
                    int size = arrayList.size() - 1;
                    if (1 <= size) {
                        while (true) {
                            Object obj3 = arrayList.get(i2);
                            float fB2 = ((ParagraphIntrinsicInfo) obj3).a.b();
                            if (Float.compare(fB, fB2) < 0) {
                                obj2 = obj3;
                                fB = fB2;
                            }
                            if (i2 == size) {
                                break;
                            }
                            i2++;
                        }
                    }
                    obj = obj2;
                }
                ParagraphIntrinsicInfo paragraphIntrinsicInfo = (ParagraphIntrinsicInfo) obj;
                return Float.valueOf(paragraphIntrinsicInfo != null ? paragraphIntrinsicInfo.a.b() : 0.0f);
            }
        });
        this.d = LazyKt.a(lazyThreadSafetyMode, new Function0<Float>() { // from class: androidx.compose.ui.text.MultiParagraphIntrinsics$maxIntrinsicWidth$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Object obj;
                ArrayList arrayList = this.g.e;
                if (arrayList.isEmpty()) {
                    obj = null;
                } else {
                    Object obj2 = arrayList.get(0);
                    float fB = ((ParagraphIntrinsicInfo) obj2).a.i.b();
                    int i2 = 1;
                    int size = arrayList.size() - 1;
                    if (1 <= size) {
                        while (true) {
                            Object obj3 = arrayList.get(i2);
                            float fB2 = ((ParagraphIntrinsicInfo) obj3).a.i.b();
                            if (Float.compare(fB, fB2) < 0) {
                                obj2 = obj3;
                                fB = fB2;
                            }
                            if (i2 == size) {
                                break;
                            }
                            i2++;
                        }
                    }
                    obj = obj2;
                }
                ParagraphIntrinsicInfo paragraphIntrinsicInfo = (ParagraphIntrinsicInfo) obj;
                return Float.valueOf(paragraphIntrinsicInfo != null ? paragraphIntrinsicInfo.a.i.b() : 0.0f);
            }
        });
        ParagraphStyle paragraphStyle = textStyle2.b;
        AnnotatedString annotatedString3 = AnnotatedStringKt.a;
        int length = annotatedString2.f.length();
        List list2 = annotatedString2.h;
        EmptyList emptyList = EmptyList.f;
        list2 = list2 == null ? emptyList : list2;
        ArrayList arrayList = new ArrayList();
        int size = list2.size();
        int i2 = 0;
        int i3 = 0;
        while (i2 < size) {
            AnnotatedString.Range range = (AnnotatedString.Range) list2.get(i2);
            ParagraphStyle paragraphStyle2 = (ParagraphStyle) range.a;
            int i4 = range.b;
            int i5 = range.c;
            if (i4 != i3) {
                arrayList.add(new AnnotatedString.Range(i3, i4, paragraphStyle));
            }
            arrayList.add(new AnnotatedString.Range(i4, i5, paragraphStyle.a(paragraphStyle2)));
            i2++;
            i3 = i5;
        }
        if (i3 != length) {
            arrayList.add(new AnnotatedString.Range(i3, length, paragraphStyle));
        }
        if (arrayList.isEmpty()) {
            arrayList.add(new AnnotatedString.Range(0, 0, paragraphStyle));
        }
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int i6 = 0;
        for (int size2 = arrayList.size(); i6 < size2; size2 = size2) {
            AnnotatedString.Range range2 = (AnnotatedString.Range) arrayList.get(i6);
            int i7 = range2.b;
            int i8 = range2.c;
            String strSubstring = i7 != i8 ? annotatedString2.f.substring(i7, i8) : "";
            List listB = AnnotatedStringKt.b(annotatedString2, i7, i8);
            new AnnotatedString(strSubstring, listB, null, null);
            ParagraphStyle paragraphStyle3 = (ParagraphStyle) range2.a;
            if (paragraphStyle3.b == Integer.MIN_VALUE) {
                paragraphStyle3 = new ParagraphStyle(paragraphStyle3.a, paragraphStyle.b, paragraphStyle3.c, paragraphStyle3.d, paragraphStyle3.e, paragraphStyle3.f, paragraphStyle3.g, paragraphStyle3.h, paragraphStyle3.i);
            }
            TextStyle textStyle3 = new TextStyle(textStyle2.a, paragraphStyle.a(paragraphStyle3));
            List list3 = listB == null ? emptyList : listB;
            List list4 = this.b;
            ArrayList arrayList3 = new ArrayList(list4.size());
            int size3 = list4.size();
            int i9 = 0;
            while (i9 < size3) {
                Object obj = list4.get(i9);
                AnnotatedString.Range range3 = (AnnotatedString.Range) obj;
                ParagraphStyle paragraphStyle4 = paragraphStyle;
                if (AnnotatedStringKt.c(i7, i8, range3.b, range3.c)) {
                    arrayList3.add(obj);
                }
                i9++;
                paragraphStyle = paragraphStyle4;
            }
            ParagraphStyle paragraphStyle5 = paragraphStyle;
            ArrayList arrayList4 = new ArrayList(arrayList3.size());
            int i10 = 0;
            for (int size4 = arrayList3.size(); i10 < size4; size4 = size4) {
                AnnotatedString.Range range4 = (AnnotatedString.Range) arrayList3.get(i10);
                int i11 = range4.b;
                if (i7 > i11 || (i = range4.c) > i8) {
                    j.x("placeholder can not overlap with paragraph.");
                    throw null;
                }
                arrayList4.add(new AnnotatedString.Range(i11 - i7, i - i7, range4.a));
                i10++;
            }
            arrayList2.add(new ParagraphIntrinsicInfo(new AndroidParagraphIntrinsics(strSubstring, textStyle3, list3, arrayList4, resolver, density), i7, i8));
            i6++;
            annotatedString2 = annotatedString;
            textStyle2 = textStyle;
            paragraphStyle = paragraphStyle5;
            emptyList = emptyList;
        }
        this.e = arrayList2;
    }

    @Override // androidx.compose.ui.text.ParagraphIntrinsics
    public final boolean a() {
        ArrayList arrayList = this.e;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (((ParagraphIntrinsicInfo) arrayList.get(i)).a.a()) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.compose.ui.text.ParagraphIntrinsics
    public final float b() {
        return ((Number) this.c.getValue()).floatValue();
    }

    @Override // androidx.compose.ui.text.ParagraphIntrinsics
    public final float c() {
        return ((Number) this.d.getValue()).floatValue();
    }
}
