package androidx.compose.ui.text;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.saveable.SaverKt$Saver$1;
import androidx.compose.runtime.saveable.SaverScope;
import defpackage.y5;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u00022\u000e\u0010\u0003\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u0004H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "Landroidx/compose/runtime/saveable/SaverScope;", "it", "Landroidx/compose/ui/text/AnnotatedString$Range;", "invoke"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
public final class SaversKt$AnnotationRangeSaver$1 extends Lambda implements Function2<SaverScope, AnnotatedString.Range<? extends Object>, Object> {
    public static final SaversKt$AnnotationRangeSaver$1 g = new SaversKt$AnnotationRangeSaver$1(2);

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

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        AnnotationType annotationType;
        SaverScope saverScope = (SaverScope) obj;
        AnnotatedString.Range range = (AnnotatedString.Range) obj2;
        Object objA = range.a;
        if (objA instanceof ParagraphStyle) {
            annotationType = AnnotationType.f;
        } else if (objA instanceof SpanStyle) {
            annotationType = AnnotationType.g;
        } else if (objA instanceof VerbatimTtsAnnotation) {
            annotationType = AnnotationType.h;
        } else {
            annotationType = objA instanceof UrlAnnotation ? AnnotationType.i : AnnotationType.j;
        }
        int iOrdinal = annotationType.ordinal();
        if (iOrdinal == 0) {
            objA.getClass();
            objA = SaversKt.a((ParagraphStyle) objA, SaversKt.f, saverScope);
        } else if (iOrdinal == 1) {
            objA.getClass();
            objA = SaversKt.a((SpanStyle) objA, SaversKt.g, saverScope);
        } else if (iOrdinal == 2) {
            objA.getClass();
            objA = SaversKt.a((VerbatimTtsAnnotation) objA, SaversKt.d, saverScope);
        } else if (iOrdinal == 3) {
            objA.getClass();
            objA = SaversKt.a((UrlAnnotation) objA, SaversKt.e, saverScope);
        } else {
            if (iOrdinal != 4) {
                y5.d();
                return null;
            }
            SaverKt$Saver$1 saverKt$Saver$1 = SaversKt.a;
        }
        return CollectionsKt.j(annotationType, objA, Integer.valueOf(range.b), Integer.valueOf(range.c), range.d);
    }
}
