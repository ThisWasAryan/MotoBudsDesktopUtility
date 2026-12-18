package io.ktor.utils.io;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/utils/io/LineEnding;", "", "ktor-io"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class LineEnding {
    public static final LineEnding f;
    public static final LineEnding g;
    public static final /* synthetic */ LineEnding[] h;
    public static final /* synthetic */ EnumEntries i;

    static {
        LineEnding lineEnding = new LineEnding("Default", 0);
        f = lineEnding;
        LineEnding lineEnding2 = new LineEnding("Lenient", 1);
        g = lineEnding2;
        LineEnding[] lineEndingArr = {lineEnding, lineEnding2};
        h = lineEndingArr;
        i = EnumEntriesKt.a(lineEndingArr);
    }

    public static LineEnding valueOf(String str) {
        return (LineEnding) Enum.valueOf(LineEnding.class, str);
    }

    public static LineEnding[] values() {
        return (LineEnding[]) h.clone();
    }
}
