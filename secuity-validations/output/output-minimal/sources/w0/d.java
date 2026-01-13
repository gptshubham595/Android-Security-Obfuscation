package w0;

import android.view.KeyEvent;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class d {
    public static final long a(KeyEvent keyEvent) {
        return f.a(keyEvent.getKeyCode());
    }

    public static final int b(KeyEvent keyEvent) {
        int action = keyEvent.getAction();
        return action != 0 ? action != 1 ? c.f5840a.c() : c.f5840a.b() : c.f5840a.a();
    }

    public static final boolean c(KeyEvent keyEvent) {
        return keyEvent.isShiftPressed();
    }
}
