package androidx.room;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.room.util.DBUtil;
import defpackage.j;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlinx.coroutines.BuildersKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "androidx.room.RoomDatabaseKt__RoomDatabaseKt", f = "RoomDatabase.kt", l = {471, 471}, m = "useReaderConnection")
final class RoomDatabaseKt__RoomDatabaseKt$useReaderConnection$1<R> extends ContinuationImpl {
    public /* synthetic */ Object i;
    public int j;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        this.i = obj;
        int i = (this.j | Integer.MIN_VALUE) - Integer.MIN_VALUE;
        this.j = i;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        if (i == 0) {
            ResultKt.b(obj);
            this.j = 1;
            obj = DBUtil.b(null, false, this);
            if (obj != coroutineSingletons) {
            }
        }
        if (i != 1) {
            if (i == 2) {
                ResultKt.b(obj);
                return obj;
            }
            j.m("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.b(obj);
        CoroutineContext coroutineContextG = ((CoroutineContext) obj).G(RoomExternalOperationElement.f);
        RoomDatabaseKt__RoomDatabaseKt$useReaderConnection$2 roomDatabaseKt__RoomDatabaseKt$useReaderConnection$2 = new RoomDatabaseKt__RoomDatabaseKt$useReaderConnection$2(null, null, null);
        this.j = 2;
        Object objF = BuildersKt.f(coroutineContextG, roomDatabaseKt__RoomDatabaseKt$useReaderConnection$2, this);
        return objF == coroutineSingletons ? coroutineSingletons : objF;
    }
}
