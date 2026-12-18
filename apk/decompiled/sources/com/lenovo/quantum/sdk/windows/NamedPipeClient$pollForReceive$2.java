package com.lenovo.quantum.sdk.windows;

import com.lenovo.quantum.sdk.QTCallback;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public final class NamedPipeClient$pollForReceive$2 extends SuspendLambda implements Function2 {
    public final /* synthetic */ QTCallback $callback;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ NamedPipeClient this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NamedPipeClient$pollForReceive$2(NamedPipeClient namedPipeClient, QTCallback qTCallback, Continuation continuation) {
        super(2, continuation);
        this.this$0 = namedPipeClient;
        this.$callback = qTCallback;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        NamedPipeClient$pollForReceive$2 namedPipeClient$pollForReceive$2 = new NamedPipeClient$pollForReceive$2(this.this$0, this.$callback, continuation);
        namedPipeClient$pollForReceive$2.L$0 = obj;
        return namedPipeClient$pollForReceive$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((NamedPipeClient$pollForReceive$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x003e  */
    /* JADX WARN: Code duplicated, block: B:16:0x0046  */
    /* JADX WARN: Code duplicated, block: B:18:0x0050 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:21:0x0055  */
    /* JADX WARN: Code duplicated, block: B:24:0x006d A[Catch: Exception -> 0x0076, TryCatch #1 {Exception -> 0x0076, blocks: (B:22:0x0059, B:24:0x006d, B:29:0x007c, B:36:0x0091, B:39:0x009b, B:40:0x00a3, B:43:0x00ad, B:45:0x00b7, B:48:0x00c3, B:50:0x00db, B:51:0x00ff, B:52:0x0106, B:55:0x0110, B:57:0x011a, B:58:0x011e, B:59:0x0122, B:64:0x0132, B:66:0x013c, B:67:0x0140, B:68:0x0144, B:76:0x0159, B:78:0x0165, B:80:0x0171, B:81:0x018a, B:83:0x0198, B:84:0x019d, B:70:0x014b, B:71:0x0152, B:61:0x0129, B:62:0x0130, B:85:0x01b9), top: B:93:0x0059, inners: #0, #2 }] */
    /* JADX WARN: Code duplicated, block: B:27:0x0079  */
    /* JADX WARN: Code duplicated, block: B:29:0x007c A[Catch: Exception -> 0x0076, TryCatch #1 {Exception -> 0x0076, blocks: (B:22:0x0059, B:24:0x006d, B:29:0x007c, B:36:0x0091, B:39:0x009b, B:40:0x00a3, B:43:0x00ad, B:45:0x00b7, B:48:0x00c3, B:50:0x00db, B:51:0x00ff, B:52:0x0106, B:55:0x0110, B:57:0x011a, B:58:0x011e, B:59:0x0122, B:64:0x0132, B:66:0x013c, B:67:0x0140, B:68:0x0144, B:76:0x0159, B:78:0x0165, B:80:0x0171, B:81:0x018a, B:83:0x0198, B:84:0x019d, B:70:0x014b, B:71:0x0152, B:61:0x0129, B:62:0x0130, B:85:0x01b9), top: B:93:0x0059, inners: #0, #2 }] */
    /* JADX WARN: Code duplicated, block: B:31:0x0085  */
    /* JADX WARN: Code duplicated, block: B:33:0x008a  */
    /* JADX WARN: Code duplicated, block: B:35:0x008f A[ADDED_TO_REGION, REMOVE] */
    /* JADX WARN: Code duplicated, block: B:36:0x0091 A[Catch: Exception -> 0x0076, TryCatch #1 {Exception -> 0x0076, blocks: (B:22:0x0059, B:24:0x006d, B:29:0x007c, B:36:0x0091, B:39:0x009b, B:40:0x00a3, B:43:0x00ad, B:45:0x00b7, B:48:0x00c3, B:50:0x00db, B:51:0x00ff, B:52:0x0106, B:55:0x0110, B:57:0x011a, B:58:0x011e, B:59:0x0122, B:64:0x0132, B:66:0x013c, B:67:0x0140, B:68:0x0144, B:76:0x0159, B:78:0x0165, B:80:0x0171, B:81:0x018a, B:83:0x0198, B:84:0x019d, B:70:0x014b, B:71:0x0152, B:61:0x0129, B:62:0x0130, B:85:0x01b9), top: B:93:0x0059, inners: #0, #2 }] */
    /* JADX WARN: Code duplicated, block: B:40:0x00a3 A[Catch: Exception -> 0x0076, TryCatch #1 {Exception -> 0x0076, blocks: (B:22:0x0059, B:24:0x006d, B:29:0x007c, B:36:0x0091, B:39:0x009b, B:40:0x00a3, B:43:0x00ad, B:45:0x00b7, B:48:0x00c3, B:50:0x00db, B:51:0x00ff, B:52:0x0106, B:55:0x0110, B:57:0x011a, B:58:0x011e, B:59:0x0122, B:64:0x0132, B:66:0x013c, B:67:0x0140, B:68:0x0144, B:76:0x0159, B:78:0x0165, B:80:0x0171, B:81:0x018a, B:83:0x0198, B:84:0x019d, B:70:0x014b, B:71:0x0152, B:61:0x0129, B:62:0x0130, B:85:0x01b9), top: B:93:0x0059, inners: #0, #2 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:43:0x00ad A[Catch: Exception -> 0x0076, TryCatch #1 {Exception -> 0x0076, blocks: (B:22:0x0059, B:24:0x006d, B:29:0x007c, B:36:0x0091, B:39:0x009b, B:40:0x00a3, B:43:0x00ad, B:45:0x00b7, B:48:0x00c3, B:50:0x00db, B:51:0x00ff, B:52:0x0106, B:55:0x0110, B:57:0x011a, B:58:0x011e, B:59:0x0122, B:64:0x0132, B:66:0x013c, B:67:0x0140, B:68:0x0144, B:76:0x0159, B:78:0x0165, B:80:0x0171, B:81:0x018a, B:83:0x0198, B:84:0x019d, B:70:0x014b, B:71:0x0152, B:61:0x0129, B:62:0x0130, B:85:0x01b9), top: B:93:0x0059, inners: #0, #2 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x00b7 A[Catch: Exception -> 0x0076, TryCatch #1 {Exception -> 0x0076, blocks: (B:22:0x0059, B:24:0x006d, B:29:0x007c, B:36:0x0091, B:39:0x009b, B:40:0x00a3, B:43:0x00ad, B:45:0x00b7, B:48:0x00c3, B:50:0x00db, B:51:0x00ff, B:52:0x0106, B:55:0x0110, B:57:0x011a, B:58:0x011e, B:59:0x0122, B:64:0x0132, B:66:0x013c, B:67:0x0140, B:68:0x0144, B:76:0x0159, B:78:0x0165, B:80:0x0171, B:81:0x018a, B:83:0x0198, B:84:0x019d, B:70:0x014b, B:71:0x0152, B:61:0x0129, B:62:0x0130, B:85:0x01b9), top: B:93:0x0059, inners: #0, #2 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:50:0x00db A[Catch: Exception -> 0x0076, TryCatch #1 {Exception -> 0x0076, blocks: (B:22:0x0059, B:24:0x006d, B:29:0x007c, B:36:0x0091, B:39:0x009b, B:40:0x00a3, B:43:0x00ad, B:45:0x00b7, B:48:0x00c3, B:50:0x00db, B:51:0x00ff, B:52:0x0106, B:55:0x0110, B:57:0x011a, B:58:0x011e, B:59:0x0122, B:64:0x0132, B:66:0x013c, B:67:0x0140, B:68:0x0144, B:76:0x0159, B:78:0x0165, B:80:0x0171, B:81:0x018a, B:83:0x0198, B:84:0x019d, B:70:0x014b, B:71:0x0152, B:61:0x0129, B:62:0x0130, B:85:0x01b9), top: B:93:0x0059, inners: #0, #2 }] */
    /* JADX WARN: Code duplicated, block: B:52:0x0106 A[Catch: Exception -> 0x0076, TryCatch #1 {Exception -> 0x0076, blocks: (B:22:0x0059, B:24:0x006d, B:29:0x007c, B:36:0x0091, B:39:0x009b, B:40:0x00a3, B:43:0x00ad, B:45:0x00b7, B:48:0x00c3, B:50:0x00db, B:51:0x00ff, B:52:0x0106, B:55:0x0110, B:57:0x011a, B:58:0x011e, B:59:0x0122, B:64:0x0132, B:66:0x013c, B:67:0x0140, B:68:0x0144, B:76:0x0159, B:78:0x0165, B:80:0x0171, B:81:0x018a, B:83:0x0198, B:84:0x019d, B:70:0x014b, B:71:0x0152, B:61:0x0129, B:62:0x0130, B:85:0x01b9), top: B:93:0x0059, inners: #0, #2 }] */
    /* JADX WARN: Code duplicated, block: B:54:0x010e  */
    /* JADX WARN: Code duplicated, block: B:55:0x0110 A[Catch: Exception -> 0x0076, TryCatch #1 {Exception -> 0x0076, blocks: (B:22:0x0059, B:24:0x006d, B:29:0x007c, B:36:0x0091, B:39:0x009b, B:40:0x00a3, B:43:0x00ad, B:45:0x00b7, B:48:0x00c3, B:50:0x00db, B:51:0x00ff, B:52:0x0106, B:55:0x0110, B:57:0x011a, B:58:0x011e, B:59:0x0122, B:64:0x0132, B:66:0x013c, B:67:0x0140, B:68:0x0144, B:76:0x0159, B:78:0x0165, B:80:0x0171, B:81:0x018a, B:83:0x0198, B:84:0x019d, B:70:0x014b, B:71:0x0152, B:61:0x0129, B:62:0x0130, B:85:0x01b9), top: B:93:0x0059, inners: #0, #2 }] */
    /* JADX WARN: Code duplicated, block: B:57:0x011a A[Catch: Exception -> 0x0076, TRY_LEAVE, TryCatch #1 {Exception -> 0x0076, blocks: (B:22:0x0059, B:24:0x006d, B:29:0x007c, B:36:0x0091, B:39:0x009b, B:40:0x00a3, B:43:0x00ad, B:45:0x00b7, B:48:0x00c3, B:50:0x00db, B:51:0x00ff, B:52:0x0106, B:55:0x0110, B:57:0x011a, B:58:0x011e, B:59:0x0122, B:64:0x0132, B:66:0x013c, B:67:0x0140, B:68:0x0144, B:76:0x0159, B:78:0x0165, B:80:0x0171, B:81:0x018a, B:83:0x0198, B:84:0x019d, B:70:0x014b, B:71:0x0152, B:61:0x0129, B:62:0x0130, B:85:0x01b9), top: B:93:0x0059, inners: #0, #2 }] */
    /* JADX WARN: Code duplicated, block: B:63:0x0131  */
    /* JADX WARN: Code duplicated, block: B:66:0x013c A[Catch: Exception -> 0x0076, TRY_LEAVE, TryCatch #1 {Exception -> 0x0076, blocks: (B:22:0x0059, B:24:0x006d, B:29:0x007c, B:36:0x0091, B:39:0x009b, B:40:0x00a3, B:43:0x00ad, B:45:0x00b7, B:48:0x00c3, B:50:0x00db, B:51:0x00ff, B:52:0x0106, B:55:0x0110, B:57:0x011a, B:58:0x011e, B:59:0x0122, B:64:0x0132, B:66:0x013c, B:67:0x0140, B:68:0x0144, B:76:0x0159, B:78:0x0165, B:80:0x0171, B:81:0x018a, B:83:0x0198, B:84:0x019d, B:70:0x014b, B:71:0x0152, B:61:0x0129, B:62:0x0130, B:85:0x01b9), top: B:93:0x0059, inners: #0, #2 }] */
    /* JADX WARN: Code duplicated, block: B:72:0x0153  */
    /* JADX WARN: Code duplicated, block: B:74:0x0156 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:84:0x019d A[Catch: Exception -> 0x0076, TryCatch #1 {Exception -> 0x0076, blocks: (B:22:0x0059, B:24:0x006d, B:29:0x007c, B:36:0x0091, B:39:0x009b, B:40:0x00a3, B:43:0x00ad, B:45:0x00b7, B:48:0x00c3, B:50:0x00db, B:51:0x00ff, B:52:0x0106, B:55:0x0110, B:57:0x011a, B:58:0x011e, B:59:0x0122, B:64:0x0132, B:66:0x013c, B:67:0x0140, B:68:0x0144, B:76:0x0159, B:78:0x0165, B:80:0x0171, B:81:0x018a, B:83:0x0198, B:84:0x019d, B:70:0x014b, B:71:0x0152, B:61:0x0129, B:62:0x0130, B:85:0x01b9), top: B:93:0x0059, inners: #0, #2 }] */
    /* JADX WARN: Code duplicated, block: B:85:0x01b9 A[Catch: Exception -> 0x0076, TRY_LEAVE, TryCatch #1 {Exception -> 0x0076, blocks: (B:22:0x0059, B:24:0x006d, B:29:0x007c, B:36:0x0091, B:39:0x009b, B:40:0x00a3, B:43:0x00ad, B:45:0x00b7, B:48:0x00c3, B:50:0x00db, B:51:0x00ff, B:52:0x0106, B:55:0x0110, B:57:0x011a, B:58:0x011e, B:59:0x0122, B:64:0x0132, B:66:0x013c, B:67:0x0140, B:68:0x0144, B:76:0x0159, B:78:0x0165, B:80:0x0171, B:81:0x018a, B:83:0x0198, B:84:0x019d, B:70:0x014b, B:71:0x0152, B:61:0x0129, B:62:0x0130, B:85:0x01b9), top: B:93:0x0059, inners: #0, #2 }] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x004e -> B:19:0x0051). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            Method dump skipped, instruction units count: 505
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lenovo.quantum.sdk.windows.NamedPipeClient$pollForReceive$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
