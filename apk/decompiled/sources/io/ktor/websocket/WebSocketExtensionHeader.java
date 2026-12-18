package io.ktor.websocket;

import androidx.compose.foundation.layout.WindowInsetsSides;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/websocket/WebSocketExtensionHeader;", "", "ktor-websockets"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class WebSocketExtensionHeader {
    public final String a;
    public final ArrayList b;

    public WebSocketExtensionHeader(String str, ArrayList arrayList) {
        str.getClass();
        this.a = str;
        this.b = arrayList;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.a);
        sb.append(' ');
        ArrayList arrayList = this.b;
        sb.append(arrayList.isEmpty() ? "" : "; ".concat(CollectionsKt.D(arrayList, ";", null, null, null, 62)));
        return sb.toString();
    }
}
