package q1;

import android.graphics.Typeface;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
final class b0 implements y {
    private final Typeface c(String str, r rVar, int i5) {
        if (p.f(i5, p.f4304b.b()) && v3.n.a(rVar, r.f4314n.c()) && (str == null || str.length() == 0)) {
            return Typeface.DEFAULT;
        }
        int iC = d.c(rVar, i5);
        return (str == null || str.length() == 0) ? Typeface.defaultFromStyle(iC) : Typeface.create(str, iC);
    }

    private final Typeface d(String str, r rVar, int i5) {
        if (str.length() == 0) {
            return null;
        }
        Typeface typefaceC = c(str, rVar, i5);
        if (v3.n.a(typefaceC, Typeface.create(Typeface.DEFAULT, d.c(rVar, i5))) || v3.n.a(typefaceC, c(null, rVar, i5))) {
            return null;
        }
        return typefaceC;
    }

    @Override // q1.y
    public Typeface a(u uVar, r rVar, int i5) {
        Typeface typefaceD = d(c0.b(uVar.c(), rVar), rVar, i5);
        return typefaceD == null ? c(uVar.c(), rVar, i5) : typefaceD;
    }

    @Override // q1.y
    public Typeface b(r rVar, int i5) {
        return c(null, rVar, i5);
    }
}
