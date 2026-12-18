package androidx.compose.foundation;

import android.view.KeyEvent;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.interaction.PressInteraction;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.key.Key;
import androidx.compose.ui.input.key.KeyEvent_androidKt;
import androidx.compose.ui.input.key.KeyInputModifierNode;
import androidx.compose.ui.input.key.Key_androidKt;
import androidx.compose.ui.input.pointer.PointerEvent;
import androidx.compose.ui.input.pointer.PointerEventPass;
import androidx.compose.ui.node.DelegatingNode;
import androidx.compose.ui.node.PointerInputModifierNode;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b2\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u0001\u0004\u0082\u0001\u0002\u0005\u0006¨\u0006\u0007"}, d2 = {"Landroidx/compose/foundation/AbstractClickableNode;", "Landroidx/compose/ui/node/DelegatingNode;", "Landroidx/compose/ui/node/PointerInputModifierNode;", "Landroidx/compose/ui/input/key/KeyInputModifierNode;", "InteractionData", "Landroidx/compose/foundation/ClickableNode;", "Landroidx/compose/foundation/CombinedClickableNodeImpl;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
abstract class AbstractClickableNode extends DelegatingNode implements PointerInputModifierNode, KeyInputModifierNode {
    public MutableInteractionSource u;
    public boolean v;
    public Function0 w;
    public final InteractionData x = new InteractionData();

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @StabilityInferred
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/foundation/AbstractClickableNode$InteractionData;", "", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    public static final class InteractionData {
        public PressInteraction.Press b;
        public final LinkedHashMap a = new LinkedHashMap();
        public long c = Offset.b;
    }

    public AbstractClickableNode(MutableInteractionSource mutableInteractionSource, boolean z, Function0 function0) {
        this.u = mutableInteractionSource;
        this.v = z;
        this.w = function0;
    }

    @Override // androidx.compose.ui.input.key.KeyInputModifierNode
    public final boolean A(KeyEvent keyEvent) {
        return false;
    }

    @Override // androidx.compose.ui.Modifier.Node
    public final void H1() {
        O1();
    }

    public final void O1() {
        InteractionData interactionData = this.x;
        PressInteraction.Press press = interactionData.b;
        LinkedHashMap linkedHashMap = interactionData.a;
        if (press != null) {
            this.u.b(new PressInteraction.Cancel(press));
        }
        Iterator it = linkedHashMap.values().iterator();
        while (it.hasNext()) {
            this.u.b(new PressInteraction.Cancel((PressInteraction.Press) it.next()));
        }
        interactionData.b = null;
        linkedHashMap.clear();
    }

    public abstract AbstractClickablePointerInputNode P1();

    public final void Q1(MutableInteractionSource mutableInteractionSource, boolean z, Function0 function0) {
        if (!Intrinsics.a(this.u, mutableInteractionSource)) {
            O1();
            this.u = mutableInteractionSource;
        }
        if (this.v != z) {
            if (!z) {
                O1();
            }
            this.v = z;
        }
        this.w = function0;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0067  */
    /* JADX WARN: Code duplicated, block: B:17:0x006b  */
    /* JADX WARN: Code duplicated, block: B:19:0x0073  */
    /* JADX WARN: Code duplicated, block: B:26:0x009b  */
    @Override // androidx.compose.ui.input.key.KeyInputModifierNode
    public final boolean e0(KeyEvent keyEvent) {
        int iA;
        PressInteraction.Press press;
        int iA2;
        boolean z = this.v;
        InteractionData interactionData = this.x;
        if (z) {
            int i = Clickable_androidKt.b;
            if (KeyEvent_androidKt.b(keyEvent) == 2 && ((iA2 = (int) (Key_androidKt.a(keyEvent.getKeyCode()) >> 32)) == 23 || iA2 == 66 || iA2 == 160)) {
                if (!interactionData.a.containsKey(new Key(Key_androidKt.a(keyEvent.getKeyCode())))) {
                    PressInteraction.Press press2 = new PressInteraction.Press(interactionData.c);
                    interactionData.a.put(new Key(Key_androidKt.a(keyEvent.getKeyCode())), press2);
                    BuildersKt.c(B1(), null, null, new AbstractClickableNode$onKeyEvent$1(this, press2, null), 3);
                    return true;
                }
            } else if (this.v) {
                int i2 = Clickable_androidKt.b;
                if (KeyEvent_androidKt.b(keyEvent) == 1) {
                    iA = (int) (Key_androidKt.a(keyEvent.getKeyCode()) >> 32);
                    if (iA == 23 && iA != 66 && iA != 160) {
                        return false;
                    }
                    press = (PressInteraction.Press) interactionData.a.remove(new Key(Key_androidKt.a(keyEvent.getKeyCode())));
                    if (press != null) {
                        BuildersKt.c(B1(), null, null, new AbstractClickableNode$onKeyEvent$2$1(this, press, null), 3);
                    }
                    this.w.invoke();
                    return true;
                }
            }
        } else if (this.v) {
            int i3 = Clickable_androidKt.b;
            if (KeyEvent_androidKt.b(keyEvent) == 1) {
                iA = (int) (Key_androidKt.a(keyEvent.getKeyCode()) >> 32);
                if (iA == 23) {
                }
                press = (PressInteraction.Press) interactionData.a.remove(new Key(Key_androidKt.a(keyEvent.getKeyCode())));
                if (press != null) {
                    BuildersKt.c(B1(), null, null, new AbstractClickableNode$onKeyEvent$2$1(this, press, null), 3);
                }
                this.w.invoke();
                return true;
            }
        }
        return false;
    }

    @Override // androidx.compose.ui.node.PointerInputModifierNode
    public final void k0(PointerEvent pointerEvent, PointerEventPass pointerEventPass, long j) {
        P1().k0(pointerEvent, pointerEventPass, j);
    }

    @Override // androidx.compose.ui.node.PointerInputModifierNode
    public final void n0() {
        P1().n0();
    }
}
