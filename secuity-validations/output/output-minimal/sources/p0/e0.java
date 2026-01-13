package p0;

import android.graphics.Canvas;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class e0 {

    /* renamed from: a, reason: collision with root package name */
    private static final Canvas f4009a = new Canvas();

    public static final q0 a(Canvas canvas) {
        d0 d0Var = new d0();
        d0Var.p(canvas);
        return d0Var;
    }

    public static final Canvas c(q0 q0Var) {
        v3.n.c(q0Var, "null cannot be cast to non-null type androidx.compose.ui.graphics.AndroidCanvas");
        return ((d0) q0Var).o();
    }
}
