package io.ktor.util;

import androidx.compose.foundation.layout.WindowInsetsSides;
import io.ktor.utils.io.ByteReadChannel;
import io.ktor.utils.io.WriterScope;
import java.nio.ByteBuffer;
import java.util.zip.CRC32;
import java.util.zip.Inflater;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lio/ktor/utils/io/WriterScope;"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "io.ktor.util.EncodersJvmKt$inflate$1", f = "EncodersJvm.kt", l = {91, 108, 109, 119, 126, 131, 143}, m = "invokeSuspend", v = 1)
@SourceDebugExtension
final class EncodersJvmKt$inflate$1 extends SuspendLambda implements Function2<WriterScope, Continuation<? super Unit>, Object> {
    public ByteBuffer j;
    public ByteBuffer k;
    public Inflater l;
    public CRC32 m;
    public Ref.IntRef n;
    public Ref.IntRef o;
    public short p;
    public byte q;
    public byte r;
    public int s;
    public int t;
    public /* synthetic */ Object u;
    public final /* synthetic */ boolean v;
    public final /* synthetic */ ByteReadChannel w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EncodersJvmKt$inflate$1(boolean z, ByteReadChannel byteReadChannel, Continuation continuation) {
        super(2, continuation);
        this.v = z;
        this.w = byteReadChannel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        EncodersJvmKt$inflate$1 encodersJvmKt$inflate$1 = new EncodersJvmKt$inflate$1(this.v, this.w, continuation);
        encodersJvmKt$inflate$1.u = obj;
        return encodersJvmKt$inflate$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((EncodersJvmKt$inflate$1) create((WriterScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:67:0x01d0 A[Catch: all -> 0x0029, TryCatch #2 {all -> 0x0029, blocks: (B:7:0x0022, B:94:0x0281, B:96:0x0289, B:99:0x0290, B:100:0x0297, B:101:0x0298, B:89:0x0261, B:91:0x0267, B:103:0x02ac, B:105:0x02b4, B:107:0x02d4, B:110:0x02d9, B:111:0x02fd, B:112:0x02fe, B:113:0x0305, B:114:0x0306, B:115:0x0329, B:116:0x032a, B:120:0x033e, B:121:0x0345, B:73:0x0203, B:75:0x0209, B:77:0x020f, B:85:0x0252, B:65:0x01ca, B:67:0x01d0, B:70:0x01e9, B:72:0x01f1, B:86:0x0257, B:88:0x025d, B:122:0x0346, B:64:0x01c5), top: B:131:0x000f }] */
    /* JADX WARN: Code duplicated, block: B:69:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:70:0x01e9 A[Catch: all -> 0x0029, PHI: r3 r5 r9 r10 r11 r12
  0x01e9: PHI (r3v32 kotlin.jvm.internal.Ref$IntRef) = (r3v31 kotlin.jvm.internal.Ref$IntRef), (r3v33 kotlin.jvm.internal.Ref$IntRef) binds: [B:18:0x0056, B:68:0x01e5] A[DONT_GENERATE, DONT_INLINE]
  0x01e9: PHI (r5v13 java.lang.Object) = (r5v12 java.lang.Object), (r5v20 java.lang.Object) binds: [B:18:0x0056, B:68:0x01e5] A[DONT_GENERATE, DONT_INLINE]
  0x01e9: PHI (r9v18 java.util.zip.Inflater) = (r9v17 java.util.zip.Inflater), (r9v19 java.util.zip.Inflater) binds: [B:18:0x0056, B:68:0x01e5] A[DONT_GENERATE, DONT_INLINE]
  0x01e9: PHI (r10v18 java.nio.ByteBuffer) = (r10v17 java.nio.ByteBuffer), (r10v19 java.nio.ByteBuffer) binds: [B:18:0x0056, B:68:0x01e5] A[DONT_GENERATE, DONT_INLINE]
  0x01e9: PHI (r11v22 java.nio.ByteBuffer) = (r11v21 java.nio.ByteBuffer), (r11v23 java.nio.ByteBuffer) binds: [B:18:0x0056, B:68:0x01e5] A[DONT_GENERATE, DONT_INLINE]
  0x01e9: PHI (r12v12 java.util.zip.CRC32) = (r12v11 java.util.zip.CRC32), (r12v13 java.util.zip.CRC32) binds: [B:18:0x0056, B:68:0x01e5] A[DONT_GENERATE, DONT_INLINE], TryCatch #2 {all -> 0x0029, blocks: (B:7:0x0022, B:94:0x0281, B:96:0x0289, B:99:0x0290, B:100:0x0297, B:101:0x0298, B:89:0x0261, B:91:0x0267, B:103:0x02ac, B:105:0x02b4, B:107:0x02d4, B:110:0x02d9, B:111:0x02fd, B:112:0x02fe, B:113:0x0305, B:114:0x0306, B:115:0x0329, B:116:0x032a, B:120:0x033e, B:121:0x0345, B:73:0x0203, B:75:0x0209, B:77:0x020f, B:85:0x0252, B:65:0x01ca, B:67:0x01d0, B:70:0x01e9, B:72:0x01f1, B:86:0x0257, B:88:0x025d, B:122:0x0346, B:64:0x01c5), top: B:131:0x000f }] */
    /* JADX WARN: Code duplicated, block: B:72:0x01f1 A[Catch: all -> 0x0029, TryCatch #2 {all -> 0x0029, blocks: (B:7:0x0022, B:94:0x0281, B:96:0x0289, B:99:0x0290, B:100:0x0297, B:101:0x0298, B:89:0x0261, B:91:0x0267, B:103:0x02ac, B:105:0x02b4, B:107:0x02d4, B:110:0x02d9, B:111:0x02fd, B:112:0x02fe, B:113:0x0305, B:114:0x0306, B:115:0x0329, B:116:0x032a, B:120:0x033e, B:121:0x0345, B:73:0x0203, B:75:0x0209, B:77:0x020f, B:85:0x0252, B:65:0x01ca, B:67:0x01d0, B:70:0x01e9, B:72:0x01f1, B:86:0x0257, B:88:0x025d, B:122:0x0346, B:64:0x01c5), top: B:131:0x000f }] */
    /* JADX WARN: Code duplicated, block: B:75:0x0209 A[Catch: all -> 0x0029, TryCatch #2 {all -> 0x0029, blocks: (B:7:0x0022, B:94:0x0281, B:96:0x0289, B:99:0x0290, B:100:0x0297, B:101:0x0298, B:89:0x0261, B:91:0x0267, B:103:0x02ac, B:105:0x02b4, B:107:0x02d4, B:110:0x02d9, B:111:0x02fd, B:112:0x02fe, B:113:0x0305, B:114:0x0306, B:115:0x0329, B:116:0x032a, B:120:0x033e, B:121:0x0345, B:73:0x0203, B:75:0x0209, B:77:0x020f, B:85:0x0252, B:65:0x01ca, B:67:0x01d0, B:70:0x01e9, B:72:0x01f1, B:86:0x0257, B:88:0x025d, B:122:0x0346, B:64:0x01c5), top: B:131:0x000f }] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:71:0x01ef -> B:65:0x01ca). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:72:0x01f1 -> B:73:0x0203). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:80:0x022d -> B:132:0x0233). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:92:0x027e -> B:94:0x0281). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r19) {
        /*
            Method dump skipped, instruction units count: 874
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.util.EncodersJvmKt$inflate$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
