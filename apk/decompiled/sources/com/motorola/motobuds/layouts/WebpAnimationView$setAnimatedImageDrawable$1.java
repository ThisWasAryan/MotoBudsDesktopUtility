package com.motorola.motobuds.layouts;

import android.content.res.Resources;
import android.graphics.ImageDecoder;
import android.graphics.drawable.AnimatedImageDrawable;
import android.graphics.drawable.Drawable;
import android.util.Log;
import androidx.compose.foundation.layout.WindowInsetsSides;
import com.motorola.motobuds.R;
import defpackage.j;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;
import kotlinx.coroutines.internal.MainDispatcherLoader;
import kotlinx.coroutines.scheduling.DefaultScheduler;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "com.motorola.motobuds.layouts.WebpAnimationView$setAnimatedImageDrawable$1", f = "WebpAnimationView.kt", l = {71}, m = "invokeSuspend", v = 2)
final class WebpAnimationView$setAnimatedImageDrawable$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int j;
    public final /* synthetic */ Resources k;
    public final /* synthetic */ WebpAnimationView l;

    /* JADX INFO: renamed from: com.motorola.motobuds.layouts.WebpAnimationView$setAnimatedImageDrawable$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    @DebugMetadata(c = "com.motorola.motobuds.layouts.WebpAnimationView$setAnimatedImageDrawable$1$1", f = "WebpAnimationView.kt", l = {}, m = "invokeSuspend", v = 2)
    final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ WebpAnimationView j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(WebpAnimationView webpAnimationView, Continuation continuation) {
            super(2, continuation);
            this.j = webpAnimationView;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.j, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            AnonymousClass1 anonymousClass1 = (AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2);
            Unit unit = Unit.a;
            anonymousClass1.invokeSuspend(unit);
            return unit;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            AnimatedImageDrawable animatedImageDrawable;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
            ResultKt.b(obj);
            WebpAnimationView webpAnimationView = this.j;
            webpAnimationView.setImageDrawable(webpAnimationView.i);
            if (webpAnimationView.j && (animatedImageDrawable = webpAnimationView.i) != null) {
                animatedImageDrawable.start();
            }
            return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WebpAnimationView$setAnimatedImageDrawable$1(Resources resources, WebpAnimationView webpAnimationView, Continuation continuation) {
        super(2, continuation);
        this.k = resources;
        this.l = webpAnimationView;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new WebpAnimationView$setAnimatedImageDrawable$1(this.k, this.l, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((WebpAnimationView$setAnimatedImageDrawable$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i = this.j;
        try {
            if (i == 0) {
                ResultKt.b(obj);
                ImageDecoder.Source sourceCreateSource = ImageDecoder.createSource(this.k, R.raw.successful);
                sourceCreateSource.getClass();
                Drawable drawableDecodeDrawable = ImageDecoder.decodeDrawable(sourceCreateSource);
                drawableDecodeDrawable.getClass();
                if (drawableDecodeDrawable instanceof AnimatedImageDrawable) {
                    WebpAnimationView webpAnimationView = this.l;
                    webpAnimationView.i = (AnimatedImageDrawable) drawableDecodeDrawable;
                    DefaultScheduler defaultScheduler = Dispatchers.a;
                    MainCoroutineDispatcher mainCoroutineDispatcher = MainDispatcherLoader.a;
                    AnonymousClass1 anonymousClass1 = new AnonymousClass1(webpAnimationView, null);
                    this.j = 1;
                    if (BuildersKt.f(mainCoroutineDispatcher, anonymousClass1, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                }
            } else {
                if (i != 1) {
                    j.m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.b(obj);
            }
        } catch (IOException e) {
            String message = e.getMessage();
            if (message == null) {
                message = "Error decoding image";
            }
            Log.e("WebpAnimationView", message);
        }
        return Unit.a;
    }
}
