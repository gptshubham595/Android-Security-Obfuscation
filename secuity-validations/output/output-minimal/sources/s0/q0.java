package s0;

import android.graphics.Outline;
import p0.m1;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class q0 {

    /* renamed from: a, reason: collision with root package name */
    public static final q0 f4863a = new q0();

    private q0() {
    }

    public final void a(Outline outline, m1 m1Var) {
        if (!(m1Var instanceof p0.l0)) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        outline.setPath(((p0.l0) m1Var).i());
    }
}
