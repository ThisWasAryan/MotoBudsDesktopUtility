package defpackage;

import android.content.Context;
import android.view.WindowMetrics;
import androidx.window.embedding.EmbeddingAdapter;
import androidx.window.embedding.SplitPairRule;
import androidx.window.embedding.SplitPlaceholderRule;
import androidx.window.embedding.SplitRule;
import androidx.window.reflection.Predicate2;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class o5 implements Predicate2 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ SplitRule c;

    public /* synthetic */ o5(SplitRule splitRule, Context context, int i) {
        this.a = i;
        this.c = splitRule;
        this.b = context;
    }

    @Override // androidx.window.reflection.Predicate2
    public final boolean test(Object obj) {
        switch (this.a) {
            case 0:
                SplitPlaceholderRule splitPlaceholderRule = (SplitPlaceholderRule) this.c;
                Context context = this.b;
                WindowMetrics windowMetrics = (WindowMetrics) obj;
                String str = EmbeddingAdapter.e;
                windowMetrics.getClass();
                return splitPlaceholderRule.b(context, windowMetrics);
            default:
                SplitPairRule splitPairRule = (SplitPairRule) this.c;
                Context context2 = this.b;
                WindowMetrics windowMetrics2 = (WindowMetrics) obj;
                String str2 = EmbeddingAdapter.e;
                windowMetrics2.getClass();
                return splitPairRule.b(context2, windowMetrics2);
        }
    }
}
