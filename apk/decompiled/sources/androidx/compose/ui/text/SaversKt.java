package androidx.compose.ui.text;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.saveable.Saver;
import androidx.compose.runtime.saveable.SaverKt;
import androidx.compose.runtime.saveable.SaverKt$Saver$1;
import androidx.compose.runtime.saveable.SaverScope;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ui-text_release"}, k = 2, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class SaversKt {
    public static final SaverKt$Saver$1 a;
    public static final SaverKt$Saver$1 b;
    public static final SaverKt$Saver$1 c;
    public static final SaverKt$Saver$1 d;
    public static final SaverKt$Saver$1 e;
    public static final SaverKt$Saver$1 f;
    public static final SaverKt$Saver$1 g;
    public static final SaverKt$Saver$1 h;
    public static final SaverKt$Saver$1 i;
    public static final SaverKt$Saver$1 j;
    public static final SaverKt$Saver$1 k;
    public static final SaverKt$Saver$1 l;
    public static final SaverKt$Saver$1 m;
    public static final SaverKt$Saver$1 n;
    public static final SaverKt$Saver$1 o;
    public static final SaverKt$Saver$1 p;
    public static final SaverKt$Saver$1 q;
    public static final SaverKt$Saver$1 r;
    public static final SaverKt$Saver$1 s;

    static {
        SaverKt$Saver$1 saverKt$Saver$1 = SaverKt.a;
        a = new SaverKt$Saver$1(SaversKt$AnnotatedStringSaver$2.g, SaversKt$AnnotatedStringSaver$1.g);
        b = new SaverKt$Saver$1(SaversKt$AnnotationRangeListSaver$2.g, SaversKt$AnnotationRangeListSaver$1.g);
        c = new SaverKt$Saver$1(SaversKt$AnnotationRangeSaver$2.g, SaversKt$AnnotationRangeSaver$1.g);
        d = new SaverKt$Saver$1(SaversKt$VerbatimTtsAnnotationSaver$2.g, SaversKt$VerbatimTtsAnnotationSaver$1.g);
        e = new SaverKt$Saver$1(SaversKt$UrlAnnotationSaver$2.g, SaversKt$UrlAnnotationSaver$1.g);
        f = new SaverKt$Saver$1(SaversKt$ParagraphStyleSaver$2.g, SaversKt$ParagraphStyleSaver$1.g);
        g = new SaverKt$Saver$1(SaversKt$SpanStyleSaver$2.g, SaversKt$SpanStyleSaver$1.g);
        h = new SaverKt$Saver$1(SaversKt$TextDecorationSaver$2.g, SaversKt$TextDecorationSaver$1.g);
        i = new SaverKt$Saver$1(SaversKt$TextGeometricTransformSaver$2.g, SaversKt$TextGeometricTransformSaver$1.g);
        j = new SaverKt$Saver$1(SaversKt$TextIndentSaver$2.g, SaversKt$TextIndentSaver$1.g);
        k = new SaverKt$Saver$1(SaversKt$FontWeightSaver$2.g, SaversKt$FontWeightSaver$1.g);
        l = new SaverKt$Saver$1(SaversKt$BaselineShiftSaver$2.g, SaversKt$BaselineShiftSaver$1.g);
        m = new SaverKt$Saver$1(SaversKt$TextRangeSaver$2.g, SaversKt$TextRangeSaver$1.g);
        n = new SaverKt$Saver$1(SaversKt$ShadowSaver$2.g, SaversKt$ShadowSaver$1.g);
        o = new SaverKt$Saver$1(SaversKt$ColorSaver$2.g, SaversKt$ColorSaver$1.g);
        p = new SaverKt$Saver$1(SaversKt$TextUnitSaver$2.g, SaversKt$TextUnitSaver$1.g);
        q = new SaverKt$Saver$1(SaversKt$OffsetSaver$2.g, SaversKt$OffsetSaver$1.g);
        r = new SaverKt$Saver$1(SaversKt$LocaleListSaver$2.g, SaversKt$LocaleListSaver$1.g);
        s = new SaverKt$Saver$1(SaversKt$LocaleSaver$2.g, SaversKt$LocaleSaver$1.g);
    }

    public static final Object a(Object obj, Saver saver, SaverScope saverScope) {
        Object objB;
        return (obj == null || (objB = saver.b(saverScope, obj)) == null) ? Boolean.FALSE : objB;
    }
}
