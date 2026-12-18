package androidx.compose.ui.text;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.saveable.SaverKt$Saver$1;
import defpackage.y5;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0000\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0002\u0018\u00010\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "Landroidx/compose/ui/text/AnnotatedString$Range;", "", "it", "invoke"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class SaversKt$AnnotationRangeSaver$2 extends Lambda implements Function1<Object, AnnotatedString.Range<? extends Object>> {
    public static final SaversKt$AnnotationRangeSaver$2 g = new SaversKt$AnnotationRangeSaver$2(1);

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    public /* synthetic */ class WhenMappings {
        static {
            int[] iArr = new int[AnnotationType.values().length];
            try {
                iArr[0] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[1] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[2] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[3] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[4] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object i(Object obj) {
        obj.getClass();
        List list = (List) obj;
        Object obj2 = list.get(0);
        Object obj3 = null;
        AnnotationType annotationType = obj2 != null ? (AnnotationType) obj2 : null;
        annotationType.getClass();
        Object obj4 = list.get(2);
        Integer num = obj4 != null ? (Integer) obj4 : null;
        num.getClass();
        int iIntValue = num.intValue();
        Object obj5 = list.get(3);
        Integer num2 = obj5 != null ? (Integer) obj5 : null;
        num2.getClass();
        int iIntValue2 = num2.intValue();
        Object obj6 = list.get(4);
        String str = obj6 != null ? (String) obj6 : null;
        str.getClass();
        int iOrdinal = annotationType.ordinal();
        if (iOrdinal == 0) {
            Object obj7 = list.get(1);
            SaverKt$Saver$1 saverKt$Saver$1 = SaversKt.f;
            if (!Intrinsics.a(obj7, Boolean.FALSE) && obj7 != null) {
                obj3 = (ParagraphStyle) saverKt$Saver$1.b.i(obj7);
            }
            obj3.getClass();
            return new AnnotatedString.Range(iIntValue, iIntValue2, obj3, str);
        }
        if (iOrdinal == 1) {
            Object obj8 = list.get(1);
            SaverKt$Saver$1 saverKt$Saver$2 = SaversKt.g;
            if (!Intrinsics.a(obj8, Boolean.FALSE) && obj8 != null) {
                obj3 = (SpanStyle) saverKt$Saver$2.b.i(obj8);
            }
            obj3.getClass();
            return new AnnotatedString.Range(iIntValue, iIntValue2, obj3, str);
        }
        if (iOrdinal == 2) {
            Object obj9 = list.get(1);
            SaverKt$Saver$1 saverKt$Saver$3 = SaversKt.d;
            if (!Intrinsics.a(obj9, Boolean.FALSE) && obj9 != null) {
                obj3 = (VerbatimTtsAnnotation) saverKt$Saver$3.b.i(obj9);
            }
            obj3.getClass();
            return new AnnotatedString.Range(iIntValue, iIntValue2, obj3, str);
        }
        if (iOrdinal != 3) {
            if (iOrdinal != 4) {
                y5.d();
                return null;
            }
            Object obj10 = list.get(1);
            obj3 = obj10 != null ? (String) obj10 : null;
            obj3.getClass();
            return new AnnotatedString.Range(iIntValue, iIntValue2, obj3, str);
        }
        Object obj11 = list.get(1);
        SaverKt$Saver$1 saverKt$Saver$4 = SaversKt.e;
        if (!Intrinsics.a(obj11, Boolean.FALSE) && obj11 != null) {
            obj3 = (UrlAnnotation) saverKt$Saver$4.b.i(obj11);
        }
        obj3.getClass();
        return new AnnotatedString.Range(iIntValue, iIntValue2, obj3, str);
    }
}
