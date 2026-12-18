package defpackage;

import androidx.compose.ui.text.AnnotatedString;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class k1 implements Function1 {
    public final /* synthetic */ int f;
    public final /* synthetic */ AnnotatedString g;
    public final /* synthetic */ Function0 h;

    public /* synthetic */ k1(AnnotatedString annotatedString, Function0 function0, int i) {
        this.f = i;
        this.g = annotatedString;
        this.h = function0;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object i(Object obj) {
        int i = this.f;
        Unit unit = Unit.a;
        Function0 function0 = this.h;
        AnnotatedString annotatedString = this.g;
        int iIntValue = ((Integer) obj).intValue();
        switch (i) {
            case 0:
                if (((AnnotatedString.Range) CollectionsKt.y(annotatedString.d("link", iIntValue, iIntValue))) != null) {
                    function0.invoke();
                }
                break;
            default:
                if (((AnnotatedString.Range) CollectionsKt.y(annotatedString.d("link", iIntValue, iIntValue))) != null) {
                    function0.invoke();
                }
                break;
        }
        return unit;
    }
}
