package androidx.compose.ui.input.pointer;

import android.os.SystemClock;
import android.view.MotionEvent;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.layout.LayoutCoordinates;
import defpackage.j;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"androidx/compose/ui/input/pointer/PointerInteropFilter$pointerInputFilter$1", "Landroidx/compose/ui/input/pointer/PointerInputFilter;", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class PointerInteropFilter$pointerInputFilter$1 extends PointerInputFilter {
    public PointerInteropFilter.DispatchToViewState b = PointerInteropFilter.DispatchToViewState.f;
    public final /* synthetic */ PointerInteropFilter c;

    public PointerInteropFilter$pointerInputFilter$1(PointerInteropFilter pointerInteropFilter) {
        this.c = pointerInteropFilter;
    }

    public final void a(PointerEvent pointerEvent) {
        List list = pointerEvent.a;
        int size = list.size();
        int i = 0;
        while (true) {
            PointerInteropFilter.DispatchToViewState dispatchToViewState = PointerInteropFilter.DispatchToViewState.g;
            final PointerInteropFilter pointerInteropFilter = this.c;
            if (i >= size) {
                LayoutCoordinates layoutCoordinates = this.a;
                if (layoutCoordinates == null) {
                    j.m("layoutCoordinates not set");
                    return;
                }
                PointerInteropUtils_androidKt.a(pointerEvent, layoutCoordinates.L(Offset.b), new Function1<MotionEvent, Unit>() { // from class: androidx.compose.ui.input.pointer.PointerInteropFilter$pointerInputFilter$1$dispatchToView$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Object i(Object obj) {
                        MotionEvent motionEvent = (MotionEvent) obj;
                        int actionMasked = motionEvent.getActionMasked();
                        PointerInteropFilter pointerInteropFilter2 = pointerInteropFilter;
                        if (actionMasked == 0) {
                            Function1 function1 = pointerInteropFilter2.f;
                            if (function1 == null) {
                                Intrinsics.f("onTouchEvent");
                                throw null;
                            }
                            this.g.b = ((Boolean) ((PointerInteropFilter_androidKt$pointerInteropFilter$3) function1).i(motionEvent)).booleanValue() ? PointerInteropFilter.DispatchToViewState.g : PointerInteropFilter.DispatchToViewState.h;
                        } else {
                            Function1 function2 = pointerInteropFilter2.f;
                            if (function2 == null) {
                                Intrinsics.f("onTouchEvent");
                                throw null;
                            }
                            ((PointerInteropFilter_androidKt$pointerInteropFilter$3) function2).i(motionEvent);
                        }
                        return Unit.a;
                    }
                }, false);
                if (this.b == dispatchToViewState) {
                    int size2 = list.size();
                    for (int i2 = 0; i2 < size2; i2++) {
                        ((PointerInputChange) list.get(i2)).a();
                    }
                    InternalPointerEvent internalPointerEvent = pointerEvent.b;
                    if (internalPointerEvent == null) {
                        return;
                    }
                    internalPointerEvent.c = !pointerInteropFilter.h;
                    return;
                }
                return;
            }
            if (((PointerInputChange) list.get(i)).b()) {
                if (this.b == dispatchToViewState) {
                    LayoutCoordinates layoutCoordinates2 = this.a;
                    if (layoutCoordinates2 == null) {
                        j.m("layoutCoordinates not set");
                        return;
                    }
                    PointerInteropUtils_androidKt.a(pointerEvent, layoutCoordinates2.L(Offset.b), new Function1<MotionEvent, Unit>() { // from class: androidx.compose.ui.input.pointer.PointerInteropFilter$pointerInputFilter$1$dispatchToView$2
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public final Object i(Object obj) {
                            MotionEvent motionEvent = (MotionEvent) obj;
                            Function1 function1 = pointerInteropFilter.f;
                            if (function1 != null) {
                                ((PointerInteropFilter_androidKt$pointerInteropFilter$3) function1).i(motionEvent);
                                return Unit.a;
                            }
                            Intrinsics.f("onTouchEvent");
                            throw null;
                        }
                    }, true);
                }
                this.b = PointerInteropFilter.DispatchToViewState.h;
                return;
            }
            i++;
        }
    }

    public final void b() {
        if (this.b == PointerInteropFilter.DispatchToViewState.g) {
            long jUptimeMillis = SystemClock.uptimeMillis();
            final PointerInteropFilter pointerInteropFilter = this.c;
            Function1<MotionEvent, Unit> function1 = new Function1<MotionEvent, Unit>() { // from class: androidx.compose.ui.input.pointer.PointerInteropFilter$pointerInputFilter$1$onCancel$1
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object i(Object obj) {
                    MotionEvent motionEvent = (MotionEvent) obj;
                    Function1 function2 = pointerInteropFilter.f;
                    if (function2 != null) {
                        ((PointerInteropFilter_androidKt$pointerInteropFilter$3) function2).i(motionEvent);
                        return Unit.a;
                    }
                    Intrinsics.f("onTouchEvent");
                    throw null;
                }
            };
            MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
            motionEventObtain.setSource(0);
            function1.i(motionEventObtain);
            motionEventObtain.recycle();
            this.b = PointerInteropFilter.DispatchToViewState.f;
            pointerInteropFilter.h = false;
        }
    }

    public final void c(PointerEvent pointerEvent, PointerEventPass pointerEventPass) {
        boolean z;
        List list = pointerEvent.a;
        PointerInteropFilter pointerInteropFilter = this.c;
        if (pointerInteropFilter.h) {
            z = true;
            break;
        }
        int size = list.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                z = false;
                break;
            }
            PointerInputChange pointerInputChange = (PointerInputChange) list.get(i);
            if (PointerEventKt.a(pointerInputChange) || PointerEventKt.c(pointerInputChange)) {
                z = true;
                break;
            }
            i++;
        }
        PointerInteropFilter.DispatchToViewState dispatchToViewState = this.b;
        PointerInteropFilter.DispatchToViewState dispatchToViewState2 = PointerInteropFilter.DispatchToViewState.h;
        PointerEventPass pointerEventPass2 = PointerEventPass.h;
        if (dispatchToViewState != dispatchToViewState2) {
            if (pointerEventPass == PointerEventPass.f && z) {
                a(pointerEvent);
            }
            if (pointerEventPass == pointerEventPass2 && !z) {
                a(pointerEvent);
            }
        }
        if (pointerEventPass == pointerEventPass2) {
            int size2 = list.size();
            for (int i2 = 0; i2 < size2; i2++) {
                if (!PointerEventKt.c((PointerInputChange) list.get(i2))) {
                    return;
                }
            }
            this.b = PointerInteropFilter.DispatchToViewState.f;
            pointerInteropFilter.h = false;
        }
    }
}
