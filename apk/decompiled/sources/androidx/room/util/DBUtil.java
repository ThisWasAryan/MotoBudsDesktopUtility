package androidx.room.util;

import android.database.AbstractWindowedCursor;
import android.database.Cursor;
import android.database.MatrixCursor;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.room.RoomDatabase;
import androidx.room.TransactionElement;
import androidx.room.coroutines.RunBlockingUninterruptible_androidKt;
import androidx.sqlite.SQLite;
import androidx.sqlite.SQLiteConnection;
import androidx.sqlite.SQLiteStatement;
import androidx.sqlite.db.SupportSQLiteQuery;
import defpackage.j;
import java.io.IOException;
import java.util.ListIterator;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.builders.ListBuilder;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.io.CloseableKt;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"androidx/room/util/DBUtil__DBUtilKt", "androidx/room/util/DBUtil__DBUtil_androidKt"}, k = 4, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
public final class DBUtil {
    public static final void a(SQLiteConnection sQLiteConnection) {
        sQLiteConnection.getClass();
        ListBuilder listBuilderR = CollectionsKt.r();
        SQLiteStatement sQLiteStatementS1 = sQLiteConnection.S1("SELECT name FROM sqlite_master WHERE type = 'trigger'");
        while (sQLiteStatementS1.J1()) {
            try {
                listBuilderR.add(sQLiteStatementS1.a1(0));
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    AutoCloseableKt.a(sQLiteStatementS1, th);
                    throw th2;
                }
            }
        }
        AutoCloseableKt.a(sQLiteStatementS1, null);
        ListIterator listIterator = CollectionsKt.n(listBuilderR).listIterator(0);
        while (listIterator.hasNext()) {
            String str = (String) listIterator.next();
            if (StringsKt.S(str, "room_fts_content_sync_", false)) {
                SQLite.a(sQLiteConnection, "DROP TRIGGER IF EXISTS ".concat(str));
            }
        }
    }

    public static final CoroutineContext b(RoomDatabase roomDatabase, boolean z, ContinuationImpl continuationImpl) {
        TransactionElement transactionElement = (TransactionElement) continuationImpl.getJ().F(TransactionElement.g);
        CoroutineContext coroutineContext = transactionElement != null ? transactionElement.f : null;
        if (!roomDatabase.r()) {
            CoroutineContext coroutineContextM = roomDatabase.m();
            if (coroutineContext == null) {
                coroutineContext = EmptyCoroutineContext.f;
            }
            return coroutineContextM.G(coroutineContext);
        }
        if (coroutineContext != null) {
            return roomDatabase.m().G(coroutineContext);
        }
        if (!z) {
            return roomDatabase.m();
        }
        CoroutineContext coroutineContext2 = roomDatabase.b;
        if (coroutineContext2 != null) {
            return coroutineContext2;
        }
        Intrinsics.f("transactionContext");
        throw null;
    }

    public static final Object c(RoomDatabase roomDatabase, boolean z, boolean z2, Function1 function1) {
        roomDatabase.a();
        roomDatabase.b();
        CoroutineContext coroutineContext = (CoroutineContext) roomDatabase.i.get();
        if (coroutineContext == null) {
            coroutineContext = EmptyCoroutineContext.f;
        }
        return RunBlockingUninterruptible_androidKt.a(new DBUtil__DBUtil_androidKt$performBlocking$1(coroutineContext, roomDatabase, z2, z, function1, null));
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public static final Object d(RoomDatabase roomDatabase, Continuation continuation, Function1 function1, boolean z, boolean z2) {
        DBUtil__DBUtil_androidKt$performSuspending$1 dBUtil__DBUtil_androidKt$performSuspending$1;
        RoomDatabase roomDatabase2;
        Function1 function2;
        boolean z3;
        boolean z4;
        if (continuation instanceof DBUtil__DBUtil_androidKt$performSuspending$1) {
            dBUtil__DBUtil_androidKt$performSuspending$1 = (DBUtil__DBUtil_androidKt$performSuspending$1) continuation;
            int i = dBUtil__DBUtil_androidKt$performSuspending$1.n;
            if ((i & Integer.MIN_VALUE) != 0) {
                dBUtil__DBUtil_androidKt$performSuspending$1.n = i - Integer.MIN_VALUE;
            } else {
                dBUtil__DBUtil_androidKt$performSuspending$1 = new DBUtil__DBUtil_androidKt$performSuspending$1(continuation);
            }
        } else {
            dBUtil__DBUtil_androidKt$performSuspending$1 = new DBUtil__DBUtil_androidKt$performSuspending$1(continuation);
        }
        DBUtil__DBUtil_androidKt$performSuspending$1 dBUtil__DBUtil_androidKt$performSuspending$2 = dBUtil__DBUtil_androidKt$performSuspending$1;
        Object obj = dBUtil__DBUtil_androidKt$performSuspending$2.m;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i2 = dBUtil__DBUtil_androidKt$performSuspending$2.n;
        if (i2 == 0) {
            ResultKt.b(obj);
            if (roomDatabase.r() && roomDatabase.u() && roomDatabase.s()) {
                DBUtil__DBUtil_androidKt$performSuspending$lambda$1$$inlined$internalPerform$1 dBUtil__DBUtil_androidKt$performSuspending$lambda$1$$inlined$internalPerform$1 = new DBUtil__DBUtil_androidKt$performSuspending$lambda$1$$inlined$internalPerform$1(roomDatabase, null, function1, z2, z);
                dBUtil__DBUtil_androidKt$performSuspending$2.n = 1;
                Object objX = roomDatabase.x(z, dBUtil__DBUtil_androidKt$performSuspending$lambda$1$$inlined$internalPerform$1, dBUtil__DBUtil_androidKt$performSuspending$2);
                if (objX != coroutineSingletons) {
                    return objX;
                }
            } else {
                dBUtil__DBUtil_androidKt$performSuspending$2.i = roomDatabase;
                dBUtil__DBUtil_androidKt$performSuspending$2.j = function1;
                dBUtil__DBUtil_androidKt$performSuspending$2.k = z;
                dBUtil__DBUtil_androidKt$performSuspending$2.l = z2;
                dBUtil__DBUtil_androidKt$performSuspending$2.n = 2;
                CoroutineContext coroutineContextB = b(roomDatabase, z2, dBUtil__DBUtil_androidKt$performSuspending$2);
                if (coroutineContextB != coroutineSingletons) {
                    roomDatabase2 = roomDatabase;
                    function2 = function1;
                    z3 = z2;
                    obj = coroutineContextB;
                    z4 = z;
                }
            }
        }
        if (i2 == 1) {
            ResultKt.b(obj);
            return obj;
        }
        if (i2 != 2) {
            if (i2 == 3) {
                ResultKt.b(obj);
                return obj;
            }
            j.m("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        boolean z5 = dBUtil__DBUtil_androidKt$performSuspending$2.l;
        boolean z6 = dBUtil__DBUtil_androidKt$performSuspending$2.k;
        Function1 function3 = dBUtil__DBUtil_androidKt$performSuspending$2.j;
        RoomDatabase roomDatabase3 = dBUtil__DBUtil_androidKt$performSuspending$2.i;
        ResultKt.b(obj);
        z3 = z5;
        z4 = z6;
        function2 = function3;
        roomDatabase2 = roomDatabase3;
        DBUtil__DBUtil_androidKt$performSuspending$$inlined$compatCoroutineExecute$DBUtil__DBUtil_androidKt$1 dBUtil__DBUtil_androidKt$performSuspending$$inlined$compatCoroutineExecute$DBUtil__DBUtil_androidKt$1 = new DBUtil__DBUtil_androidKt$performSuspending$$inlined$compatCoroutineExecute$DBUtil__DBUtil_androidKt$1(roomDatabase2, null, function2, z4, z3);
        dBUtil__DBUtil_androidKt$performSuspending$2.i = null;
        dBUtil__DBUtil_androidKt$performSuspending$2.j = null;
        dBUtil__DBUtil_androidKt$performSuspending$2.n = 3;
        Object objF = BuildersKt.f((CoroutineContext) obj, dBUtil__DBUtil_androidKt$performSuspending$$inlined$compatCoroutineExecute$DBUtil__DBUtil_androidKt$1, dBUtil__DBUtil_androidKt$performSuspending$2);
        return objF == coroutineSingletons ? coroutineSingletons : objF;
    }

    public static final Cursor e(RoomDatabase roomDatabase, SupportSQLiteQuery supportSQLiteQuery, boolean z) throws IOException {
        roomDatabase.getClass();
        supportSQLiteQuery.getClass();
        roomDatabase.a();
        roomDatabase.b();
        Cursor cursorG1 = roomDatabase.l().N0().g1(supportSQLiteQuery);
        if (z && (cursorG1 instanceof AbstractWindowedCursor)) {
            AbstractWindowedCursor abstractWindowedCursor = (AbstractWindowedCursor) cursorG1;
            int count = abstractWindowedCursor.getCount();
            if ((abstractWindowedCursor.hasWindow() ? abstractWindowedCursor.getWindow().getNumRows() : count) < count) {
                try {
                    MatrixCursor matrixCursor = new MatrixCursor(cursorG1.getColumnNames(), cursorG1.getCount());
                    while (cursorG1.moveToNext()) {
                        Object[] objArr = new Object[cursorG1.getColumnCount()];
                        int columnCount = cursorG1.getColumnCount();
                        for (int i = 0; i < columnCount; i++) {
                            int type = cursorG1.getType(i);
                            if (type == 0) {
                                objArr[i] = null;
                            } else if (type == 1) {
                                objArr[i] = Long.valueOf(cursorG1.getLong(i));
                            } else if (type == 2) {
                                objArr[i] = Double.valueOf(cursorG1.getDouble(i));
                            } else if (type == 3) {
                                objArr[i] = cursorG1.getString(i);
                            } else {
                                if (type != 4) {
                                    throw new IllegalStateException();
                                }
                                objArr[i] = cursorG1.getBlob(i);
                            }
                        }
                        matrixCursor.addRow(objArr);
                    }
                    cursorG1.close();
                    return matrixCursor;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        CloseableKt.a(cursorG1, th);
                        throw th2;
                    }
                }
            }
        }
        return cursorG1;
    }
}
