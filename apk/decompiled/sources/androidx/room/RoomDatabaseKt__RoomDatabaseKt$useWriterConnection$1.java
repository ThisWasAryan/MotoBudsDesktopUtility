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
@DebugMetadata(c = "androidx.room.RoomDatabaseKt__RoomDatabaseKt", f = "RoomDatabase.kt", l = {501, 501}, m = "useWriterConnection")
final class RoomDatabaseKt__RoomDatabaseKt$useWriterConnection$1<R> extends ContinuationImpl {
    public RoomDatabase i;
    public /* synthetic */ Object j;
    public int k;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        RoomDatabase roomDatabase;
        RoomDatabase roomDatabase2;
        this.j = obj;
        int i = (this.k | Integer.MIN_VALUE) - Integer.MIN_VALUE;
        this.k = i;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        if (i == 0) {
            ResultKt.b(obj);
            this.i = null;
            this.k = 1;
            obj = DBUtil.b(null, false, this);
            if (obj != coroutineSingletons) {
                roomDatabase = null;
            }
            return coroutineSingletons;
        }
        if (i == 1) {
            roomDatabase = this.i;
            ResultKt.b(obj);
        } else {
            if (i != 2) {
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            roomDatabase2 = this.i;
            ResultKt.b(obj);
        }
        roomDatabase2.k().c();
        return obj;
        CoroutineContext coroutineContextG = ((CoroutineContext) obj).G(RoomExternalOperationElement.f);
        RoomDatabaseKt__RoomDatabaseKt$useWriterConnection$2 roomDatabaseKt__RoomDatabaseKt$useWriterConnection$2 = new RoomDatabaseKt__RoomDatabaseKt$useWriterConnection$2(roomDatabase, null, null);
        this.i = roomDatabase;
        this.k = 2;
        obj = BuildersKt.f(coroutineContextG, roomDatabaseKt__RoomDatabaseKt$useWriterConnection$2, this);
        if (obj != coroutineSingletons) {
            roomDatabase2 = roomDatabase;
            roomDatabase2.k().c();
            return obj;
        }
        return coroutineSingletons;
    }
}
