package p0;

import android.graphics.Rect;
import android.graphics.RectF;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class q1 {
    public static final Rect a(o0.g gVar) {
        return new Rect((int) gVar.e(), (int) gVar.h(), (int) gVar.f(), (int) gVar.c());
    }

    public static final Rect b(y1.o oVar) {
        return new Rect(oVar.f(), oVar.h(), oVar.g(), oVar.d());
    }

    public static final RectF c(o0.g gVar) {
        return new RectF(gVar.e(), gVar.h(), gVar.f(), gVar.c());
    }

    public static final y1.o d(Rect rect) {
        return new y1.o(rect.left, rect.top, rect.right, rect.bottom);
    }

    public static final o0.g e(Rect rect) {
        return new o0.g(rect.left, rect.top, rect.right, rect.bottom);
    }
}
