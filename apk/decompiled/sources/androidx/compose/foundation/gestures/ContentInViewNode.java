package androidx.compose.foundation.gestures;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.foundation.relocation.BringIntoViewResponder;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.node.LayoutAwareModifierNode;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.IntSizeKt;
import defpackage.j;
import defpackage.l;
import defpackage.y5;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.text.CharsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineName;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.DispatchException;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u0001\u0004¨\u0006\u0005"}, d2 = {"Landroidx/compose/foundation/gestures/ContentInViewNode;", "Landroidx/compose/ui/Modifier$Node;", "Landroidx/compose/foundation/relocation/BringIntoViewResponder;", "Landroidx/compose/ui/node/LayoutAwareModifierNode;", "Request", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class ContentInViewNode extends Modifier.Node implements BringIntoViewResponder, LayoutAwareModifierNode {
    public boolean A;
    public boolean C;
    public final UpdatableAnimationState D;
    public Orientation s;
    public ScrollableState t;
    public boolean u;
    public BringIntoViewSpec v;
    public LayoutCoordinates x;
    public LayoutCoordinates y;
    public Rect z;
    public final BringIntoViewRequestPriorityQueue w = new BringIntoViewRequestPriorityQueue();
    public long B = 0;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @StabilityInferred
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/foundation/gestures/ContentInViewNode$Request;", "", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    @SourceDebugExtension
    public static final class Request {
        public final Function0 a;
        public final CancellableContinuationImpl b;

        public Request(Function0 function0, CancellableContinuationImpl cancellableContinuationImpl) {
            this.a = function0;
            this.b = cancellableContinuationImpl;
        }

        public final String toString() {
            CancellableContinuationImpl cancellableContinuationImpl = this.b;
            CoroutineName coroutineName = (CoroutineName) cancellableContinuationImpl.j.F(CoroutineName.h);
            String str = coroutineName != null ? coroutineName.g : null;
            StringBuilder sb = new StringBuilder("Request@");
            int iHashCode = hashCode();
            CharsKt.b(16);
            String string = Integer.toString(iHashCode, 16);
            string.getClass();
            sb.append(string);
            sb.append(str != null ? l.k("[", str, "](") : "(");
            sb.append("currentBounds()=");
            sb.append(this.a.invoke());
            sb.append(", continuation=");
            sb.append(cancellableContinuationImpl);
            sb.append(')');
            return sb.toString();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    public /* synthetic */ class WhenMappings {
        static {
            int[] iArr = new int[Orientation.values().length];
            try {
                iArr[0] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[1] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public ContentInViewNode(Orientation orientation, ScrollableState scrollableState, boolean z, BringIntoViewSpec bringIntoViewSpec) {
        this.s = orientation;
        this.t = scrollableState;
        this.u = z;
        this.v = bringIntoViewSpec;
        this.D = new UpdatableAnimationState(this.v.getB());
    }

    public static final float N1(ContentInViewNode contentInViewNode) {
        Rect rect;
        int iCompare;
        if (!IntSize.a(contentInViewNode.B, 0L)) {
            MutableVector mutableVector = contentInViewNode.w.a;
            int i = mutableVector.h;
            if (i > 0) {
                int i2 = i - 1;
                Object[] objArr = mutableVector.f;
                rect = null;
                do {
                    Rect rect2 = (Rect) ((Request) objArr[i2]).a.invoke();
                    if (rect2 != null) {
                        long jE = rect2.e();
                        long jC = IntSizeKt.c(contentInViewNode.B);
                        int iOrdinal = contentInViewNode.s.ordinal();
                        if (iOrdinal == 0) {
                            iCompare = Float.compare(Size.b(jE), Size.b(jC));
                        } else {
                            if (iOrdinal != 1) {
                                y5.d();
                                return 0.0f;
                            }
                            iCompare = Float.compare(Size.d(jE), Size.d(jC));
                        }
                        if (iCompare > 0) {
                            if (rect != null) {
                                break;
                            }
                            rect = rect2;
                            break;
                        }
                        rect = rect2;
                        i2--;
                    } else {
                        i2--;
                    }
                } while (i2 >= 0);
            } else {
                rect = null;
            }
            if (rect == null) {
                Rect rectO1 = contentInViewNode.A ? contentInViewNode.O1() : null;
                if (rectO1 != null) {
                    rect = rectO1;
                }
            }
            long jC2 = IntSizeKt.c(contentInViewNode.B);
            int iOrdinal2 = contentInViewNode.s.ordinal();
            if (iOrdinal2 == 0) {
                BringIntoViewSpec bringIntoViewSpec = contentInViewNode.v;
                float f = rect.b;
                return bringIntoViewSpec.a(f, rect.d - f, Size.b(jC2));
            }
            if (iOrdinal2 != 1) {
                y5.d();
                return 0.0f;
            }
            BringIntoViewSpec bringIntoViewSpec2 = contentInViewNode.v;
            float f2 = rect.a;
            return bringIntoViewSpec2.a(f2, rect.c - f2, Size.d(jC2));
        }
        return 0.0f;
    }

    @Override // androidx.compose.foundation.relocation.BringIntoViewResponder
    public final Object H0(Function0 function0, Continuation continuation) throws DispatchException {
        Rect rect = (Rect) function0.invoke();
        Unit unit = Unit.a;
        if (rect != null && !P1(this.B, rect)) {
            CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(1, IntrinsicsKt.b(continuation));
            cancellableContinuationImpl.r();
            final Request request = new Request(function0, cancellableContinuationImpl);
            final BringIntoViewRequestPriorityQueue bringIntoViewRequestPriorityQueue = this.w;
            MutableVector mutableVector = bringIntoViewRequestPriorityQueue.a;
            Rect rect2 = (Rect) function0.invoke();
            if (rect2 == null) {
                cancellableContinuationImpl.resumeWith(unit);
            } else {
                cancellableContinuationImpl.t(new Function1<Throwable, Unit>() { // from class: androidx.compose.foundation.gestures.BringIntoViewRequestPriorityQueue$enqueue$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Object i(Object obj) {
                        bringIntoViewRequestPriorityQueue.a.o(request);
                        return Unit.a;
                    }
                });
                int i = new IntRange(0, mutableVector.h - 1, 1).g;
                if (i < 0) {
                    mutableVector.b(0, request);
                    break;
                }
                while (true) {
                    Rect rect3 = (Rect) ((Request) mutableVector.f[i]).a.invoke();
                    if (rect3 != null) {
                        Rect rectH = rect2.h(rect3);
                        if (!rectH.equals(rect2)) {
                            if (!rectH.equals(rect3)) {
                                CancellationException cancellationException = new CancellationException("bringIntoView call interrupted by a newer, non-overlapping call");
                                int i2 = mutableVector.h - 1;
                                if (i2 <= i) {
                                    while (true) {
                                        ((Request) mutableVector.f[i]).b.b(cancellationException);
                                        if (i2 == i) {
                                            break;
                                        }
                                        i2++;
                                    }
                                }
                            }
                        } else {
                            mutableVector.b(i + 1, request);
                            break;
                        }
                    }
                    if (i == 0) {
                        mutableVector.b(0, request);
                        break;
                    }
                    i--;
                }
                if (!this.C) {
                    Q1();
                }
            }
            Object objQ = cancellableContinuationImpl.q();
            if (objQ == CoroutineSingletons.f) {
                return objQ;
            }
        }
        return unit;
    }

    public final Rect O1() {
        LayoutCoordinates layoutCoordinates;
        LayoutCoordinates layoutCoordinates2 = this.x;
        if (layoutCoordinates2 != null) {
            if (!layoutCoordinates2.p()) {
                layoutCoordinates2 = null;
            }
            if (layoutCoordinates2 != null && (layoutCoordinates = this.y) != null) {
                if (!layoutCoordinates.p()) {
                    layoutCoordinates = null;
                }
                if (layoutCoordinates != null) {
                    return layoutCoordinates2.r(layoutCoordinates, false);
                }
            }
        }
        return null;
    }

    public final boolean P1(long j, Rect rect) {
        long jR1 = R1(j, rect);
        return Math.abs(Offset.d(jR1)) <= 0.5f && Math.abs(Offset.e(jR1)) <= 0.5f;
    }

    public final void Q1() {
        if (this.C) {
            j.m("launchAnimation called when previous animation was running");
        } else {
            BuildersKt.c(B1(), null, CoroutineStart.i, new ContentInViewNode$launchAnimation$2(this, null), 1);
        }
    }

    public final long R1(long j, Rect rect) {
        long jC = IntSizeKt.c(j);
        int iOrdinal = this.s.ordinal();
        if (iOrdinal == 0) {
            BringIntoViewSpec bringIntoViewSpec = this.v;
            float f = rect.b;
            return OffsetKt.a(0.0f, bringIntoViewSpec.a(f, rect.d - f, Size.b(jC)));
        }
        if (iOrdinal != 1) {
            y5.d();
            return 0L;
        }
        BringIntoViewSpec bringIntoViewSpec2 = this.v;
        float f2 = rect.a;
        return OffsetKt.a(bringIntoViewSpec2.a(f2, rect.c - f2, Size.d(jC)), 0.0f);
    }

    @Override // androidx.compose.ui.node.LayoutAwareModifierNode
    public final void c(long j) {
        int iB;
        Rect rectO1;
        long j2 = this.B;
        this.B = j;
        int iOrdinal = this.s.ordinal();
        if (iOrdinal == 0) {
            iB = Intrinsics.b((int) (j & 4294967295L), (int) (4294967295L & j2));
        } else {
            if (iOrdinal != 1) {
                y5.d();
                return;
            }
            iB = Intrinsics.b((int) (j >> 32), (int) (j2 >> 32));
        }
        if (iB < 0 && (rectO1 = O1()) != null) {
            Rect rect = this.z;
            if (rect == null) {
                rect = rectO1;
            }
            if (!this.C && !this.A && P1(j2, rect) && !P1(j, rectO1)) {
                this.A = true;
                Q1();
            }
            this.z = rectO1;
        }
    }

    @Override // androidx.compose.ui.node.LayoutAwareModifierNode
    public final void g(LayoutCoordinates layoutCoordinates) {
        this.x = layoutCoordinates;
    }

    @Override // androidx.compose.foundation.relocation.BringIntoViewResponder
    public final Rect p0(Rect rect) {
        if (IntSize.a(this.B, 0L)) {
            j.m("Expected BringIntoViewRequester to not be used before parents are placed.");
            return null;
        }
        long jR1 = R1(this.B, rect);
        return rect.k(OffsetKt.a(-Offset.d(jR1), -Offset.e(jR1)));
    }
}
