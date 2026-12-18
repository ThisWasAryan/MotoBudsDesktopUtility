package io.ktor.utils.io.core;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import java.io.EOFException;
import java.nio.ByteBuffer;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.io.Buffer;
import kotlinx.io.Segment;
import kotlinx.io.Source;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ktor-io"}, k = 2, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class ByteReadPacketExtensions_jvmKt {
    public static final void a(Source source, Function1 function1) throws EOFException {
        source.getClass();
        function1.getClass();
        Buffer h = source.getH();
        if (h.o()) {
            j.x("Buffer is empty");
            return;
        }
        Segment segment = h.f;
        segment.getClass();
        byte[] bArr = segment.a;
        int i = segment.b;
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr, i, segment.c - i);
        byteBufferWrap.getClass();
        function1.i(byteBufferWrap);
        int iPosition = byteBufferWrap.position() - i;
        if (iPosition != 0) {
            if (iPosition < 0) {
                j.m("Returned negative read bytes count");
            } else if (iPosition <= segment.b()) {
                h.skip(iPosition);
            } else {
                j.m("Returned too many bytes");
            }
        }
    }
}
