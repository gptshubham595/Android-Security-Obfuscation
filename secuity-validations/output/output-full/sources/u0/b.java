package u0;

import android.view.KeyEvent;
import p3.g;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final KeyEvent f3071a;

    public final boolean equals(Object obj) {
        if (obj instanceof b) {
            return g.a(this.f3071a, ((b) obj).f3071a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f3071a.hashCode();
    }

    public final String toString() {
        return "KeyEvent(nativeKeyEvent=" + this.f3071a + ')';
    }
}
