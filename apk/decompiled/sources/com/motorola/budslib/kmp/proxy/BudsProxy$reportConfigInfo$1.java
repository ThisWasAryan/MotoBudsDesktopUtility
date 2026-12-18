package com.motorola.budslib.kmp.proxy;

import android.util.Log;
import androidx.compose.foundation.layout.WindowInsetsSides;
import com.motorola.budslib.kmp.BudsLogger;
import com.motorola.budslib.kmp.server.constant.BudsPacket;
import com.motorola.budslib.kmp.server.utils.PduParser;
import defpackage.aa;
import defpackage.e3;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "com.motorola.budslib.kmp.proxy.BudsProxy$reportConfigInfo$1", f = "BudsProxy.kt", l = {}, m = "invokeSuspend", v = 2)
final class BudsProxy$reportConfigInfo$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ byte[] j;
    public final /* synthetic */ BudsProxy k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BudsProxy$reportConfigInfo$1(BudsProxy budsProxy, Continuation continuation, byte[] bArr) {
        super(2, continuation);
        this.j = bArr;
        this.k = budsProxy;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new BudsProxy$reportConfigInfo$1(this.k, continuation, this.j);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        BudsProxy$reportConfigInfo$1 budsProxy$reportConfigInfo$1 = (BudsProxy$reportConfigInfo$1) create((CoroutineScope) obj, (Continuation) obj2);
        Unit unit = Unit.a;
        budsProxy$reportConfigInfo$1.invokeSuspend(unit);
        return unit;
    }

    /* JADX WARN: Code duplicated, block: B:6:0x0014  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        int i;
        ArrayList arrayList;
        String strH;
        List list;
        int i2;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        ResultKt.b(obj);
        Throwable th = null;
        byte[] bArr = this.j;
        int i3 = 0;
        if (bArr != null) {
            int i4 = 8;
            if (bArr.length < 8) {
                i = 0;
                Log.e("PduParser", "invalid pdu ", null);
            } else {
                arrayList = new ArrayList();
                String strConcat = ArraysKt.J(bArr, ",", new aa(23), 30).concat(",");
                BudsLogger.a("PduParser", "parseMultiPdu: hex data ".concat(strConcat));
                List listN = StringsKt.N(strConcat, new String[]{"54,41,49,4c,48,45,41,44,"}, 6);
                if (!listN.isEmpty()) {
                    int size = listN.size();
                    int i5 = 0;
                    while (true) {
                        if (i5 < size) {
                            if (i5 == 0) {
                                strH = listN.get(i5) + "54,41,49,4c,";
                            } else if (i5 == listN.size() - 1) {
                                strH = e3.h(listN.get(i5), "48,45,41,44,");
                            } else {
                                strH = "48,45,41,44," + listN.get(i5) + "54,41,49,4c,";
                            }
                            String strM = StringsKt.M(StringsKt.M(strH, "54,41,49,4c,", ""), ",", "");
                            int i6 = i4;
                            if (strM.length() < 36) {
                                Log.e("PduParser", "received unexpected data ".concat(strM), th);
                                list = listN;
                                i = i3;
                                i2 = i6;
                            } else {
                                byte[] bArrM = PduParser.m(strM.substring(i3, strM.length() - 8));
                                byte[] bArrC = PduParser.c(PduParser.m(strM.substring(strM.length() - 8)));
                                int length = bArrC.length;
                                long j = 0;
                                int i7 = i3;
                                while (i7 < length) {
                                    j += (((long) bArrC[(bArrC.length - i7) - 1]) & 255) << (i7 * 8);
                                    i7++;
                                    listN = listN;
                                }
                                list = listN;
                                if (PduParser.h(bArrM) != j) {
                                    Log.e("PduParser", "CRC verify failed for packet segment " + i5, null);
                                }
                                String strM2 = StringsKt.M(strM, StringsKt.M("48,45,41,44,", ",", ""), "");
                                String strSubstring = strM2.substring(4, strM2.length() - 8);
                                BudsLogger.a("PduParser", "parseMultiPdu: last data ".concat(strSubstring));
                                byte[] bArrM2 = PduParser.m(strSubstring);
                                i = 0;
                                int iB = PduParser.b(PduParser.c(PduParser.l(bArrM2, 0, 2)));
                                int iB2 = PduParser.b(PduParser.l(bArrM2, 2, 1));
                                int iB3 = PduParser.b(PduParser.l(bArrM2, 3, 1));
                                int iB4 = PduParser.b(PduParser.l(bArrM2, 4, 2));
                                int iB5 = PduParser.b(PduParser.l(bArrM2, 6, 2));
                                if (bArrM2.length < iB4 + 8) {
                                    Log.e("PduParser", e3.e(iB4, bArrM2.length - 8, "payload length not match, expect is ", " actual is "), null);
                                } else {
                                    i2 = i6;
                                    arrayList.add(new BudsPacket.PDU(iB, iB2, iB3, iB4, iB5, PduParser.l(bArrM2, i2, iB4)));
                                }
                            }
                            i5++;
                            i3 = i;
                            th = null;
                            i4 = i2;
                            listN = list;
                        }
                    }
                }
                i = i3;
            }
            arrayList = null;
        } else {
            i = 0;
            Log.e("PduParser", "invalid pdu ", null);
            arrayList = null;
        }
        Unit unit = Unit.a;
        if (arrayList == null || arrayList.isEmpty()) {
            Log.e("BudsProxy", "pdu is null", null);
            return unit;
        }
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj2 = arrayList.get(i);
            i++;
            BudsPacket.PDU pdu = (BudsPacket.PDU) obj2;
            if (pdu != null) {
                Map map = BudsPacket.PDU.g;
                BudsLogger.a("BudsProxy", "receive response: " + pdu + " [" + BudsPacket.PDU.Companion.a(pdu.a) + "]");
                BudsProxy.e(this.k, pdu);
            }
        }
        return unit;
    }
}
