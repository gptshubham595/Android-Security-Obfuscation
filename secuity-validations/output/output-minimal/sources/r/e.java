package r;

import p0.x0;
import v.k4;
import v.l;
import v.t4;
import v.v;
import y1.h;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class e {

    /* renamed from: a, reason: collision with root package name */
    private static final k.f f4354a = new k.f(15, 0, k.d.b(), 2, null);

    public static final l.e a(boolean z4, float f5, long j5, l lVar, int i5, int i6) {
        boolean z5 = true;
        if ((i6 & 1) != 0) {
            z4 = true;
        }
        if ((i6 & 2) != 0) {
            f5 = h.f6123n.a();
        }
        if ((i6 & 4) != 0) {
            j5 = x0.f4075b.e();
        }
        if (v.L()) {
            v.U(1635163520, i5, -1, "androidx.compose.material.ripple.rememberRipple (Ripple.kt:146)");
        }
        t4 t4VarH = k4.h(x0.f(j5), lVar, (i5 >> 6) & 14);
        boolean z6 = (((i5 & 14) ^ 6) > 4 && lVar.c(z4)) || (i5 & 6) == 4;
        if ((((i5 & 112) ^ 48) <= 32 || !lVar.k(f5)) && (i5 & 48) != 32) {
            z5 = false;
        }
        boolean z7 = z6 | z5;
        Object objJ = lVar.j();
        if (z7 || objJ == l.f5366a.a()) {
            objJ = new b(z4, f5, t4VarH, null);
            lVar.A(objJ);
        }
        b bVar = (b) objJ;
        if (v.L()) {
            v.T();
        }
        return bVar;
    }
}
