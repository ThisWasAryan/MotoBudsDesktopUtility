package androidx.compose.ui.text;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\b\u0082\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/ui/text/AnnotationType;", "", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
final class AnnotationType {
    public static final AnnotationType f;
    public static final AnnotationType g;
    public static final AnnotationType h;
    public static final AnnotationType i;
    public static final AnnotationType j;
    public static final /* synthetic */ AnnotationType[] k;

    static {
        AnnotationType annotationType = new AnnotationType("Paragraph", 0);
        f = annotationType;
        AnnotationType annotationType2 = new AnnotationType("Span", 1);
        g = annotationType2;
        AnnotationType annotationType3 = new AnnotationType("VerbatimTts", 2);
        h = annotationType3;
        AnnotationType annotationType4 = new AnnotationType("Url", 3);
        i = annotationType4;
        AnnotationType annotationType5 = new AnnotationType("String", 4);
        j = annotationType5;
        k = new AnnotationType[]{annotationType, annotationType2, annotationType3, annotationType4, annotationType5};
    }

    public static AnnotationType valueOf(String str) {
        return (AnnotationType) Enum.valueOf(AnnotationType.class, str);
    }

    public static AnnotationType[] values() {
        return (AnnotationType[]) k.clone();
    }
}
