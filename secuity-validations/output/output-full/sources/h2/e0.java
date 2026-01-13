package h2;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public abstract class e0 {

    /* renamed from: a, reason: collision with root package name */
    public final q0 f1380a;

    /* renamed from: b, reason: collision with root package name */
    public c2.b[] f1381b;

    public e0() {
        this(new q0());
    }

    public final void a() {
        c2.b[] bVarArr = this.f1381b;
        if (bVarArr != null) {
            c2.b bVarF = bVarArr[0];
            c2.b bVarF2 = bVarArr[1];
            q0 q0Var = this.f1380a;
            if (bVarF2 == null) {
                bVarF2 = q0Var.f1419a.f(2);
            }
            if (bVarF == null) {
                bVarF = q0Var.f1419a.f(1);
            }
            f(c2.b.a(bVarF, bVarF2));
            c2.b bVar = this.f1381b[r3.a.C(16)];
            if (bVar != null) {
                e(bVar);
            }
            c2.b bVar2 = this.f1381b[r3.a.C(32)];
            if (bVar2 != null) {
                d(bVar2);
            }
            c2.b bVar3 = this.f1381b[r3.a.C(64)];
            if (bVar3 != null) {
                g(bVar3);
            }
        }
    }

    public abstract q0 b();

    public void c(int i4, c2.b bVar) {
        if (this.f1381b == null) {
            this.f1381b = new c2.b[10];
        }
        for (int i5 = 1; i5 <= 512; i5 <<= 1) {
            if ((i4 & i5) != 0) {
                this.f1381b[r3.a.C(i5)] = bVar;
            }
        }
    }

    public abstract void f(c2.b bVar);

    public e0(q0 q0Var) {
        this.f1380a = q0Var;
    }

    public void d(c2.b bVar) {
    }

    public void e(c2.b bVar) {
    }

    public void g(c2.b bVar) {
    }
}
