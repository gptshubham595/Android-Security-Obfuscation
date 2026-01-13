package q1;

import android.graphics.Typeface;
import q1.p;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
final class a0 implements y {
    private final Typeface c(String str, r rVar, int i5) {
        p.a aVar = p.f4304b;
        if (p.f(i5, aVar.b()) && v3.n.a(rVar, r.f4314n.c()) && (str == null || str.length() == 0)) {
            return Typeface.DEFAULT;
        }
        return Typeface.create(str == null ? Typeface.DEFAULT : Typeface.create(str, 0), rVar.f(), p.f(i5, aVar.a()));
    }

    @Override // q1.y
    public Typeface a(u uVar, r rVar, int i5) {
        return c(uVar.c(), rVar, i5);
    }

    @Override // q1.y
    public Typeface b(r rVar, int i5) {
        return c(null, rVar, i5);
    }
}
