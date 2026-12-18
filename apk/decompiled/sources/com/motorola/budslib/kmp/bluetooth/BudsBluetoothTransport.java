package com.motorola.budslib.kmp.bluetooth;

import androidx.compose.foundation.layout.WindowInsetsSides;
import com.motorola.budslib.kmp.proxy.BudsProxy;
import com.motorola.dfulib.sdk.AndroidDfuTransport;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004À\u0006\u0003"}, d2 = {"Lcom/motorola/budslib/kmp/bluetooth/BudsBluetoothTransport;", "", "State", "Listener", "twslib-kmp_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public interface BudsBluetoothTransport {

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class DefaultImpls {
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002À\u0006\u0003"}, d2 = {"Lcom/motorola/budslib/kmp/bluetooth/BudsBluetoothTransport$Listener;", "", "twslib-kmp_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public interface Listener {
        void a();

        void b(String str, byte[] bArr);

        void c(State state, int i);

        void d(int i, String str);
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/budslib/kmp/bluetooth/BudsBluetoothTransport$State;", "", "twslib-kmp_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class State {
        public static final State f;
        public static final State g;
        public static final State h;
        public static final State i;
        public static final /* synthetic */ State[] j;
        public static final /* synthetic */ EnumEntries k;

        static {
            State state = new State("DISCONNECTED", 0);
            f = state;
            State state2 = new State("CONNECTING", 1);
            g = state2;
            State state3 = new State("CONNECTED", 2);
            h = state3;
            State state4 = new State("DISCONNECTING", 3);
            i = state4;
            State[] stateArr = {state, state2, state3, state4};
            j = stateArr;
            k = EnumEntriesKt.a(stateArr);
        }

        public static State valueOf(String str) {
            return (State) Enum.valueOf(State.class, str);
        }

        public static State[] values() {
            return (State[]) j.clone();
        }
    }

    void a();

    int b(String str);

    int c(byte[] bArr, String str, Boolean bool);

    void d(AndroidDfuTransport androidDfuTransport);

    default boolean e() {
        return false;
    }

    State f();

    void g(BudsProxy budsProxy);

    boolean h();
}
