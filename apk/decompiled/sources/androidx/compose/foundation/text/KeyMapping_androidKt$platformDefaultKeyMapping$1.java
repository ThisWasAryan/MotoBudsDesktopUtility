package androidx.compose.foundation.text;

import android.view.KeyEvent;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.ui.input.key.Key;
import androidx.compose.ui.input.key.KeyEvent_androidKt;
import androidx.compose.ui.input.key.Key_androidKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"androidx/compose/foundation/text/KeyMapping_androidKt$platformDefaultKeyMapping$1", "Landroidx/compose/foundation/text/KeyMapping;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
public final class KeyMapping_androidKt$platformDefaultKeyMapping$1 implements KeyMapping {
    /* JADX WARN: Code duplicated, block: B:100:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:108:0x01de  */
    /* JADX WARN: Code duplicated, block: B:111:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:114:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:18:0x0043  */
    /* JADX WARN: Code duplicated, block: B:50:0x00cb  */
    public final KeyCommand a(KeyEvent keyEvent) {
        KeyCommand keyCommand;
        boolean zIsShiftPressed = keyEvent.isShiftPressed();
        KeyCommand keyCommand2 = KeyCommand.V;
        KeyCommand keyCommand3 = KeyCommand.U;
        KeyCommand keyCommand4 = null;
        if (zIsShiftPressed && keyEvent.isAltPressed()) {
            long jA = Key_androidKt.a(keyEvent.getKeyCode());
            if (Key.a(jA, MappedKeys.i)) {
                keyCommand = keyCommand3;
            } else if (Key.a(jA, MappedKeys.j)) {
                keyCommand = keyCommand2;
            } else if (Key.a(jA, MappedKeys.k)) {
                keyCommand = KeyCommand.M;
            } else if (Key.a(jA, MappedKeys.l)) {
                keyCommand = KeyCommand.N;
            } else {
                keyCommand = null;
            }
        } else if (keyEvent.isAltPressed()) {
            long jA2 = Key_androidKt.a(keyEvent.getKeyCode());
            if (Key.a(jA2, MappedKeys.i)) {
                keyCommand = KeyCommand.o;
            } else if (Key.a(jA2, MappedKeys.j)) {
                keyCommand = KeyCommand.p;
            } else if (Key.a(jA2, MappedKeys.k)) {
                keyCommand = KeyCommand.u;
            } else if (Key.a(jA2, MappedKeys.l)) {
                keyCommand = KeyCommand.v;
            } else {
                keyCommand = null;
            }
        } else {
            keyCommand = null;
        }
        if (keyCommand != null) {
            return keyCommand;
        }
        KeyMappingKt$defaultKeyMapping$2$1 keyMappingKt$defaultKeyMapping$2$1 = KeyMappingKt.a;
        keyMappingKt$defaultKeyMapping$2$1.getClass();
        boolean zIsShiftPressed2 = keyEvent.isShiftPressed();
        KeyCommand keyCommand5 = KeyCommand.z;
        if (zIsShiftPressed2 && keyEvent.isCtrlPressed()) {
            long jA3 = Key_androidKt.a(keyEvent.getKeyCode());
            if (Key.a(jA3, MappedKeys.i)) {
                keyCommand2 = KeyCommand.O;
            } else if (Key.a(jA3, MappedKeys.j)) {
                keyCommand2 = KeyCommand.P;
            } else if (Key.a(jA3, MappedKeys.k)) {
                keyCommand2 = KeyCommand.R;
            } else if (Key.a(jA3, MappedKeys.l)) {
                keyCommand2 = KeyCommand.Q;
            } else {
                keyCommand2 = null;
            }
        } else if (keyEvent.isCtrlPressed()) {
            long jA4 = Key_androidKt.a(keyEvent.getKeyCode());
            if (Key.a(jA4, MappedKeys.i)) {
                keyCommand2 = KeyCommand.j;
            } else if (Key.a(jA4, MappedKeys.j)) {
                keyCommand2 = KeyCommand.i;
            } else if (Key.a(jA4, MappedKeys.k)) {
                keyCommand2 = KeyCommand.l;
            } else if (Key.a(jA4, MappedKeys.l)) {
                keyCommand2 = KeyCommand.k;
            } else if (Key.a(jA4, MappedKeys.c)) {
                keyCommand2 = keyCommand5;
            } else if (Key.a(jA4, MappedKeys.t)) {
                keyCommand2 = KeyCommand.C;
            } else if (Key.a(jA4, MappedKeys.s)) {
                keyCommand2 = KeyCommand.B;
            } else if (Key.a(jA4, MappedKeys.h)) {
                keyCommand2 = KeyCommand.W;
            } else {
                keyCommand2 = null;
            }
        } else if (keyEvent.isShiftPressed()) {
            long jA5 = Key_androidKt.a(keyEvent.getKeyCode());
            if (Key.a(jA5, MappedKeys.o)) {
                keyCommand2 = keyCommand3;
            } else if (!Key.a(jA5, MappedKeys.p)) {
                keyCommand2 = null;
            }
        } else if (keyEvent.isAltPressed()) {
            long jA6 = Key_androidKt.a(keyEvent.getKeyCode());
            if (Key.a(jA6, MappedKeys.s)) {
                keyCommand2 = KeyCommand.D;
            } else if (Key.a(jA6, MappedKeys.t)) {
                keyCommand2 = KeyCommand.E;
            } else {
                keyCommand2 = null;
            }
        } else {
            keyCommand2 = null;
        }
        if (keyCommand2 != null) {
            return keyCommand2;
        }
        Function1 function1 = keyMappingKt$defaultKeyMapping$2$1.a.a;
        boolean zBooleanValue = ((Boolean) function1.i(new androidx.compose.ui.input.key.KeyEvent(keyEvent))).booleanValue();
        KeyCommand keyCommand6 = KeyCommand.a0;
        if (zBooleanValue && keyEvent.isShiftPressed()) {
            long jA7 = Key_androidKt.a(keyEvent.getKeyCode());
            int i = MappedKeys.y;
            if (Key.a(jA7, MappedKeys.g)) {
                keyCommand4 = keyCommand6;
            }
        } else {
            boolean zBooleanValue2 = ((Boolean) function1.i(new androidx.compose.ui.input.key.KeyEvent(keyEvent))).booleanValue();
            KeyCommand keyCommand7 = KeyCommand.y;
            KeyCommand keyCommand8 = KeyCommand.w;
            KeyCommand keyCommand9 = KeyCommand.x;
            if (zBooleanValue2) {
                long jA8 = KeyEvent_androidKt.a(keyEvent);
                int i2 = MappedKeys.y;
                if (Key.a(jA8, MappedKeys.b) ? true : Key.a(jA8, MappedKeys.q)) {
                    keyCommand4 = keyCommand8;
                } else if (Key.a(jA8, MappedKeys.d)) {
                    keyCommand4 = keyCommand9;
                } else if (Key.a(jA8, MappedKeys.f)) {
                    keyCommand4 = keyCommand7;
                } else if (Key.a(jA8, MappedKeys.a)) {
                    keyCommand4 = KeyCommand.F;
                } else if (Key.a(jA8, MappedKeys.e)) {
                    keyCommand4 = keyCommand6;
                } else if (Key.a(jA8, MappedKeys.g)) {
                    keyCommand4 = KeyCommand.Z;
                }
            } else if (!keyEvent.isCtrlPressed()) {
                if (keyEvent.isShiftPressed()) {
                    long jA9 = Key_androidKt.a(keyEvent.getKeyCode());
                    int i3 = MappedKeys.y;
                    if (Key.a(jA9, MappedKeys.i)) {
                        keyCommand4 = KeyCommand.G;
                    } else if (Key.a(jA9, MappedKeys.j)) {
                        keyCommand4 = KeyCommand.H;
                    } else if (Key.a(jA9, MappedKeys.k)) {
                        keyCommand4 = KeyCommand.I;
                    } else if (Key.a(jA9, MappedKeys.l)) {
                        keyCommand4 = KeyCommand.J;
                    } else if (Key.a(jA9, MappedKeys.m)) {
                        keyCommand4 = KeyCommand.K;
                    } else if (Key.a(jA9, MappedKeys.n)) {
                        keyCommand4 = KeyCommand.L;
                    } else if (Key.a(jA9, MappedKeys.o)) {
                        keyCommand4 = KeyCommand.S;
                    } else if (Key.a(jA9, MappedKeys.p)) {
                        keyCommand4 = KeyCommand.T;
                    } else if (Key.a(jA9, MappedKeys.q)) {
                        keyCommand4 = keyCommand9;
                    }
                } else {
                    long jA10 = Key_androidKt.a(keyEvent.getKeyCode());
                    int i4 = MappedKeys.y;
                    if (Key.a(jA10, MappedKeys.i)) {
                        keyCommand4 = KeyCommand.g;
                    } else if (Key.a(jA10, MappedKeys.j)) {
                        keyCommand4 = KeyCommand.h;
                    } else if (Key.a(jA10, MappedKeys.k)) {
                        keyCommand4 = KeyCommand.q;
                    } else if (Key.a(jA10, MappedKeys.l)) {
                        keyCommand4 = KeyCommand.r;
                    } else if (Key.a(jA10, MappedKeys.m)) {
                        keyCommand4 = KeyCommand.s;
                    } else if (Key.a(jA10, MappedKeys.n)) {
                        keyCommand4 = KeyCommand.t;
                    } else if (Key.a(jA10, MappedKeys.o)) {
                        keyCommand4 = KeyCommand.m;
                    } else if (Key.a(jA10, MappedKeys.p)) {
                        keyCommand4 = KeyCommand.n;
                    } else if (Key.a(jA10, MappedKeys.r)) {
                        keyCommand4 = KeyCommand.X;
                    } else if (Key.a(jA10, MappedKeys.s)) {
                        keyCommand4 = keyCommand5;
                    } else if (Key.a(jA10, MappedKeys.t)) {
                        keyCommand4 = KeyCommand.A;
                    } else if (Key.a(jA10, MappedKeys.u)) {
                        keyCommand4 = keyCommand9;
                    } else if (Key.a(jA10, MappedKeys.v)) {
                        keyCommand4 = keyCommand7;
                    } else if (Key.a(jA10, MappedKeys.w)) {
                        keyCommand4 = keyCommand8;
                    } else if (Key.a(jA10, MappedKeys.x)) {
                        keyCommand4 = KeyCommand.Y;
                    }
                }
            }
        }
        return keyCommand4;
    }
}
