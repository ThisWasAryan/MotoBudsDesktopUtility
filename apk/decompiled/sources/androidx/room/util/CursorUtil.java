package androidx.room.util;

import android.database.Cursor;
import android.util.Log;
import androidx.annotation.RestrictTo;
import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import defpackage.l;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"room-runtime"}, k = 2, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
@JvmName
@RestrictTo
@SourceDebugExtension
public final class CursorUtil {
    public static final int a(Cursor cursor, String str) {
        cursor.getClass();
        int columnIndex = cursor.getColumnIndex(str);
        if (columnIndex >= 0) {
            return columnIndex;
        }
        int columnIndex2 = cursor.getColumnIndex("`" + str + '`');
        if (columnIndex2 >= 0) {
            return columnIndex2;
        }
        return -1;
    }

    public static final int b(Cursor cursor, String str) {
        String strI;
        cursor.getClass();
        int iA = a(cursor, str);
        if (iA >= 0) {
            return iA;
        }
        try {
            String[] columnNames = cursor.getColumnNames();
            columnNames.getClass();
            strI = ArraysKt.I(63, columnNames);
        } catch (Exception e) {
            Log.d("RoomCursorUtil", "Cannot collect column names for debug purposes", e);
            strI = "unknown";
        }
        j.x(l.l("column '", str, "' does not exist. Available columns: ", strI));
        return 0;
    }
}
