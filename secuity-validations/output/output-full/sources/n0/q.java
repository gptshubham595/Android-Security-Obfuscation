package n0;

import android.graphics.RectF;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class q extends t {

    /* renamed from: a, reason: collision with root package name */
    public final g f2275a;

    public q(g gVar) {
        this.f2275a = gVar;
    }

    @Override // n0.t
    public final m0.c a() {
        g gVar = this.f2275a;
        if (gVar.f2263b == null) {
            gVar.f2263b = new RectF();
        }
        RectF rectF = gVar.f2263b;
        p3.g.b(rectF);
        gVar.f2262a.computeBounds(rectF, true);
        return new m0.c(rectF.left, rectF.top, rectF.right, rectF.bottom);
    }
}
