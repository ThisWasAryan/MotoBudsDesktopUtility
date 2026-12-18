package kotlinx.coroutines;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "kotlinx.coroutines.AwaitKt", f = "Await.kt", l = {47}, m = "joinAll", v = 1)
final class AwaitKt$joinAll$1 extends ContinuationImpl {
    public Object[] i;
    public int j;
    public int k;
    public /* synthetic */ Object l;
    public int m;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Job job;
        this.l = obj;
        int i = (this.m | Integer.MIN_VALUE) - Integer.MIN_VALUE;
        this.m = i;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        if (i == 0) {
            ResultKt.b(obj);
            throw null;
        }
        if (i != 1) {
            j.m("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        int i2 = this.k;
        int i3 = this.j;
        Job[] jobArr = (Job[]) this.i;
        ResultKt.b(obj);
        do {
            i3++;
            if (i3 >= i2) {
                return Unit.a;
            }
            job = jobArr[i3];
            this.i = jobArr;
            this.j = i3;
            this.k = i2;
            this.m = 1;
        } while (job.M(this) != coroutineSingletons);
        return coroutineSingletons;
    }
}
