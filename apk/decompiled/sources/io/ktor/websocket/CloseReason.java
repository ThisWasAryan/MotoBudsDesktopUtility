package io.ktor.websocket;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.l;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.collections.AbstractList;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lio/ktor/websocket/CloseReason;", "", "Codes", "ktor-websockets"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final /* data */ class CloseReason {
    public final short a;
    public final String b;

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 io.ktor.websocket.CloseReason$Codes[], still in use, count: 1, list:
  (r0v1 io.ktor.websocket.CloseReason$Codes[]) from 0x0084: INVOKE (r0v2 kotlin.enums.EnumEntries) = (r0v1 io.ktor.websocket.CloseReason$Codes[]) STATIC call: kotlin.enums.EnumEntriesKt.a(java.lang.Enum[]):kotlin.enums.EnumEntries A[MD:(java.lang.Enum[]):kotlin.enums.EnumEntries (m)] (LINE:133)
    	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
    	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
    	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
    	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
    	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
    	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
    	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
     */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lio/ktor/websocket/CloseReason$Codes;", "", "Companion", "ktor-websockets"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    @SourceDebugExtension
    public static final class Codes {
        /* JADX INFO: Fake field, exist only in values array */
        NORMAL((short) 1000),
        /* JADX INFO: Fake field, exist only in values array */
        GOING_AWAY((short) 1001),
        /* JADX INFO: Fake field, exist only in values array */
        PROTOCOL_ERROR((short) 1002),
        /* JADX INFO: Fake field, exist only in values array */
        CANNOT_ACCEPT((short) 1003),
        /* JADX INFO: Fake field, exist only in values array */
        CLOSED_ABNORMALLY((short) 1006),
        /* JADX INFO: Fake field, exist only in values array */
        NOT_CONSISTENT((short) 1007),
        /* JADX INFO: Fake field, exist only in values array */
        VIOLATED_POLICY((short) 1008),
        /* JADX INFO: Fake field, exist only in values array */
        TOO_BIG((short) 1009),
        /* JADX INFO: Fake field, exist only in values array */
        NO_EXTENSION((short) 1010),
        INTERNAL_ERROR((short) 1011),
        /* JADX INFO: Fake field, exist only in values array */
        SERVICE_RESTART((short) 1012),
        /* JADX INFO: Fake field, exist only in values array */
        TRY_AGAIN_LATER((short) 1013);

        public static final Companion g;
        public static final LinkedHashMap h;
        public static final /* synthetic */ EnumEntries k;
        public final short f;

        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010$\n\u0002\u0010\n\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R \u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lio/ktor/websocket/CloseReason$Codes$Companion;", "", "", "", "Lio/ktor/websocket/CloseReason$Codes;", "byCodeMap", "Ljava/util/Map;", "ktor-websockets"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
        public static final class Companion {
        }

        /* JADX WARN: Multi-variable type inference failed */
        static {
            EnumEntries enumEntriesA = EnumEntriesKt.a(codesArr);
            k = enumEntriesA;
            g = new Companion();
            int iE = MapsKt.e(CollectionsKt.o(enumEntriesA, 10));
            LinkedHashMap linkedHashMap = new LinkedHashMap(iE < 16 ? 16 : iE);
            for (Object obj : (AbstractList) enumEntriesA) {
                linkedHashMap.put(Short.valueOf(((Codes) obj).f), obj);
            }
            h = linkedHashMap;
        }

        public Codes(short s) {
            super(str, i);
            this.f = s;
        }

        public static Codes valueOf(String str) {
            return (Codes) Enum.valueOf(Codes.class, str);
        }

        public static Codes[] values() {
            return (Codes[]) j.clone();
        }
    }

    public CloseReason(short s, String str) {
        str.getClass();
        this.a = s;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CloseReason)) {
            return false;
        }
        CloseReason closeReason = (CloseReason) obj;
        return this.a == closeReason.a && Intrinsics.a(this.b, closeReason.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Short.hashCode(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CloseReason(reason=");
        Codes.g.getClass();
        LinkedHashMap linkedHashMap = Codes.h;
        short s = this.a;
        Object objValueOf = (Codes) linkedHashMap.get(Short.valueOf(s));
        if (objValueOf == null) {
            objValueOf = Short.valueOf(s);
        }
        sb.append(objValueOf);
        sb.append(", message=");
        return l.o(sb, this.b, ')');
    }
}
