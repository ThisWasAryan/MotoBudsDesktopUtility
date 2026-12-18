package androidx.compose.ui.text.font;

import android.content.Context;
import android.util.TypedValue;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.content.res.ResourcesCompat;
import defpackage.j;
import defpackage.y5;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.DispatchException;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/ui/text/font/AndroidFontLoader;", "Landroidx/compose/ui/text/font/PlatformFontLoader;", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class AndroidFontLoader implements PlatformFontLoader {
    public final Context a;

    public AndroidFontLoader(Context context) {
        this.a = context.getApplicationContext();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // androidx.compose.ui.text.font.PlatformFontLoader
    public final Object a(Font font, Continuation continuation) {
        AndroidFontLoader$awaitLoad$1 androidFontLoader$awaitLoad$1;
        if (continuation instanceof AndroidFontLoader$awaitLoad$1) {
            androidFontLoader$awaitLoad$1 = (AndroidFontLoader$awaitLoad$1) continuation;
            int i = androidFontLoader$awaitLoad$1.m;
            if ((i & Integer.MIN_VALUE) != 0) {
                androidFontLoader$awaitLoad$1.m = i - Integer.MIN_VALUE;
            } else {
                androidFontLoader$awaitLoad$1 = new AndroidFontLoader$awaitLoad$1(this, (ContinuationImpl) continuation);
            }
        } else {
            androidFontLoader$awaitLoad$1 = new AndroidFontLoader$awaitLoad$1(this, (ContinuationImpl) continuation);
        }
        Object objQ = androidFontLoader$awaitLoad$1.k;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i2 = androidFontLoader$awaitLoad$1.m;
        if (i2 == 0) {
            ResultKt.b(objQ);
            if (font instanceof AndroidFont) {
                androidFontLoader$awaitLoad$1.m = 1;
                throw null;
            }
            if (!(font instanceof ResourceFont)) {
                y5.p(font, "Unknown font type: ");
                return null;
            }
            final ResourceFont resourceFont = (ResourceFont) font;
            androidFontLoader$awaitLoad$1.i = this;
            androidFontLoader$awaitLoad$1.j = resourceFont;
            androidFontLoader$awaitLoad$1.m = 2;
            final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(1, IntrinsicsKt.b(androidFontLoader$awaitLoad$1));
            cancellableContinuationImpl.r();
            int i3 = resourceFont.a;
            ResourcesCompat.FontCallback fontCallback = new ResourcesCompat.FontCallback() { // from class: androidx.compose.ui.text.font.AndroidFontLoader_androidKt$loadAsync$2$1
                @Override // androidx.core.content.res.ResourcesCompat.FontCallback
                public final void b(int i4) throws DispatchException {
                    cancellableContinuationImpl.b(new IllegalStateException("Unable to load font " + resourceFont + " (reason=" + i4 + ')'));
                }

                @Override // androidx.core.content.res.ResourcesCompat.FontCallback
                public final void c(android.graphics.Typeface typeface) {
                    cancellableContinuationImpl.resumeWith(typeface);
                }
            };
            ThreadLocal threadLocal = ResourcesCompat.a;
            Context context = this.a;
            if (context.isRestricted()) {
                fontCallback.a(-4);
            } else {
                ResourcesCompat.e(context, i3, new TypedValue(), 0, fontCallback, false, false);
            }
            objQ = cancellableContinuationImpl.q();
            if (objQ == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 == 1) {
                ResultKt.b(objQ);
                return objQ;
            }
            if (i2 != 2) {
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            font = androidFontLoader$awaitLoad$1.j;
            this = androidFontLoader$awaitLoad$1.i;
            ResultKt.b(objQ);
        }
        return PlatformTypefaces_androidKt.a((android.graphics.Typeface) objQ, ((ResourceFont) font).c, this.a);
    }

    public final Object b(Font font) {
        if (font instanceof AndroidFont) {
            throw null;
        }
        if (!(font instanceof ResourceFont)) {
            return null;
        }
        ResourceFont resourceFont = (ResourceFont) font;
        int i = resourceFont.a;
        Context context = this.a;
        android.graphics.Typeface typefaceD = ResourcesCompat.d(context, i);
        typefaceD.getClass();
        return PlatformTypefaces_androidKt.a(typefaceD, resourceFont.c, context);
    }
}
