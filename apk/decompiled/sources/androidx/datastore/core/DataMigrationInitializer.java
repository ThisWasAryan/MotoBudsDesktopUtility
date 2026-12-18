package androidx.datastore.core;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.ExceptionsKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0001\u0003¨\u0006\u0004"}, d2 = {"Landroidx/datastore/core/DataMigrationInitializer;", "T", "", "Companion", "datastore-core_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
public final class DataMigrationInitializer<T> {

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/datastore/core/DataMigrationInitializer$Companion;", "", "datastore-core_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    @SourceDebugExtension
    public static final class Companion {
        /* JADX WARN: Code duplicated, block: B:27:0x0069  */
        /* JADX WARN: Code duplicated, block: B:37:0x008f  */
        /* JADX WARN: Code duplicated, block: B:39:0x0092  */
        /* JADX WARN: Code duplicated, block: B:43:0x0091 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:45:? A[LOOP:0: B:25:0x0063->B:45:?, LOOP_END, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x0080 -> B:25:0x0063). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x0083 -> B:25:0x0063). Please report as a decompilation issue!!! */
        public static final Object a(List list, InitializerApi initializerApi, ContinuationImpl continuationImpl) throws Throwable {
            DataMigrationInitializer$Companion$runMigrations$1 dataMigrationInitializer$Companion$runMigrations$1;
            List list2;
            Ref.ObjectRef objectRef;
            Iterator<T> it;
            Throwable th;
            Function1 function1;
            if (continuationImpl instanceof DataMigrationInitializer$Companion$runMigrations$1) {
                dataMigrationInitializer$Companion$runMigrations$1 = (DataMigrationInitializer$Companion$runMigrations$1) continuationImpl;
                int i = dataMigrationInitializer$Companion$runMigrations$1.l;
                if ((i & Integer.MIN_VALUE) != 0) {
                    dataMigrationInitializer$Companion$runMigrations$1.l = i - Integer.MIN_VALUE;
                } else {
                    dataMigrationInitializer$Companion$runMigrations$1 = new DataMigrationInitializer$Companion$runMigrations$1(continuationImpl);
                }
            } else {
                dataMigrationInitializer$Companion$runMigrations$1 = new DataMigrationInitializer$Companion$runMigrations$1(continuationImpl);
            }
            Object obj = dataMigrationInitializer$Companion$runMigrations$1.k;
            Object obj2 = CoroutineSingletons.f;
            int i2 = dataMigrationInitializer$Companion$runMigrations$1.l;
            if (i2 != 0) {
                if (i2 == 1) {
                    list2 = (List) dataMigrationInitializer$Companion$runMigrations$1.i;
                    ResultKt.b(obj);
                } else {
                    if (i2 != 2) {
                        j.m("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    it = dataMigrationInitializer$Companion$runMigrations$1.j;
                    objectRef = (Ref.ObjectRef) dataMigrationInitializer$Companion$runMigrations$1.i;
                    try {
                        ResultKt.b(obj);
                    } catch (Throwable th2) {
                        Object obj3 = objectRef.f;
                        if (obj3 == null) {
                            objectRef.f = th2;
                        } else {
                            ExceptionsKt.a((Throwable) obj3, th2);
                        }
                    }
                }
                while (it.hasNext()) {
                    function1 = (Function1) it.next();
                    dataMigrationInitializer$Companion$runMigrations$1.i = objectRef;
                    dataMigrationInitializer$Companion$runMigrations$1.j = it;
                    dataMigrationInitializer$Companion$runMigrations$1.l = 2;
                    if (function1.i(dataMigrationInitializer$Companion$runMigrations$1) == obj2) {
                        return obj2;
                    }
                }
                th = (Throwable) objectRef.f;
                if (th == null) {
                    return Unit.a;
                }
                throw th;
            }
            ResultKt.b(obj);
            ArrayList arrayList = new ArrayList();
            Function2 dataMigrationInitializer$Companion$runMigrations$2 = new DataMigrationInitializer$Companion$runMigrations$2(list, arrayList, null);
            dataMigrationInitializer$Companion$runMigrations$1.i = arrayList;
            dataMigrationInitializer$Companion$runMigrations$1.l = 1;
            if (initializerApi.a(dataMigrationInitializer$Companion$runMigrations$2, dataMigrationInitializer$Companion$runMigrations$1) == obj2) {
                return obj2;
            }
            list2 = arrayList;
            objectRef = new Ref.ObjectRef();
            it = list2.iterator();
            while (it.hasNext()) {
                function1 = (Function1) it.next();
                dataMigrationInitializer$Companion$runMigrations$1.i = objectRef;
                dataMigrationInitializer$Companion$runMigrations$1.j = it;
                dataMigrationInitializer$Companion$runMigrations$1.l = 2;
                if (function1.i(dataMigrationInitializer$Companion$runMigrations$1) == obj2) {
                    return obj2;
                }
            }
            th = (Throwable) objectRef.f;
            if (th == null) {
                return Unit.a;
            }
            throw th;
        }
    }
}
