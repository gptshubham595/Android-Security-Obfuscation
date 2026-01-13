package n2;

import android.graphics.RectF;
import java.util.ArrayList;
import java.util.List;
import n2.g;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
class c implements g.c {

    /* renamed from: a, reason: collision with root package name */
    private final ArrayList f3763a = new ArrayList();

    /* renamed from: b, reason: collision with root package name */
    private final g f3764b;

    /* renamed from: c, reason: collision with root package name */
    private e2.e f3765c;

    /* renamed from: d, reason: collision with root package name */
    private e2.e f3766d;

    /* renamed from: e, reason: collision with root package name */
    private int f3767e;

    /* renamed from: f, reason: collision with root package name */
    private boolean f3768f;

    c(g gVar, List list) {
        e2.e eVar = e2.e.f1916e;
        this.f3765c = eVar;
        this.f3766d = eVar;
        f(list, false);
        f(list, true);
        gVar.g(this);
        this.f3764b = gVar;
    }

    private void f(List list, boolean z4) {
        int size = list.size();
        for (int i5 = 0; i5 < size; i5++) {
            b bVar = (b) list.get(i5);
            if (bVar.g() == z4) {
                Object objD = bVar.d();
                if (objD != null) {
                    throw new IllegalStateException(bVar + " is already controlled by " + objD);
                }
                bVar.h(this);
                this.f3763a.add(bVar);
            }
        }
    }

    private void j() {
        e2.e eVarA = e2.e.f1916e;
        for (int size = this.f3763a.size() - 1; size >= 0; size--) {
            eVarA = e2.e.a(eVarA, ((b) this.f3763a.get(size)).b(this.f3765c, this.f3766d, eVarA));
        }
    }

    @Override // n2.g.c
    public void a() {
        int i5 = this.f3767e;
        boolean z4 = i5 > 0;
        int i6 = i5 - 1;
        this.f3767e = i6;
        if (z4 && i6 == 0) {
            j();
        }
    }

    @Override // n2.g.c
    public void b(int i5, e2.e eVar, RectF rectF) {
        e2.e eVar2 = this.f3766d;
        for (int size = this.f3763a.size() - 1; size >= 0; size--) {
            b bVar = (b) this.f3763a.get(size);
            int iE = bVar.e();
            if ((iE & i5) != 0) {
                bVar.l(true);
                if (iE == 1) {
                    int i6 = eVar2.f1917a;
                    if (i6 > 0) {
                        bVar.k(eVar.f1917a / i6);
                    }
                    bVar.j(rectF.left);
                } else if (iE == 2) {
                    int i7 = eVar2.f1918b;
                    if (i7 > 0) {
                        bVar.k(eVar.f1918b / i7);
                    }
                    bVar.j(rectF.top);
                } else if (iE == 4) {
                    int i8 = eVar2.f1919c;
                    if (i8 > 0) {
                        bVar.k(eVar.f1919c / i8);
                    }
                    bVar.j(rectF.right);
                } else if (iE == 8) {
                    int i9 = eVar2.f1920d;
                    if (i9 > 0) {
                        bVar.k(eVar.f1920d / i9);
                    }
                    bVar.j(rectF.bottom);
                }
            }
        }
    }

    @Override // n2.g.c
    public void c(e2.e eVar, e2.e eVar2) {
        this.f3765c = eVar;
        this.f3766d = eVar2;
        j();
    }

    @Override // n2.g.c
    public void d(int i5) {
        for (int size = this.f3763a.size() - 1; size >= 0; size--) {
            ((b) this.f3763a.get(size)).a(i5);
        }
    }

    @Override // n2.g.c
    public void e() {
        this.f3767e++;
    }

    void g() {
        if (this.f3768f) {
            return;
        }
        this.f3768f = true;
        this.f3764b.l(this);
        for (int size = this.f3763a.size() - 1; size >= 0; size--) {
            ((b) this.f3763a.get(size)).h(null);
        }
        this.f3763a.clear();
    }

    b h(int i5) {
        return (b) this.f3763a.get(i5);
    }

    int i() {
        return this.f3763a.size();
    }
}
