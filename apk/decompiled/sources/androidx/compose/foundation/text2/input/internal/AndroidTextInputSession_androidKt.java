package androidx.compose.foundation.text2.input.internal;

import android.view.View;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.ui.platform.PlatformTextInputSession;
import androidx.compose.ui.text.input.ImeOptions;
import defpackage.j;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.CoroutineScopeKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"foundation_release"}, k = 2, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
public final class AndroidTextInputSession_androidKt {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final void a(PlatformTextInputSession platformTextInputSession, TransformedTextFieldState transformedTextFieldState, ImeOptions imeOptions, Function1 function1, ContinuationImpl continuationImpl) {
        AndroidTextInputSession_androidKt$platformSpecificTextInputSession$1 androidTextInputSession_androidKt$platformSpecificTextInputSession$1;
        if (continuationImpl instanceof AndroidTextInputSession_androidKt$platformSpecificTextInputSession$1) {
            androidTextInputSession_androidKt$platformSpecificTextInputSession$1 = (AndroidTextInputSession_androidKt$platformSpecificTextInputSession$1) continuationImpl;
            int i = androidTextInputSession_androidKt$platformSpecificTextInputSession$1.j;
            if ((i & Integer.MIN_VALUE) != 0) {
                androidTextInputSession_androidKt$platformSpecificTextInputSession$1.j = i - Integer.MIN_VALUE;
            } else {
                androidTextInputSession_androidKt$platformSpecificTextInputSession$1 = new AndroidTextInputSession_androidKt$platformSpecificTextInputSession$1(continuationImpl);
            }
        } else {
            androidTextInputSession_androidKt$platformSpecificTextInputSession$1 = new AndroidTextInputSession_androidKt$platformSpecificTextInputSession$1(continuationImpl);
        }
        Object obj = androidTextInputSession_androidKt$platformSpecificTextInputSession$1.i;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i2 = androidTextInputSession_androidKt$platformSpecificTextInputSession$1.j;
        if (i2 == 0) {
            ResultKt.b(obj);
            View f = platformTextInputSession.getF();
            Function1 function2 = ComposeInputMethodManager_androidKt.a;
            AndroidTextInputSession_androidKt$platformSpecificTextInputSession$2 androidTextInputSession_androidKt$platformSpecificTextInputSession$2 = new AndroidTextInputSession_androidKt$platformSpecificTextInputSession$2(platformTextInputSession, transformedTextFieldState, new ComposeInputMethodManagerImplApi24(f), imeOptions, function1, null);
            androidTextInputSession_androidKt$platformSpecificTextInputSession$1.j = 1;
            if (CoroutineScopeKt.c(androidTextInputSession_androidKt$platformSpecificTextInputSession$2, androidTextInputSession_androidKt$platformSpecificTextInputSession$1) == coroutineSingletons) {
                return;
            }
        } else {
            if (i2 != 1) {
                j.m("call to 'resume' before 'invoke' with coroutine");
                return;
            }
            ResultKt.b(obj);
        }
        j.t();
    }
}
