package defpackage;

import android.content.Context;
import androidx.work.impl.Processor;
import androidx.work.impl.WorkDatabase;
import com.airbnb.lottie.LottieCompositionFactory;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e9 implements Callable {
    public final /* synthetic */ int a = 0;
    public final /* synthetic */ String b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Serializable d;

    public /* synthetic */ e9(Context context, String str, String str2) {
        this.c = context;
        this.b = str;
        this.d = str2;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        int i = this.a;
        String str = this.b;
        Serializable serializable = this.d;
        Object obj = this.c;
        switch (i) {
            case 0:
                return LottieCompositionFactory.b((Context) obj, str, (String) serializable);
            default:
                WorkDatabase workDatabase = ((Processor) obj).e;
                ((ArrayList) serializable).addAll(workDatabase.F().getTagsForWorkSpecId(str));
                return workDatabase.E().getWorkSpec(str);
        }
    }

    public /* synthetic */ e9(Processor processor, ArrayList arrayList, String str) {
        this.c = processor;
        this.d = arrayList;
        this.b = str;
    }
}
